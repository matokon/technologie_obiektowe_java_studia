import model.Currency;
import model.CurrencyTable;
import source.RateProvider;
import source.NbpRateProvider;
import converter.CurrencyConverter;
import java.math.BigDecimal;

void main() throws Exception {
    RateProvider provider = new NbpRateProvider();
    CurrencyTable table = provider.loadRates();

    IO.println("Tabela " + table.getTableNumber() + " z dnia " + table.getPublicationDate());
    IO.println(table.getAll());
    IO.println("Liczba walut: " + table.getAll().size());

    IO.println("--------------------------------------------------------------------------------------------");

    CurrencyConverter converter = new CurrencyConverter();
    Currency usd1 = table.findByCode("USD");
    Currency pln1 = table.findByCode("PLN");
    BigDecimal amount = new BigDecimal("100");

    BigDecimal result = converter.convert(amount, usd1, pln1);

    IO.println("100 usd to " + result + " pln");
}