package converter;

import model.Currency;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

// Wzorzec obserwator CurrencyConverter jest obiektem obserwowanym.
// Trzyma listę obserwatorów i powiadamia ich po każdym przeliczeniu.
public class CurrencyConverter {

    private final List<ConversionListener> listeners = new ArrayList<>();

    public void addListener(ConversionListener listener) {
        listeners.add(listener);
    }

    public void removeListener(ConversionListener listener) {
        listeners.remove(listener);
    }

    public BigDecimal convert(BigDecimal amount, Currency from, Currency to) {
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Kwota musi być dodatnia");
        }
        BigDecimal amountInPln = amount
                .multiply(from.getRate())
                .divide(BigDecimal.valueOf(from.getMultiplier()), 10, RoundingMode.HALF_UP);

        BigDecimal result = amountInPln
                .multiply(BigDecimal.valueOf(to.getMultiplier()))
                .divide(to.getRate(), 2, RoundingMode.HALF_UP);

        notifyListeners(new ConversionResult(amount, from, to, result));
        return result;
    }

    private void notifyListeners(ConversionResult result) {
        for (ConversionListener listener : listeners) {
            listener.onConversion(result);
        }
    }
}
