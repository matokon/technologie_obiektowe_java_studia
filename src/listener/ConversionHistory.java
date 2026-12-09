package listener;

import converter.ConversionListener;
import converter.ConversionResult;

import java.util.ArrayList;
import java.util.List;

// obserwator  zapamiętuje wszystkie przeliczenia
public class ConversionHistory implements ConversionListener {

    private final List<ConversionResult> history = new ArrayList<>();

    @Override
    public void onConversion(ConversionResult result) {
        history.add(result);
    }

    public void printSummary() {
        IO.println("Historia przeliczeń (" + history.size() + "):");
        for (ConversionResult result : history) {
            IO.println("  " + result);
        }
    }
}
