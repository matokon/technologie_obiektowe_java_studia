package model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CurrencyTable implements Iterable<Currency> {

    private final String tableNumber;
    private final String publicationDate;
    private final List<Currency> currencies = new ArrayList<>();

    public CurrencyTable(String tableNumber, String publicationDate) {
        this.tableNumber = tableNumber;
        this.publicationDate = publicationDate;
    }

    public void add(Currency currency) {
        currencies.add(currency);
    }

    public Currency findByCode(String code) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("Nie podano kodu waluty");
        }
        for (Currency currency : this) {
            if (currency.getCode().equalsIgnoreCase(code.trim())) {
                return currency;
            }
        }
        throw new IllegalArgumentException("Nieznana waluta: " + code);
    }

    @Override
    public Iterator<Currency> iterator() {
        return new CurrencyIterator(currencies);
    }

    public int size()                  { return currencies.size(); }
    public String getTableNumber()    { return tableNumber; }
    public String getPublicationDate() { return publicationDate; }
}