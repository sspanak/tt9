package io.github.sspanak.tt9.ime;

import android.os.Handler;
import android.os.Looper;
import android.view.inputmethod.EditorInfo;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;

import java.util.ArrayList;

import io.github.sspanak.tt9.R;
import io.github.sspanak.tt9.db.DataStore;
import io.github.sspanak.tt9.db.words.DictionaryLoader;
import io.github.sspanak.tt9.ime.helpers.SuggestionOps;
import io.github.sspanak.tt9.ime.modes.InputModeKind;
import io.github.sspanak.tt9.languages.LanguageKind;
import io.github.sspanak.tt9.ui.UI;
import io.github.sspanak.tt9.util.Text;
import io.github.sspanak.tt9.util.TextTools;
import io.github.sspanak.tt9.util.chars.Characters;
import io.github.sspanak.tt9.util.sys.Clipboard;

abstract public class SuggestionHandler extends TypingHandler {
	@Nullable private Handler suggestionHandler;


	@Override
	protected void setInputField(EditorInfo field) {
		super.setInputField(field);
		mindReader.setInputType(inputType);
	}


	private Handler getAsyncHandler() {
		if (suggestionHandler == null) {
			suggestionHandler = new Handler(Looper.getMainLooper());
		}

		return suggestionHandler;
	}


	@Override
	protected void onFinishTyping(boolean willExitInput) {
		if (suggestionHandler != null) {
			suggestionHandler.removeCallbacksAndMessages(null);
			suggestionHandler = null;
		}

		suggestionOps.cancelDelayedAccept();
		suggestionOps.clear();
		mindReader.clearContext();
		super.onFinishTyping(willExitInput);
	}


	private String[] onAcceptPreviousSuggestion() {
		final int lastWordLength = InputModeKind.isABC(mInputMode) ? 1 : mInputMode.getSequenceLength() - 1;
		String lastWord = suggestionOps.getCurrent(mLanguage, lastWordLength);
		if (Characters.PLACEHOLDER.equals(lastWord)) {
			lastWord = "";
		}

		suggestionOps.commitCurrent(false, true);
		mInputMode.onAcceptSuggestion(lastWord, true);
		final String[] surroundingText = autoCorrectSpace(
			lastWord,
			textField.getSurroundingStringForAutoAssistance(settings, mInputMode),
			false,
			mInputMode.getFirstKey()
		);
		mInputMode.determineNextWordTextCase(surroundingText[0], -1);
		mindReader.setContext(mInputMode, mLanguage, surroundingText, lastWord);
		autoAddWord(lastWord, surroundingText[0], false);

		return surroundingText;
	}


	/**
	 * Silently adds the word before the cursor to the dictionary: in ABC mode, when the accepted
	 * character is a space or punctuation, and after editing a word. "beforeCursor" is the text
	 * already fetched for auto-assistance, so nothing extra is read from the text field.
	 * Capitalized words at the start of a sentence are stored in lowercase.
	 */
	protected void autoAddWord(@Nullable String acceptedText, @NonNull String beforeCursor, boolean wasRecomposing) {
		if (
			!(wasRecomposing || InputModeKind.isABC(mInputMode))
			|| !settings.getAutoAddWords()
			|| !settings.getPredictiveMode()
			|| mLanguage == null || mLanguage.isTranscribed() || !mLanguage.hasSpaceBetweenWords()
			|| DictionaryLoader.isRunning()
		) {
			return;
		}

		// same as TextField.getSurroundingWordParts()
		final boolean keepApostrophe = LanguageKind.isHebrew(mLanguage) || LanguageKind.isUkrainian(mLanguage);
		final boolean keepQuote = LanguageKind.isHebrew(mLanguage);

		String before = beforeCursor.replaceFirst("\\s+$", ""); // auto-space may have added one
		if (!wasRecomposing && acceptedText != null) {
			if (!new Text(mLanguage, acceptedText).subStringEndingAlphanumeric(keepApostrophe, keepQuote).isEmpty()) {
				return; // a letter, the word is not finished yet
			}
			if (before.endsWith(acceptedText)) {
				before = before.substring(0, before.length() - acceptedText.length());
			}
		}

		String word = new Text(mLanguage, before).subStringEndingAlphanumeric(keepApostrophe, keepQuote);
		if (word.length() < 2) {
			return;
		}

		String textBeforeWord = before.substring(0, before.length() - word.length());
		boolean isStartOfSentence = textBeforeWord.isEmpty() || textBeforeWord.endsWith("\n") || Text.isStartOfSentence(textBeforeWord);

		Text text = new Text(mLanguage, word);
		if (isStartOfSentence && text.isCapitalized()) {
			word = text.toLowerCase();
		}

		DataStore.put((result) -> {}, mLanguage, word, false);
	}


	@Override
	protected void onAcceptSuggestionsDelayed(String word) {
		onAcceptSuggestionManually(word, -1);
		forceShowWindow();
	}


	public void onAcceptSuggestionManually(String word, int fromKey) {
		final boolean wasRecomposing = InputModeKind.isRecomposing(mInputMode); // accepting ends recomposing
		mInputMode.onAcceptSuggestion(word);
		if (Clipboard.contains(word)) {
			Clipboard.copy(this, word);
		}

		if (!word.isEmpty()) {
			String[] surroundingText = autoCorrectSpace(
				word,
				textField.getSurroundingStringForAutoAssistance(settings, mInputMode),
				true,
				fromKey
			);

			mInputMode.determineNextWordTextCase(surroundingText[0], -1);
			updateShiftState(surroundingText[0], false, false);
			resetKeyRepeat();
			guessNextWord(surroundingText, word);
			autoAddWord(word, surroundingText[0], wasRecomposing);
		}

		if (!Characters.getSpace(mLanguage).equals(word)) {
			waitForSpaceTrimKey();
		}
	}


	@NonNull
	@Override
	public SuggestionOps getSuggestionOps() {
		return suggestionOps;
	}


	/**
	 * Ask the InputMode to load suggestions for the current state. No action is taken if the dictionary
	 * is still loading. Note that onComplete is called even if the loading was skipped.
	 */
	@Override
	public void getSuggestions(double loadingId, @Nullable String currentWord, @Nullable Runnable onComplete) {
		if (InputModeKind.isPredictive(mInputMode) && DictionaryLoader.isRunning()) {
			mInputMode.reset();
			UI.toastShortSingle(this, R.string.dictionary_loading_please_wait);
			if (onComplete != null) {
				onComplete.run();
			}
		} else {
			mInputMode
				.setOnSuggestionsUpdated(() -> handleSuggestionsAsync(loadingId, onComplete))
				.loadSuggestions(currentWord == null ? suggestionOps.getCurrent() : currentWord);
		}
	}


	@WorkerThread
	public void handleSuggestionsAsync() {
		handleSuggestionsAsync(0, null);
	}


	@WorkerThread
	protected void handleSuggestionsAsync(double loadingId, @Nullable Runnable onComplete) {
		final Handler handler = getAsyncHandler();
		handler.removeCallbacksAndMessages(null);
		handler.post(() -> handleSuggestions(loadingId, onComplete));
	}


	@MainThread
	protected void handleSuggestions(double loadingId, @Nullable Runnable onComplete) {
		// Second pass, analyze the available suggestions and decide if combining them with the
		// last key press makes up a compound word like: (it)'s, (I)'ve, l'(oiseau), or it is
		// just the end of a sentence, like: "word." or "another?"
		String[] surroundingText = null;
		if (mInputMode.shouldAcceptPreviousSuggestion(suggestionOps.getCurrent())) {
			surroundingText = onAcceptPreviousSuggestion();
		}

		final ArrayList<String> suggestions = mInputMode.getSuggestions();
		suggestionOps.set(suggestions, mInputMode.getRecommendedSuggestionIdx(), mInputMode.containsGeneratedSuggestions());

		// either accept the first one automatically (when switching from punctuation to text
		// or vice versa), or schedule auto-accept in N seconds (in ABC mode)
		if (suggestionOps.scheduleDelayedAccept(mInputMode.getAutoAcceptTimeout())) {
			if (onComplete != null) {
				onComplete.run();
			}
			return;
		}

		// We have not accepted anything yet, which means the user is composing a word.
		// put the first suggestion in the text field, but cut it off to the length of the sequence
		// (the count of key presses), for a more intuitive experience.
		String trimmedWord;

		if (InputModeKind.isRecomposing(mInputMode)) {
			// highlight the current letter, when editing a word
			trimmedWord = mInputMode.getWordStem() + suggestionOps.getCurrent();
			appHacks.setComposingTextPartsWithHighlightedJoining(trimmedWord, mInputMode.getRecomposingSuffix());
		} else {
			// or highlight the stem, when filtering
			trimmedWord = suggestionOps.getCurrent(mLanguage, mInputMode.getSequenceLength());
			appHacks.setComposingTextWithHighlightedStem(trimmedWord, mInputMode.getWordStem(), mInputMode.isStemFilterFuzzy());
		}

		// append guesses from the MindReader
		if (loadingId != 0 && loadingId == mindReader.getLoadingId()) {
			handleOrWaitForGuesses();
		}

		onAfterSuggestionsHandled(onComplete, surroundingText, trimmedWord, suggestions.isEmpty());
	}


	private void onAfterSuggestionsHandled(@Nullable Runnable callback, @Nullable String[] surroundingText, @Nullable String trimmedWord, boolean noSuggestions) {
		final String shiftStateContext = surroundingText != null ? surroundingText[0] + trimmedWord : trimmedWord;
		if (noSuggestions) {
			updateShiftStateDebounced(shiftStateContext, true, false);
		} else {
			updateShiftStateDebounced(shiftStateContext, false, true);
		}

		forceShowWindow();

		if (callback != null) {
			callback.run();
		}
	}


	@Override
	protected void autoCompleteOnNumber(double loadingId, @NonNull String[] surroundingText, @Nullable String lastWord, int number) {
		if (mLanguage.hasLettersOnAllKeys() || mLanguage.isTranscribed()) {
			return;
		}

		if (mLanguage.hasSpaceBetweenWords()) {
			autoCompleteOnNumberRegularLanguage(loadingId, surroundingText, lastWord, number);
		} else {
			autoCompleteOnNumberNoSpaceLanguage(loadingId, surroundingText, number);
		}
	}


	private void autoCompleteOnNumberNoSpaceLanguage(double loadingId, @NonNull String[] surroundingText, int number) {
		if (mInputMode.getSequenceLength() == 1) {
			autoCompleteWord(loadingId, surroundingText, number);
		}
	}


	private void autoCompleteOnNumberRegularLanguage(double loadingId, @NonNull String[] surroundingText, @Nullable String lastWord, int number) {
		if (mInputMode.getSequenceLength() != 1 || new Text(mLanguage, surroundingText[1]).startsWithWord()) {
			mindReader.clearContext();
			return;
		}

		if (surroundingText[0].isEmpty() || Characters.getSpace(mLanguage).equals(lastWord) || TextTools.endsWithSpace(surroundingText[0])) {
			autoCompleteWord(loadingId, surroundingText, number);
		}
	}


	private void autoCompleteWord(double loadingId, @NonNull String[] surroundingText, int number) {
		mindReader
			.setCurrentGuessHandler(null)
			.setTextCase(mInputMode.getTextCaseRaw())
			.setLanguage(mLanguage)
			.complete(loadingId, mInputMode, surroundingText, number);
	}


	@Override
	protected void guessNextWord(@NonNull String[] surroundingText, @Nullable String lastWord) {
		mindReader
			.setTextCase(mInputMode.getTextCaseRaw())
			.setLanguage(mLanguage)
			.guess(mInputMode, surroundingText, lastWord, this::handleGuessesAsync);
	}


	@WorkerThread
	private void handleGuessesAsync() {
		final Handler handler = getAsyncHandler();
		handler.removeCallbacks(this::handleGuesses);
		handler.post(this::handleGuesses);
	}


	@MainThread
	private boolean handleGuesses() {
		final ArrayList<String> guesses = mindReader.getGuesses();
		if (guesses.isEmpty()) {
			return false;
		}

		suggestionOps.cancelDelayedAccept();
		suggestionOps.addGuesses(guesses);
		if (!settings.getMindReadingSortPredictionsLast()) {
			appHacks.setComposingText(guesses.get(0));
		}

		return true;
	}


	@MainThread
	private void handleOrWaitForGuesses() {
		if (!handleGuesses()) {
			mindReader.setCurrentGuessHandler(this::handleGuessesAsync);
		}
	}


	@Override
	protected boolean shouldAcceptGuessesOnNumber(int number) {
		return number == 0 && !mLanguage.hasLettersOnAllKeys() && suggestionOps.containsOnlyGuesses();
	}
}
