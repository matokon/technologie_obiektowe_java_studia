package session;

import java.math.BigDecimal;
import java.util.regex.Pattern;

// stan 1 - kwota
public class AmountState implements SessionState {

    private static final Pattern AMOUNT_FORMAT = Pattern.compile("\\d{1,12}([.,]\\d{1,4})?");

    @Override
    public String prompt() {
        return "Kwota (q = wyjście): ";
    }

    @Override
    public void handle(ConversionSession session, String input) {
        if (!AMOUNT_FORMAT.matcher(input).matches()) {
            throw new IllegalArgumentException("To nie jest poprawna kwota: " + input);
        }
        BigDecimal amount = new BigDecimal(input.replace(',', '.'));
        if (amount.signum() <= 0) {
            throw new IllegalArgumentException("Kwota musi być większa od zera");
        }
        session.setAmount(amount);
        session.setState(new SourceCurrencyState());
    }
}
