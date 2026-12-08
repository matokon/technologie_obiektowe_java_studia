package model;

import java.util.ArrayList;
import java.util.List;

public class CurrencyTable {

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
        for (Currency currency : currencies) {
            if (currency.getCode().equalsIgnoreCase(code.trim())) {
                return currency;
            }
        }
        throw new IllegalArgumentException("Nieznana waluta: " + code);
    }

    public List<Currency> getAll() {
        return List.copyOf(currencies);
    }

    public String getTableNumber()     { return tableNumber; }
    public String getPublicationDate() { return publicationDate; }
}