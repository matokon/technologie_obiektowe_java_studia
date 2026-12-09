package session;

import model.Currency;

// stan 3 - waluta docelowa
public class TargetCurrencyState implements SessionState {

    @Override
    public String prompt() {
        return "Na walutę: ";
    }

    @Override
    public void handle(ConversionSession session, String input) {
        Currency to = session.getTable().findByCode(input);
        // wynik wypisze obserwator
        session.getConverter().convert(session.getAmount(), session.getFrom(), to);
        session.setState(new AmountState());
    }
}
