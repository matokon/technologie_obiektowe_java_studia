package source;

import model.CurrencyTable;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileRateProvider implements RateProvider {

    private static final Path PATH = Path.of("data", "fromfile.xml");
    private final NbpXmlParser parser = new NbpXmlParser();

    public CurrencyTable loadRates() throws Exception {
        if (!Files.exists(PATH)) {
            throw new IOException("brak pliku " + PATH);
        }
        byte[] data = Files.readAllBytes(PATH);
        return parser.parse(data);
    }

}
