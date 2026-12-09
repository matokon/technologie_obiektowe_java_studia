# Przelicznik walut NBP

Laboratorium 1 – paradygmat obiektowy.

Program pobiera tabelę średnich kursów walut NBP i przelicza dowolną kwotę z jednej waluty na drugą.

## Wymagania

- JDK 25

## Uruchomienie

**IntelliJ IDEA:** otwórz folder `lab1_przelicznik` i uruchom `src/Main.java`.

**Terminal (PowerShell), z folderu `lab1_przelicznik`:**

```
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out Main
```

Jeśli polskie znaki wyświetlają się źle, najpierw wpisz `chcp 65001`.

## Jak używać

1. Wybierz źródło kursów:
   - `N` – aktualne kursy z NBP (potrzebny internet),
   - `P` – kursy z pliku `data/fromfile.xml`,
   - `q` – wyjście.
2. Program wypisze tabelę kursów.
3. Podaj kwotę, walutę źródłową i walutę docelową (np. `100`, `USD`, `PLN`).
4. Wpisz `q` na dowolnym etapie, aby zakończyć. Na koniec wyświetli się historia przeliczeń.

Błędne dane (zła kwota, nieznana waluta, zła opcja) powodują komunikat błędu i ponowne pytanie.

## Struktura

```
src/
├── Main.java        uruchomienie programu
├── model/           waluta, tabela kursów, iterator
├── source/          wczytywanie kursów (NBP albo plik)
├── converter/       przeliczanie walut
├── listener/        obserwatorzy przeliczeń
└── session/         kolejne pytania do użytkownika (stany)
data/fromfile.xml    lokalna kopia tabeli kursów NBP
docs/diagram.png     diagram klas UML
```

## Wzorce projektowe

| Wzorzec | Gdzie | Po co |
|---|---|---|
| Iterator | `CurrencyTable`, `CurrencyIterator` | przechodzenie po walutach bez ujawniania listy |
| Strategia | `RateProvider`, `NbpRateProvider`, `FileRateProvider` | wybór źródła kursów: internet albo plik |
| Obserwator | `CurrencyConverter`, `ConversionListener`, `ConsoleResultPrinter`, `ConversionHistory` | po przeliczeniu wypisanie wyniku i zapis do historii |
| Stan | `ConversionSession`, `SessionState`, `AmountState`, `SourceCurrencyState`, `TargetCurrencyState` | kolejne pytania: kwota → waluta źródłowa → waluta docelowa |

## Diagram klas

![Diagram klas UML](docs/diagram.png)
