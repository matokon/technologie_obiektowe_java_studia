package converter;

import model.Currency;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class CurrencyConverter {

    public BigDecimal convert(BigDecimal amount, Currency from, Currency to) {
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Kwota musi być dodatnia");
        }
        BigDecimal amountInPln = amount
                .multiply(from.getRate())
                .divide(BigDecimal.valueOf(from.getMultiplier()), 10, RoundingMode.HALF_UP);

        return amountInPln
                .multiply(BigDecimal.valueOf(to.getMultiplier()))
                .divide(to.getRate(), 2, RoundingMode.HALF_UP);
    }
}