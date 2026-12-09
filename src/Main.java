import model.Currency;
import model.CurrencyTable;
import source.RateProvider;
import source.NbpRateProvider;
import converter.CurrencyConverter;
import java.math.BigDecimal;

void main() {
    RateProvider provider = new NbpRateProvider();
    CurrencyTable table;
    try {
        table = provider.loadRates();
    } catch (Exception e) {
        IO.println("Nie udało się pobrać kursów z NBP: " + e.getMessage());
        return;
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
