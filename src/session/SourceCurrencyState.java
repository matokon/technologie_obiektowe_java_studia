package session;

// stan 2 - waluta źródłowa
public class SourceCurrencyState implements SessionState {

    @Override
    public String prompt() {
        return "Z waluty: ";
    }

    @Override
    public void handle(ConversionSession session, String input) {
        session.setFrom(session.getTable().findByCode(input));
        session.setState(new TargetCurrencyState());
    }
}
