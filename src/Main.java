import model.Currency;
import model.CurrencyTable;
import source.FileRateProvider;
import source.RateProvider;
import source.NbpRateProvider;
import converter.CurrencyConverter;
import java.math.BigDecimal;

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
    // iterator: for-each sam wywołuje table.iterator()
    for (Currency currency : table) {
        IO.println(currency);
    }
    IO.println("Liczba walut: " + table.size());

    IO.println("--------------------------------------------------------------------------------------------");

    CurrencyConverter converter = new CurrencyConverter();

    while (true) {
        String input = IO.readln("Kwota (q = wyjście): ");
        if (input == null || input.trim().equalsIgnoreCase("q")) {
            break;
        }

        try {
            BigDecimal amount = parseAmount(input);
            Currency from = table.findByCode(IO.readln("Z waluty: "));
            Currency to = table.findByCode(IO.readln("Na walutę: "));

            BigDecimal result = converter.convert(amount, from, to);
            IO.println(amount + " " + from.getCode() + " = " + result + " " + to.getCode());
        } catch (IllegalArgumentException e) {
            IO.println("Błąd: " + e.getMessage());
        }
    }
}

BigDecimal parseAmount(String text) {
    try {
        return new BigDecimal(text.trim().replace(',', '.'));
    } catch (NumberFormatException e) {
        throw new IllegalArgumentException("To nie jest poprawna kwota: " + text);
    }
}
