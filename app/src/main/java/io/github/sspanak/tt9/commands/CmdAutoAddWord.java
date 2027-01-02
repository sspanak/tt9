package io.github.sspanak.tt9.commands;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import io.github.sspanak.tt9.R;
import io.github.sspanak.tt9.db.DataStore;
import io.github.sspanak.tt9.db.words.DictionaryLoader;
import io.github.sspanak.tt9.ime.TraditionalT9;
import io.github.sspanak.tt9.ime.modes.InputModeKind;
import io.github.sspanak.tt9.languages.Language;
import io.github.sspanak.tt9.util.Text;
import io.github.sspanak.tt9.util.TextTools;

/**
 * Silently adds the word before the cursor to the dictionary: in ABC mode, when the accepted
 * character is a space or punctuation, and after editing a word. Capitalized words at the start
 * of a sentence are stored in lowercase. This is an internal command, not available as a hotkey
 * or in the command palette.
 */
public class CmdAutoAddWord implements Command {
	public static final String ID = "key_auto_add_word";
	@Override public String getId() { return ID; }
	@Override public int getIcon() { return R.drawable.ic_fn_add_word; }
	@Override public int getName() { return R.string.add_word_auto; }
	@Override public boolean runFromHotkey(@Nullable TraditionalT9 tt9, boolean validateOnly) { return false; }


	@Override
	public boolean isAvailable(@Nullable TraditionalT9 tt9) {
		if (tt9 == null) {
			return false;
		}

		final Language language = tt9.getLanguage();

		return
			(InputModeKind.isRecomposing(tt9.getInputMode()) || InputModeKind.isABC(tt9.getInputMode()))
			&& tt9.getSettings().getAutoAddWords()
			&& tt9.getSettings().getPredictiveMode()
			&& language != null && !language.isTranscribed() && language.hasSpaceBetweenWords()
			&& !DictionaryLoader.isRunning();
	}


	/**
	 * Reads the text before the cursor from the text field and adds the last word in it.
	 */
	@Override
	public boolean run(@Nullable TraditionalT9 tt9) {
		return run(tt9, null, null);
	}


	/**
	 * @param acceptedText the text that was just accepted (e.g. a space or punctuation), or null
	 *                     if nothing was accepted (e.g. when sending a message or after editing).
	 * @param beforeCursor the text before the cursor, if already available, or null to read it
	 *                     from the text field.
	 */
	public boolean run(@Nullable TraditionalT9 tt9, @Nullable String acceptedText, @Nullable String beforeCursor) {
		if (tt9 == null || tt9.getLanguage() == null || !isAvailable(tt9)) {
			return false;
		}

		final Language language = tt9.getLanguage();
		final boolean isRecomposing = InputModeKind.isRecomposing(tt9.getInputMode());
		if (!isRecomposing && isInsideWord(language, acceptedText)) {
			return false;
		}

		String before = beforeCursor == null ? tt9.getTextField().getStringBeforeCursor() : beforeCursor;
		before = removeAcceptedText(TextTools.trimEnd(before), isRecomposing ? null : acceptedText);

		final String word = new Text(language, before).subStringEndingWord();
		if (word.length() < 2) {
			return false;
		}

		final String textBeforeWord = before.substring(0, before.length() - word.length());
		DataStore.put((result) -> {}, language, toDictionaryCase(language, word, textBeforeWord), false);
		return true;
	}


	/**
	 * The accepted text is a letter, so the word is not finished yet.
	 */
	private boolean isInsideWord(@NonNull Language language, @Nullable String acceptedText) {
		return acceptedText != null && !new Text(language, acceptedText).subStringEndingWord().isEmpty();
	}


	/**
	 * Removes the accepted space or punctuation, so that the word becomes the last thing in the text.
	 */
	@NonNull
	private String removeAcceptedText(@NonNull String before, @Nullable String acceptedText) {
		if (acceptedText == null || !before.endsWith(acceptedText)) {
			return before;
		}

		return before.substring(0, before.length() - acceptedText.length());
	}


	/**
	 * Capitalized words at the start of a sentence are capitalized only because of their position,
	 * so we store them in lowercase.
	 */
	@NonNull
	private String toDictionaryCase(@NonNull Language language, @NonNull String word, @NonNull String textBeforeWord) {
		final Text text = new Text(language, word);
		return TextTools.isStartOfTextLineOrSentence(textBeforeWord) && text.isCapitalized() ? text.toLowerCase() : word;
	}
}
