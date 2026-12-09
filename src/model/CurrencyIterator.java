package model;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class CurrencyIterator implements Iterator<Currency> {

    private final List<Currency> currencies;
    private int position = 0;

    public CurrencyIterator(List<Currency> currencies) {
        this.currencies = currencies;
    }

    @Override
    public boolean hasNext() {
        return position < currencies.size();
    }

    @Override
    public Currency next() {
        if (!hasNext()) {
            throw new NoSuchElementException("Brak kolejnych walut");
        }
        return currencies.get(position++);
    }
}
