package session;

import converter.CurrencyConverter;
import model.Currency;
import model.CurrencyTable;

import java.math.BigDecimal;

// kontekst - trzyma aktualny stan
public class ConversionSession {

    private final CurrencyTable table;
    private final CurrencyConverter converter;

    private SessionState state = new AmountState();
    private boolean finished = false;

    private BigDecimal amount;
    private Currency from;

    public ConversionSession(CurrencyTable table, CurrencyConverter converter) {
        this.table = table;
        this.converter = converter;
    }

    public String prompt() {
        return state.prompt();
    }

    public void handle(String input) {
        // q kończy program
        if (input == null || input.trim().equalsIgnoreCase("q")) {
            finished = true;
            return;
        }
        try {
            state.handle(this, input.trim());
        } catch (IllegalArgumentException e) {
            // przy błędzie zostajemy w tym samym stanie
            IO.println("Błąd: " + e.getMessage());
        }
    }

    public boolean isFinished() {
        return finished;
    }

    // dostępne tylko dla stanów
    void setState(SessionState state)  { this.state = state; }
    void setAmount(BigDecimal amount)  { this.amount = amount; }
    void setFrom(Currency from)        { this.from = from; }

    BigDecimal getAmount()             { return amount; }
    Currency getFrom()                 { return from; }
    CurrencyTable getTable()           { return table; }
    CurrencyConverter getConverter()   { return converter; }
}
