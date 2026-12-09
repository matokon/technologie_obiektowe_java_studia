package converter;

import model.Currency;

import java.math.BigDecimal;

// wynik jednego przeliczenia
public record ConversionResult(BigDecimal amount, Currency from, Currency to, BigDecimal result) {

    @Override
    public String toString() {
        return amount + " " + from.getCode() + " = " + result + " " + to.getCode();
    }
}
