package listener;

import converter.ConversionListener;
import converter.ConversionResult;

// obserwator wypisuje wynik każdego przeliczenia na ekran.
public class ConsoleResultPrinter implements ConversionListener {

    @Override
    public void onConversion(ConversionResult result) {
        IO.println(result);
    }
}
