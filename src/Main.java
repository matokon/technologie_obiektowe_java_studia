import model.Currency;
import model.CurrencyTable;
import source.FileRateProvider;
import source.RateProvider;
import source.NbpRateProvider;
import converter.CurrencyConverter;
import listener.ConsoleResultPrinter;
import listener.ConversionHistory;
import session.ConversionSession;

void main() {
    CurrencyTable table;

    while (true) {
        String input = IO.readln("Z czego wczytać dane (N = NBP / P = plik / q = wyjście) ");

        if (input == null || input.trim().equalsIgnoreCase("q")) {
            return;
        } else if (input.trim().equalsIgnoreCase("N")) {
            try {
                RateProvider provider = new NbpRateProvider();
                table = provider.loadRates();
                break;
            } catch (Exception e) {
                IO.println("Nie udało się pobrać kursów z NBP: " + e.getMessage());
                return;
            }
        } else if (input.trim().equalsIgnoreCase("P")) {
            try {
                RateProvider provider = new FileRateProvider();
                table = provider.loadRates();
                break;
            } catch (Exception e) {
                IO.println("Nie udało się pobrać kursów z pliku: " + e.getMessage());
                return;
            }
        } else {
            IO.println("Niepoprawny znak");
        }
    }

    IO.println("Tabela " + table.getTableNumber() + " z dnia " + table.getPublicationDate());
    // iterator - przechodzimy po walutach
    for (Currency currency : table) {
        IO.println(currency);
    }
    IO.println("Liczba walut: " + table.size());

    IO.println("--------------------------------------------------------------------------------------------");

    CurrencyConverter converter = new CurrencyConverter();

    // obserwator - dodajemy obserwatorów do konwertera
    ConversionHistory history = new ConversionHistory();
    converter.addListener(new ConsoleResultPrinter());
    converter.addListener(history);

    // stan - sesja sama wie, o co zapytać
    ConversionSession session = new ConversionSession(table, converter);
    while (!session.isFinished()) {
        session.handle(IO.readln(session.prompt()));
    }

    history.printSummary();
}
