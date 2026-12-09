package session;

// interfejs stanu
public interface SessionState {

    String prompt();

    void handle(ConversionSession session, String input);
}
