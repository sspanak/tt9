# Traditional T9

Ten podręcznik wyjaśnia, jak skonfigurować Traditional T9 i korzystać z niego w różnych sytuacjach. Instrukcje instalacji oraz informacje o wersjach „lite” i „full” znajdziesz w [przewodniku instalacji](https://github.com/sspanak/tt9/blob/master/docs/installation.md) na GitHubie. Na [stronie głównej repozytorium](https://github.com/sspanak/tt9) znajdziesz kod źródłowy, przewodnik dla programistów, politykę prywatności i dodatkową dokumentację.

## Konfiguracja początkowa

Po instalacji trzeba najpierw włączyć Traditional T9 jako klawiaturę Androida. Naciśnij ikonę aplikacji. Jeśli wymagane są dalsze działania, wszystkie opcje poza konfiguracją początkową będą nieaktywne i pojawi się komunikat „Traditional T9 jest wyłączona”. Otwórz konfigurację początkową i włącz klawiaturę.

_Jeśli ikona nie pojawi się od razu po instalacji, uruchom telefon ponownie. Android może opóźniać odświeżanie listy nowo zainstalowanych aplikacji, aby oszczędzać baterię._

### Telefon obsługiwany wyłącznie dotykiem

Na urządzeniach dotykowych zdecydowanie zaleca się też wyłączenie systemowego sprawdzania pisowni. W przeciwnym razie część lub wszystkie wpisywane słowa mogą być podkreślane na czerwono.

Systemowy korektor może również wyświetlać mylące okno „Dodaj słowo”. Dodaje ono słowa do słownika domyślnej klawiatury systemowej (zwykle Gboard), a nie do słownika Traditional T9.

Aby tego uniknąć, wyłącz systemowe sprawdzanie pisowni. Jeśli jest to konieczne, pozycja „Systemowe sprawdzanie pisowni” na ekranie konfiguracji początkowej będzie aktywna. Naciśnij ją, aby wyłączyć tę funkcję systemową. Jeśli pozycja jest nieaktywna, nie musisz nic robić.

Po zakończeniu konfiguracji zajrzyj do sekcji [Klawiatura ekranowa](#on-screen-keypad).

### Włączanie trybu predykcyjnego

Tryb predykcyjny wymaga załadowania słownika języka, aby proponować słowa. Języki i ich słowniki można włączać i ładować na ekranie Ustawienia TT9 → [Języki](#language-options). Jeśli zapomnisz załadować słownik, Traditional T9 zrobi to automatycznie po rozpoczęciu pisania. Szczegóły znajdziesz [poniżej](#language-options).

#### Uwagi dotyczące słabszych telefonów

Ładowanie słownika może mocno obciążać słabsze telefony. W wersji „lite” Android może wtedy przerwać operację. Jeśli ładowanie trwa ponad 30 sekund, podłącz ładowarkę lub zadbaj o to, by ekran pozostał włączony.

Można tego uniknąć, używając wersji „full”.

## Ustawienia

Na ekranie ustawień można wybrać języki pisania, skonfigurować skróty klawiaturowe, zmienić wygląd aplikacji i poprawić jej zgodność z telefonem.

### Jak otworzyć ustawienia?

#### Sposób 1

Naciśnij ikonę aplikacji Traditional T9.

#### Sposób 2 (ekran dotykowy)

- Dotknij pola tekstowego lub liczbowego, aby uruchomić TT9.
- Naciśnij przycisk koła zębatego na ekranie.

#### Sposób 3 (klawiatura fizyczna)

- Zacznij pisać w polu tekstowym lub liczbowym, aby uruchomić TT9.
- Otwórz listę poleceń przyciskiem narzędzi na ekranie albo przypisanym skrótem [domyślnie: przytrzymaj ✱].
- Naciśnij klawisz 9.

### Poruszanie się po ustawieniach

Na urządzeniu z fizyczną klawiaturą można to robić na dwa sposoby:

1. Przewijaj klawiszami góra/dół, a opcję otwieraj lub włączaj klawiszem OK.
2. Naciśnij klawisz 1–9, aby zaznaczyć odpowiednią opcję; naciśnij go dwukrotnie, aby ją otworzyć lub włączyć. Działa to niezależnie od bieżącego położenia na ekranie: dwukrotne naciśnięcie 3 włączy trzecią opcję nawet wtedy, gdy jesteś na samej górze. Klawisz 0 szybko przewija na koniec, lecz nie otwiera ostatniej opcji.

<a id="language-options"></a>
### Opcje językowe

#### Ładowanie słownika

Po włączeniu nowych języków załaduj odpowiadające im słowniki, aby korzystać z trybu predykcyjnego. Załadowany słownik pozostaje na urządzeniu, dopóki go nie usuniesz. Możesz więc włączać i wyłączać języki bez każdorazowego ponownego ładowania słowników. Wystarczy zrobić to raz.

Jeśli potrzebujesz języka X, możesz wyłączyć pozostałe języki, załadować tylko słownik X (oszczędzając czas), a następnie ponownie włączyć wcześniej używane języki.

Ponowne załadowanie słownika przywróci fabryczną popularność podpowiedzi. Zazwyczaj kolejność propozycji zmieni się niewiele lub wcale, chyba że często używasz rzadkich słów.

#### Automatyczne ładowanie słownika

Jeśli pominiesz ładowanie słownika w ustawieniach, nastąpi ono później automatycznie: po otwarciu aplikacji, w której można pisać, i przełączeniu na tryb predykcyjny. Poczekaj na zakończenie operacji, po czym możesz od razu pisać.

#### Usuwanie słownika

Jeśli nie używasz już języka X lub Y, wyłącz go i użyj opcji „Usuń niewybrane”, aby zwolnić miejsce.

Aby usunąć wszystkie słowniki bez względu na wybór języków, użyj „Usuń wszystkie”.

W obu przypadkach własne dodane słowa zostaną zachowane i przywrócone po ponownym załadowaniu odpowiedniego słownika.

#### Dodane słowa

Opcja „Eksportuj” tworzy plik CSV zawierający wszystkie słowa dodane we wszystkich językach. Możesz pomóc ulepszyć Traditional T9: udostępnij słowa na GitHubie w [nowym zgłoszeniu](https://github.com/sspanak/tt9/issues) lub [prośbie o włączenie zmian](https://github.com/sspanak/tt9/pulls). Po sprawdzeniu i zaakceptowaniu trafią do kolejnej wersji.

Opcja „Importuj” pozwala zaimportować wcześniej wyeksportowany plik CSV. Obowiązują ograniczenia:

- Można importować wyłącznie słowa złożone z liter; apostrofy, łączniki, znaki interpunkcyjne i znaki specjalne są niedozwolone.
- Emoji są niedozwolone.
- Jeden plik CSV może zawierać najwyżej 250 słów.
- Można zaimportować do 1000 słów, czyli najwyżej cztery pliki po 250 słów. Po osiągnięciu limitu nadal można dodawać słowa podczas pisania.

Opcja „Usuń dodane słowa” pozwala znaleźć i usunąć błędnie zapisane lub niechciane słowa ze słownika.

## Skróty klawiatury fizycznej

Wszystkie skróty można zmienić lub wyłączyć w Ustawienia TT9 → Klawiatura numeryczna → Wybierz skróty klawiszowe.

### Klawisze pisania

#### Poprzednia podpowiedź (domyślnie: lewo na krzyżaku):

Wybiera poprzednią propozycję słowa lub litery.

#### Następna podpowiedź (domyślnie: prawo na krzyżaku):

Wybiera następną propozycję słowa lub litery.

<a id="filter-suggestions-key-default-d-pad-up"></a>
#### Filtruj podpowiedzi (domyślnie: góra na krzyżaku):

_Tylko w trybie predykcyjnym._

- **Jedno naciśnięcie:** Filtruje listę podpowiedzi, pomijając słowa zaczynające się od bieżącego tekstu, niezależnie od tego, czy jest on pełnym słowem. Po wpisaniu „remin” filtr ukryje m.in. „remin”, „remind”, „reminds”, „reminded” i „reminding”.
- **Dwa naciśnięcia:** Rozszerza filtr na całe proponowane słowo. Po wpisaniu „remin” pierwsze naciśnięcie filtruje według „remin”, a drugie rozszerza filtr do „remind”. Można powtarzać tę czynność aż do najdłuższego słowa w słowniku.

Filtr pomaga też wpisywać nieznane słowa. Aby wpisać nieobecne w słowniku „Anakin”, zacznij od „A” i naciśnij Filtruj, aby ukryć „B” i „C”. Następnie naciśnij 6. Oprócz słów ze słownika pojawią się kombinacje „A…” + „m”, „n”, „o”. Wybierz „n” i naciśnij Filtruj, aby zatwierdzić „An”. Naciśnięcie 2 pokaże „An…” + „a”, „b”, „c”. Wybierz „a” i kontynuuj aż do uzyskania „Anakin”.

Gdy filtr jest włączony, tekst bazowy jest pogrubiony i pochylony.

#### Wyczyść filtr (domyślnie: dół na krzyżaku):

_Tylko w trybie predykcyjnym._

Usuwa zastosowany filtr podpowiedzi.

#### Środek krzyżaka (OK lub ENTER):

- Gdy widoczne są podpowiedzi, wpisuje wybraną podpowiedź.
- W pozostałych przypadkach wykonuje domyślną akcję bieżącej aplikacji (np. wysyła wiadomość, otwiera adres URL lub wstawia nowy wiersz).

_**Uwaga:** Aby wysyłać wiadomości klawiszem OK w komunikatorach, otwórz Ustawienia TT9 → Klawiatura numeryczna, przejdź do sekcji „Zgodność” i włącz „Wysyłaj klawiszem OK w komunikatorach”._

#### Klawisz 0:

- **Tryb 123:** naciśnięcie wpisuje „0”; przytrzymanie wpisuje znaki specjalne i matematyczne.
- **Tryb ABC:** naciśnięcie wpisuje spację, nowy wiersz lub znak specjalny/matematyczny; przytrzymanie wpisuje „0”.
- **Tryb predykcyjny:** naciśnięcie wpisuje spację, nowy wiersz lub znak specjalny/matematyczny; dwukrotne naciśnięcie wpisuje znak przypisany w ustawieniach trybu predykcyjnego (domyślnie „.”); przytrzymanie wpisuje „0”.
- **Tryb Cheonjiin (koreański):** naciśnięcie wpisuje „ㅇ” i „ㅁ”; przytrzymanie wpisuje spację, nowy wiersz, 0 lub znak specjalny/matematyczny.

#### Klawisz 1:

- **Tryb 123:** naciśnięcie wpisuje „1”; przytrzymanie wpisuje znaki interpunkcyjne.
- **Tryb ABC:** naciśnięcie wpisuje znaki interpunkcyjne; przytrzymanie wpisuje „1”.
- **Tryb predykcyjny:** naciśnięcie wpisuje znaki interpunkcyjne; kilkukrotne naciśnięcie wpisuje emoji; przytrzymanie wpisuje „1”.
- **Tryb Cheonjiin (koreański):** naciśnięcie wpisuje samogłoskę „ㅣ”; przytrzymanie wpisuje znaki interpunkcyjne; przytrzymanie, a potem naciśnięcie wpisuje emoji.

#### Klawisze 2–9:

- **Tryb 123:** wpisują odpowiednią cyfrę.
- **Tryby ABC i predykcyjny:** wpisują literę; przytrzymanie wpisuje odpowiednią cyfrę.

### Klawisze funkcyjne

<a id="add-word-key"></a>
#### Dodaj słowo:

Dodaje słowo pod kursorem tekstowym do słownika bieżącego języka.

<a id="edit-word-key"></a>
#### Edytuj słowo:

Edytuje słowo, w którym znajduje się kursor tekstowy. W trybie edycji możesz:

- **Nacisnąć 1–9:** zastąpić zaznaczoną literę inną.
- **Przytrzymać lewo/prawo:** przejść do poprzedniej/następnej litery.
- **Nacisnąć OK:** przejść do następnej litery. Po ostatniej literze kończy edycję, zapisuje słowo i automatycznie dodaje spację, jeśli włączono odpowiednią opcję.
- **Nacisnąć Backspace:** usunąć bieżącą literę.
- **Nacisnąć Filtruj:** powielić bieżącą literę, np. zmienić „a” na „aa”.
- **Nacisnąć 0:** zakończyć edycję i zapisać słowo.

**Urządzenia dotykowe:**

- **Dotknięcie litery na liście podpowiedzi:** działa jak wybór litery i naciśnięcie OK.
- **Dotknięcie i przytrzymanie ostatniej litery słowa:** wybiera ją i kończy edycję bez automatycznego dodawania spacji.

Tryb edycji nadaje się też do wpisywania nowych słów. Na przykład dla nieznanego słownikowi „Anakin” naciśnij 2-6-2-5-4-6. Powstały ciąg można łatwo zmienić na „Anakin”, zastępując litery właściwymi.

#### Backspace (Back, Del lub Backspace):

Usuwa tekst. Jeśli telefon ma osobny klawisz „Del” lub „Clear”, nie trzeba nic ustawiać, chyba że chcesz przypisać Backspace także innemu klawiszowi. W takim przypadku automatycznie zaznaczona będzie pusta opcja „--”.

W telefonach z połączonym klawiszem „Usuń”/„Back” zostanie on wybrany automatycznie. Możesz jednak przypisać funkcję Backspace innemu klawiszowi, tak aby „Back” służył wyłącznie do nawigacji wstecz.

_**Uwaga:** Używanie „Back” jako Backspace nie działa we wszystkich aplikacjach, zwłaszcza w Firefoxie, Spotify i Termuxie. Mogą one przejąć ten klawisz i przypisać mu własne działanie. Android ogranicza użycie „Back” ze względu na jego szczególną rolę w systemie._

_**Uwaga 2:** Na niektórych urządzeniach przytrzymanie „Back” zawsze uruchamia domyślną akcję systemową (np. listę uruchomionych aplikacji)._

_W takich przypadkach przypisz inny klawisz (pozostałe klawisze działają normalnie) lub użyj Backspace na ekranie._

<a id="next-input-mode-key-default-press-"></a>
#### Następny tryb wprowadzania (domyślnie: naciśnij #):

Przełącza tryby: abc → predykcyjny → 123.

_Tryb predykcyjny nie jest dostępny w polach haseł._

_W polach wyłącznie liczbowych nie można zmienić trybu; klawisz wykonuje wtedy zwykłą czynność, czyli wpisuje „#”._

<a id="clipboard-tools-key"></a>
#### Narzędzia schowka:

Otwiera panel zaznaczania, wycinania, kopiowania i wklejania tekstu. Zamkniesz go, naciskając ponownie „✱” lub, w większości aplikacji, przycisk Wstecz. Szczegóły znajdziesz [poniżej](#clipboard-tools).

#### Ukryj klawiaturę:

Ukrywa klawiaturę. Aby ją przywrócić, zacznij pisać albo dotknij pola tekstowego lub liczbowego.

<a id="next-language-key-default-hold-"></a>
#### Następny język (domyślnie: przytrzymaj #):

Zmienia język pisania, jeśli w ustawieniach włączono więcej niż jeden.

<a id="select-keyboard-key"></a>
#### Wybierz klawiaturę:

Otwiera systemowe okno zmiany klawiatury, z którego można wybrać dowolną zainstalowaną klawiaturę.

#### Shift (domyślnie: naciśnij ✱):

- **Podczas pisania:** przełącza wielkie i małe litery.
- **Podczas wpisywania znaków specjalnych klawiszem 0:** pokazuje następną grupę znaków.

#### Pokaż emoji:

Otwiera panel emoji. Naciśnij kilka razy 1, aby zobaczyć więcej emoji. W wersji Premium możesz wybrać jedną z widocznych kategorii.

<a id="show-settings-key"></a>
#### Pokaż ustawienia:

Otwiera ekran ustawień języków, skrótów klawiatury, wyglądu i zgodności z telefonem.

#### Przełącz tryb predykcyjny:

Przełącza między trybem predykcyjnym a ABC, czyli włącza lub wyłącza przewidywanie.

<a id="undo-key"></a>
#### Cofnij:

Cofa ostatnią czynność, podobnie jak Ctrl+Z na komputerze lub Cmd+Z na Macu.

_Historią cofania zarządzają aplikacje, a nie Traditional T9. Nie każda aplikacja pozwala cofać zmiany._

<a id="redo-key"></a>
#### Ponów:

Ponawia ostatnio cofniętą czynność, podobnie jak Ctrl+Y, Ctrl+Shift+Z lub Cmd+Y na Macu.

_Podobnie jak Cofnij, Ponów może nie działać we wszystkich aplikacjach._

<a id="voice-input-key"></a>
#### Wprowadzanie głosowe:

Włącza dyktowanie na obsługujących je telefonach. Szczegóły znajdziesz [poniżej](#voice-input).

#### Lista poleceń / paleta poleceń (domyślnie: przytrzymaj ✱):

Wyświetla listę wszystkich poleceń (funkcji).

W wielu telefonach są tylko dwa lub trzy wolne przyciski na skróty, podczas gdy Traditional T9 ma znacznie więcej funkcji. Paleta poleceń pozwala uruchamiać dodatkowe funkcje kombinacjami klawiszy:

- **Dodaj słowo (domyślnie: przytrzymaj ✱, naciśnij 1):** jak [Dodaj słowo](#add-word-key).
- **Edytuj słowo (✱, 2):** jak [Edytuj słowo](#edit-word-key).
- **Wprowadzanie głosowe (✱, 3):** jak [Wprowadzanie głosowe](#voice-input-key).
- **Cofnij (✱, 4):** jak [Cofnij](#undo-key).
- **Narzędzia schowka (✱, 5):** jak [Narzędzia schowka](#clipboard-tools-key).
- **Ponów (✱, 6):** jak [Ponów](#redo-key).
- **Wybierz inną klawiaturę (✱, 8):** jak [Wybierz klawiaturę](#select-keyboard-key).
- **Pokaż ustawienia (✱, 9):** jak [Pokaż ustawienia](#show-settings-key).

_Klawisz ten nie działa, gdy układ ekranowy ustawiono na jeden z układów wirtualnej klawiatury numerycznej, ponieważ wszystkie funkcje mają już przyciski na ekranie._

<a id="on-screen-keypad"></a>
## Klawiatura ekranowa

Na urządzeniach obsługiwanych wyłącznie dotykiem pełna klawiatura ekranowa włącza się automatycznie. Jeśli urządzenie nie zostanie rozpoznane jako dotykowe, włącz ją ręcznie: Ustawienia TT9 → Wygląd → Układ na ekranie → „Wirtualna klawiatura numeryczna (retro)” lub „Wirtualna klawiatura numeryczna (nowoczesna)”.

Na urządzeniach z ekranem dotykowym i klawiaturą fizyczną można wyłączyć klawisze ekranowe, aby zwolnić miejsce. Opcja znajduje się w Ustawienia TT9 → Wygląd.

Zaleca się też wyłączenie mapowania „Back” na „Backspace”, które przydaje się tylko przy klawiaturze fizycznej. Zwykle dzieje się to automatycznie. W przeciwnym razie wybierz Ustawienia TT9 → Klawiatura numeryczna → Wybierz skróty klawiszowe → Backspace i ustaw „--”.

### Układy ekranowe retro i nowoczesny

Dostępne są dwa układy: „Wirtualna klawiatura numeryczna (retro)” i „Wirtualna klawiatura numeryczna (nowoczesna)”.

Układ retro ma u góry krzyżak z klawiszem OK pośrodku, a pod nim klawisze numeryczne, podobnie jak telefony z początku lat 2000. Sprawdzi się u osób lubiących klasyczny układ, na mniejszych ekranach oraz przy większych kciukach. Może też odpowiadać użytkownikom dawnych aplikacji T9, takich jak Old Keyboard i Big Old Keyboard.

Układ nowoczesny zachowuje wygląd typowy dla Androida i używa 12 klawiszy do pisania. Centralny blok cyfr 0–9 otaczają po lewej i prawej klawisze funkcyjne, między innymi Shift, Backspace, zmiana języka i OK (Enter).

<a id="virtual-keys-overview"></a>
### Przegląd klawiszy ekranowych

Klawiatura ekranowa działa jak klawiatura fizyczna telefonu. Klawisze z jedną funkcją mają oznaczenie pośrodku. Jeśli klawisz ma też funkcję przytrzymania, jej oznaczenie znajduje się w prawym górnym rogu.

#### Klawisze 0–9

Służą do wpisywania słów i cyfr. Układ retro obsługuje też przesunięcie palcem w lewo i w prawo na niektórych klawiszach. Dostępne gesty oznaczono ikonami w dolnych rogach klawiszy.

W wersji Premium gesty przesunięcia można dostosować lub wyłączyć w obu układach: Ustawienia TT9 → Klawiatura numeryczna → „Funkcje klawiszy”.

#### Klawisze własnego tekstu („!” i „?”)

Domyślnie wpisują odpowiednie znaki interpunkcyjne. W polach liczb i numerów telefonu mogą wpisywać inne znaki, np. gwiazdkę, kratkę lub separator dziesiętny.

W wersji Premium można zmienić domyślny znak i przypisać działania przesunięciom w górę, dół, lewo i prawo: Ustawienia TT9 → Klawiatura numeryczna → „Funkcje klawiszy”.

<a id="input-mode-key"></a>
#### Klawisz trybu wprowadzania

- **Naciśnij:** przełącza abc → predykcyjny → 123.
- **Przytrzymaj:** zmienia język pisania, jeśli włączono kilka języków.
- **Przesuń poziomo:** przełącza na ostatnio używaną klawiaturę inną niż TT9.
- **Przesuń pionowo:** otwiera okno wyboru spośród wszystkich zainstalowanych klawiatur Androida.

Po włączeniu kilku języków w Ustawienia TT9 → Języki na klawiszu pojawia się mała ikona globusa, oznaczająca możliwość zmiany języka przez przytrzymanie.

_W układzie retro jest to klawisz w prawym dolnym rogu._

_W układzie nowoczesnym jest to klawisz w lewym dolnym rogu._

#### Backspace

Naciśnięcie usuwa znaki. Jeśli w Ustawienia TT9 → Klawiatura numeryczna włączono „Szybkie usuwanie”, przesunięcie wstecz usuwa poprzednie słowo.

#### Klawisz filtra

- **Naciśnij:** filtruje podpowiedzi; zobacz [opis filtrowania](#filter-suggestions-key-default-d-pad-up).
- **Przytrzymaj:** czyści aktywny filtr.

_Dostępny tylko w układzie nowoczesnym; drugi klawisz od góry. Filtrowanie działa wyłącznie w trybie predykcyjnym._

#### Narzędzia schowka / wprowadzanie głosowe

- **Naciśnij:** otwiera opcje kopiowania, wklejania i edycji tekstu.
- **Przytrzymaj:** uruchamia wprowadzanie głosowe.

_Dostępny tylko w układzie nowoczesnym; trzeci klawisz od góry._

#### OK

- **Naciśnij:** działa jak ENTER na innych klawiaturach.

W układzie retro można dodatkowo włączyć gesty: Ustawienia TT9 → Wygląd → Klawisze.

- **Przesuń w górę bez podpowiedzi:** przesuń kursor w górę (jak krzyżak w górę).
- **Przesuń w dół bez podpowiedzi:** przesuń kursor w dół.
- **Przesuń w górę przy widocznych podpowiedziach:** filtruj listę; zobacz [opis filtrowania](#filter-suggestions-key-default-d-pad-up).
- **Przesuń w dół przy widocznych podpowiedziach:** wyczyść filtr.

### Zmiana wysokości panelu podczas pisania

Jeśli klawiatura zajmuje zbyt dużo miejsca i zasłania wpisywany tekst lub elementy aplikacji, przytrzymaj i przeciągnij klawisz Ustawienia/Paleta poleceń albo przeciągnij pasek stanu (pokazujący język lub tryb). Przy małej wysokości układ automatycznie zmieni się na „Klawisze funkcyjne” lub „Tylko lista podpowiedzi”; po zwiększeniu wysokości powróci układ wirtualnej klawiatury numerycznej. Dwukrotne dotknięcie paska stanu pozwala natychmiast zminimalizować lub zmaksymalizować panel.

_Dwukrotne dotknięcie jest domyślnie wyłączone. Włącz je w Ustawienia TT9 → Wygląd._

_Zmiana wysokości TT9 zmienia także rozmiar bieżącej aplikacji. Obie operacje są kosztowne i mogą powodować migotanie lub zacinanie się obrazu nawet na mocniejszych telefonach._

### Zmiana wysokości klawiszy

Wybierz Ustawienia TT9 → Wygląd → Wysokość i ustaw żądaną wysokość.

Domyślne 100% zapewnia równowagę między rozmiarem przycisków a zajmowanym miejscem. Przy dużych palcach warto nieco zwiększyć tę wartość; na dużym ekranie, np. tablecie, można ją zmniejszyć.

_Jeśli miejsca na ekranie jest mało, TT9 zignoruje ustawienie i automatycznie zmniejszy wysokość, aby pozostawić miejsce bieżącej aplikacji._

<a id="clipboard-tools"></a>
## Narzędzia schowka

Panel pozwala zaznaczać, wycinać, kopiować i wklejać tekst, podobnie jak klawiatura komputera. Aby go zamknąć, naciśnij „✱”, Wstecz (z wyjątkiem przeglądarek, Spotify i niektórych innych aplikacji) albo klawisz liter na klawiaturze ekranowej.

Dostępne polecenia tekstowe:

1. Zaznacz poprzedni znak (jak Shift+lewo).
2. Usuń zaznaczenie.
3. Zaznacz następny znak (jak Shift+prawo).
4. Zaznacz poprzednie słowo (jak Ctrl+Shift+lewo).
5. Zaznacz wszystko.
6. Zaznacz następne słowo (jak Ctrl+Shift+prawo).
7. Wytnij.
8. Kopiuj.
9. Wklej.

Aktywne pozostają również Backspace, spacja i OK.

<a id="voice-input"></a>
## Wprowadzanie głosowe

Pozwala dyktować tekst, podobnie jak w Gboard. Traditional T9 nie rozpoznaje mowy samodzielnie: korzysta z usług wprowadzania głosowego Androida.

_Przycisk wprowadzania głosowego jest ukryty na urządzeniach, które nie obsługują tej funkcji._

### Urządzenia z usługami Google

TT9 używa usług Google do zamiany mowy na tekst. W Androidzie 12 i starszym wymagane jest Wi-Fi lub transmisja danych. W Androidzie 13 i nowszym rozpoznawanie może działać online i offline dzięki pakietom językowym urządzenia. Do działania offline pobierz odpowiednie języki w Ustawienia Androida → System → Rozpoznawanie na urządzeniu → Dodaj język.

_Pakiety zainstalowane dla Asystenta Google, innych asystentów lub klawiatur nie muszą działać z Traditional T9. Zaleca się instalację ogólnosystemowych pakietów na ekranie „Rozpoznawanie na urządzeniu”._

### Urządzenia bez usług Google

Aby korzystać z rozpoznawania mowy Google:

1. Zainstaluj aplikację Google:
   - **Android Go:** Google Go (_com.<wbr>google.<wbr>android.<wbr>apps.<wbr>searchlite_).
   - **Standardowy Android:** Google (_com.<wbr>google.<wbr>android.<wbr>googlequicksearchbox_).
2. Ręcznie nadaj aplikacji Google lub Google Go uprawnienia do mikrofonu i Internetu.
3. Nadaj TT9 uprawnienie do mikrofonu.

_Niektóre urządzenia wymagają ponownego uruchomienia, nawet jeśli o to nie poproszą._

### Inne usługi wprowadzania głosowego

TT9 obsługuje także rozwiązania inne niż Google, np. Futo Voice i Sayboard. Gdy dostępnych jest kilka usług, TT9 poprosi o wybór. Jeśli zainstalowano tylko jedną usługę inną niż Google, użyje jej automatycznie.

## Rozwiązywanie problemów

Na końcu każdego ekranu ustawień znajduje się sekcja „Zgodność” z opcjami poprawiającymi działanie TT9 w określonych aplikacjach i na określonych urządzeniach.

### Alternatywna metoda przewijania podpowiedzi

_W: Ustawienia TT9 → Wygląd._

Na niektórych urządzeniach w trybie predykcyjnym nie można przewinąć listy do końca albo ostatnia propozycja pojawia się dopiero po kilkukrotnym przewinięciu w obie strony. Problem występuje czasem w Androidzie 9 i starszym. Jeśli go zauważysz, włącz tę opcję.

<a id="always-on-top"></a>
### Zawsze na wierzchu

_W: Ustawienia TT9 → Wygląd._

Na niektórych telefonach, szczególnie Sonim XP3plus (XP3900), TT9 może nie pojawiać się przy pisaniu, być częściowo zasłonięty przyciskami ekranowymi albo mieć wokół siebie białe pasy. Może się to zdarzać w jednej lub wszystkich aplikacjach. Włącz opcję „Zawsze na wierzchu”.

### Odstęp poniżej (pionowo)

_W: Ustawienia TT9 → Wygląd._

Na urządzeniach Samsung z Androidem 15 lub nowszym TT9 może być wyświetlany zbyt nisko. Systemowy pasek nawigacji zasłania wtedy ostatni rząd klawiszy; próba wpisania spacji, naciśnięcia OK lub zmiany trybu zamyka klawiaturę. Ustawienie „Odstęp poniżej (pionowo)” na 48 dp rozwiązuje problem.

Jeśli pod klawiszami pojawia się niepotrzebna pusta przestrzeń, zmniejsz „Odstęp poniżej (pionowo)” do 0 dp.

_Szczegóły: [zgłoszenie #950](https://github.com/sspanak/tt9/issues/950). Bardzo rzadko podobne problemy dotyczą innych urządzeń: [#755](https://github.com/sspanak/tt9/issues/755)._

### Ochrona przed przypadkowym powtórzeniem klawisza

_W: Ustawienia TT9 → Klawiatura numeryczna._

Klawiatury CAT S22 Flip i Qin F21 bywają nietrwałe: z czasem jedno naciśnięcie może być rejestrowane wielokrotnie, zarówno podczas pisania, jak i poruszania się po menu.

Dla CAT zalecane jest 50–75 ms, a dla Qin F21 spróbuj 20–30 ms. Jeśli problem nie ustąpi, nieco zwiększ wartość, lecz staraj się utrzymywać ją możliwie nisko.

_**Uwaga:** Im wyższa wartość, tym wolniej trzeba pisać; TT9 zignoruje bardzo szybkie naciśnięcia._

_**Uwaga 2:** Telefony Qin mogą też nie rozpoznawać przytrzymania. Tego problemu nie da się rozwiązać w TT9._

### Pokazuj tekst podczas pisania

_W: Ustawienia TT9 → Klawiatura numeryczna._

Jeśli w Deezerze lub Smouldering Durtles podpowiedzi znikają, zanim zdążysz je zobaczyć, wyłącz tę opcję. Bieżące słowo pozostanie niewidoczne do naciśnięcia OK lub spacji albo dotknięcia listy podpowiedzi.

Problem wynika z tego, że te aplikacje czasami modyfikują wpisywany tekst i zakłócają działanie TT9.

### Nie otwierają się naklejki i panele emoji w Telegramie/Snapchacie

Dzieje się tak przy małych układach klawiatury. Na razie można zastosować obejście:

- W Ustawienia TT9 → Wygląd → Układ na ekranie wybierz „Wirtualna klawiatura numeryczna (nowoczesna)”.
- Wróć do rozmowy i naciśnij przycisk emoji lub naklejek. Panel powinien się otworzyć.
- Możesz ponownie wyłączyć klawiaturę ekranową. Panele pozostaną dostępne do ponownego uruchomienia aplikacji lub telefonu.

### Traditional T9 nie pojawia się od razu w niektórych aplikacjach (tylko telefony bez ekranu dotykowego)

Jeśli po otwarciu pola tekstowego TT9 nie pojawia się automatycznie, zacznij pisać. Można też nacisnąć skrót [zmiany trybu](#next-input-mode-key-default-press-) lub [języka](#next-language-key-default-hold-). Jeśli nadal nie widać TT9, włącz [Zawsze na wierzchu](#always-on-top).

**Dłuższe wyjaśnienie.** Android jest projektowany głównie dla urządzeń dotykowych i oczekuje dotknięcia pola tekstowego, zanim wyświetli klawiaturę. Można wyświetlać TT9 bez tego potwierdzenia, lecz wtedy Android czasami nie ukrywa go w odpowiednim momencie, np. po wybraniu numeru lub wysłaniu zapytania. Dlatego wystarczy nacisnąć klawisz, aby „dotknąć” ekranu i kontynuować pisanie.

### Na Qin F21 Pro przytrzymanie 2 lub 8 zmienia głośność zamiast wpisywać cyfrę

Włącz „Ikona stanu” w Ustawienia TT9 → Wygląd. TT9 powinien automatycznie wykryć Qin F21 i włączyć tę opcję, ale jeśli wykrywanie się nie powiedzie lub ikona została wyłączona, trzeba ją przywrócić, aby wszystkie klawisze działały.

**Dłuższe wyjaśnienie.** Qin F21 Pro (być może również F22) ma aplikację przypisującą klawiszom numerycznym funkcje głośności. Domyślnie przytrzymanie 2 zwiększa głośność, a 8 ją zmniejsza. Bez ikony stanu aplikacja zakłada, że klawiatura jest nieaktywna, i przechwytuje te klawisze. Włączenie ikony pozwala TT9 je obsługiwać.

### Ogólne problemy na telefonach Xiaomi

Niestandardowe uprawnienia Xiaomi mogą utrudniać działanie klawiatury ekranowej TT9: przyciski „Pokaż ustawienia” i „Dodaj słowo” mogą nie działać. Nadaj TT9 w ustawieniach telefonu uprawnienia „Display pop-up window” oraz „Display pop-up window while running in the background”. [Ten przewodnik](https://parental-control.flashget.com/how-to-enable-display-pop-up-windows-while-running-in-the-background-on-flashget-kids-on-xiaomi) dla innej aplikacji pokazuje, jak to zrobić.

_Problemy opisano w [zgłoszeniu na GitHubie](https://github.com/sspanak/tt9/issues/490)._

### Wprowadzanie głosowe zatrzymuje się bardzo długo

To [znany problem](https://issuetracker.google.com/issues/158198432) Androida 10, którego Google nie naprawiło. TT9 nie może go obejść. Aby zakończyć dyktowanie, zamilknij na kilka sekund; Android automatycznie wyłączy mikrofon, gdy nie wykrywa mowy.

### Moja aplikacja bankowa nie akceptuje Traditional T9

Banki czasami blokują niestandardowe lub otwartoźródłowe klawiatury ze względów bezpieczeństwa. Niektóre używają własnej klawiatury i blokują nawet Gboard. W takim przypadku trzeba przełączyć się na oryginalną klawiaturę urządzenia.

### Wibracje nie działają (tylko urządzenia dotykowe)

Oszczędzanie baterii, optymalizacja i tryb „Nie przeszkadzać” mogą wyłączać wibracje. Sprawdź te opcje w ustawieniach systemu. Jeśli telefon pozwala konfigurować optymalizację baterii osobno dla aplikacji w Ustawienia systemu → Aplikacje, wyłącz ją dla TT9.

Wibracje mogą też być wyłączone w całym systemie. Sprawdź ustawienia „wibracja przy dotyku” lub „wibracja przy naciśnięciu klawisza” w Ustawienia systemu → Ułatwienia dostępu. Xiaomi i OnePlus oferują dodatkowe ustawienia wibracji; włącz wszystkie potrzebne opcje.

Na niektórych urządzeniach wibracje pozostają zawodne. Ich naprawa wymagałaby dodatkowych uprawnień i dostępu do funkcji urządzenia, o które TT9, jako klawiatura dbająca o prywatność, nie będzie prosić.

## Często zadawane pytania

### Dlaczego nie dodasz języka X?

Chętnie to zrobię, ale potrzebuję Twojej pomocy. Jedna osoba nie jest w stanie samodzielnie obsługiwać ponad 40 języków. Nie znając Twojego języka, trudno mi znaleźć wiarygodne źródła. Tu właśnie mogą pomóc rodzimi użytkownicy. Ponad 90% dostępnych języków dodali entuzjaści lub powstały one dzięki ich pomocy.

Potrzebuję sprawdzonej pod względem pisowni listy słów, najlepiej z oficjalnego lub akademickiego źródła (np. dużego słownika danego języka). Takie listy zapewniają najlepsze podpowiedzi.

Jeśli taki słownik nie istnieje, możesz udostępnić dowolną listę słów możliwą do bezpłatnego pobrania. Idealny rozmiar to 300–500 tys. słów, lecz języki o bogatej odmianie (czas, rodzaj lub liczba) mogą wymagać około miliona słów.

### W języku XYZ brakuje słów lub są błędy. Dlaczego ich nie poprawisz?

Jak wyżej: nie znam Twojego języka, więc mogę nie zauważyć błędów. Z Twoją pomocą możemy poprawić słownik dla wszystkich.

### Czy możesz dodać funkcję X?

Nie.

Jak powiedział kiedyś Henry Ford, klient może wybrać dowolny kolor, pod warunkiem że będzie to czarny.

Każdy ma własne preferencje: jedni chcą większych klawiszy, inni innej kolejności, skrótu do „.com” albo klawiatury przypominającej dawny telefon. Pracuję nad projektem dobrowolnie, w wolnym czasie. Nie da się spełnić tysięcy życzeń, zwłaszcza gdy część z nich wzajemnie się wyklucza.

### Czy możesz upodobnić TT9 do mojego ulubionego telefonu (np. Sony Ericsson, Xperia, Nokia C2, Samsung) lub klawiatury?

Nie.

Traditional T9 nie ma być zamiennikiem ani kopią innej aplikacji. Ma własny projekt, inspirowany głównie Nokią 3310 i 6303i. Nawiązuje do klasycznych telefonów, lecz nie odwzorowuje żadnego z nich dokładnie.

### Powinieneś skopiować TouchPal; to była najlepsza klawiatura!

Nie. Zobacz poprzednie odpowiedzi.

TouchPal był szybką klawiaturą z wieloma motywami, opcjami personalizacji i obsługą wielu języków. Cieszył się popularnością około 2015 roku, gdy konkurencja była mniejsza. Nigdy jednak nie był prawdziwą klawiaturą T9: układ 12 klawiszy działał tylko w niektórych językach, a całość zaprojektowano wyłącznie dla ekranów dotykowych.

Z czasem pisanie przestało być najważniejsze. Pojawiły się reklamy, natarczywe prośby o uprawnienia i gromadzenie wrażliwych danych użytkowników. Ostatecznie aplikację usunięto ze Sklepu Play.

[Filozofia TT9](https://github.com/sspanak/tt9/?tab=readme-ov-file#-philosophy) opiera się na zasadach otwartego oprogramowania. Kod źródłowy i słowniki są publiczne i można je sprawdzić. Projekt uwzględnia prywatność użytkowników. Społeczność pomaga w poprawkach, dodawaniu języków i tłumaczeniach. Każdy może też stworzyć własną zmodyfikowaną wersję.

TT9 nie pozwala zmieniać kształtu klawiszy, ale oferuje czytelny układ do sprawnego pisania. Nie kopiuje wyglądu TouchPal. Działa na nowoczesnych smartfonach z Androidem 16, telefonach z fizyczną klawiaturą, takich jak Qin F21, Cat S22 Flip i Sonim XP3800, a nawet z pilotami telewizyjnymi.

Jeśli się nie zgadzasz lub chcesz przedstawić swoje zdanie, dołącz do [otwartej dyskusji](https://github.com/sspanak/tt9/issues/647) na GitHubie. Szanuj innych; obraźliwe wpisy nie będą tolerowane.

### Android ostrzegł mnie, że klawiatura może zbierać dane osobowe, numery kart i hasła

To standardowe ostrzeżenie Androida przy włączaniu dowolnej klawiatury. Wszystko, co wpisujesz, pozostaje na Twoim urządzeniu. Silnik pisania ma otwarty kod źródłowy, który można sprawdzić na GitHubie, aby potwierdzić ochronę prywatności.

_Jeśli nadal masz wątpliwości, przeczytaj politykę prywatności aplikacji._

### Potrzebuję układu QWERTY (tylko urządzenia dotykowe)

Traditional T9 jest klawiaturą T9 i nie ma układu podobnego do QWERTY.

Jeśli dopiero uczysz się T9 i czasem potrzebujesz innej klawiatury albo wolisz wpisywać nowe słowa przez QWERTY, przesuń w górę klawisz trybu wprowadzania. Szczegóły znajdziesz w [przeglądzie klawiszy ekranowych](#virtual-keys-overview).

W większości innych klawiatur można wrócić do Traditional T9 przez przytrzymanie spacji lub klawisza zmiany języka. Zajrzyj do instrukcji danej klawiatury.

### Nie mogę zmienić języka na telefonie dotykowym

Najpierw włącz żądane języki w Ustawienia TT9 → Języki. Następnie przytrzymaj [klawisz trybu wprowadzania](#input-mode-key), aby zmienić język.

### Jak wpisywać skrócone formy i słowa z apostrofem lub łącznikiem?

Naciśnij **1** w miejscu apostrofu lub łącznika. Nawet jeśli pojawi się kilka znaków interpunkcyjnych, nie trzeba wybierać żadnego ręcznie: odpowiedni znak zostanie wstawiony automatycznie po wpisaniu następnej litery lub spacji.

Praktyczne przykłady:

#### Angielski

Skrócone formy są dostępne jako osobne „słowa”, które można swobodnie łączyć.

- **Apostrof:** I'll → 4155, czyli 4 (I) + 155 ('ll).
- **Łącznik:** check-in → 24325146, czyli 24325 (check) + 146 (-in).
- **Kilka apostrofów:** rock'n'roll → 7625 (rock) + 161 ('n') + 7655 (roll).
- **Przeczenia (zawsze całe słowa):** can't → 22618; don't → 46618 itd.

#### Niderlandzki

Skrócone formy także można łączyć z innymi słowami. Znaki interpunkcyjne mogą pojawiać się na początku, na końcu lub w obu miejscach.

- ’s-Hertogenbosch → 171 ('s-) + 4372643626724 (Hertogenbosch).

#### Inne języki z alfabetem łacińskim

Podobnie można wpisywać skrócone formy i złożone wyrażenia po francusku, włosku i w innych językach używających alfabetu łacińskiego.

- **Włoski:** dov'è → 3681 (dov') + 3 (è).
- **Francuski, apostrof:** j'ai → 51 (j') + 24 (ai).
- **Francuski, złożone wyrażenie:** qu'est-ce que c'est → 781 (qu') + 378123 (est-ce) + 783 (que) + 21378 (c'est).
- **Turecki:** Antalya'da → 2682592 (Antalya) + 132 ('da).

#### Całe słowa (ukraiński i hebrajski)

W językach ukraińskim i hebrajskim apostrofy są zawsze częścią słowa.

- **Ukraiński:** пам'ять → 525196.
- **Hebrajski:** צ'ארלס → 813759.

#### Strony internetowe

Najpopularniejsze rozszerzenia domen są dostępne jako osobne „słowa” w językach używających alfabetu łacińskiego. Ułatwia to wpisywanie adresów:

- google.com → 466453 (google) + 1266 (.com).
