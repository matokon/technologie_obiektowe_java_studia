package source;

import model.CurrencyTable;

public class NbpRateProvider implements RateProvider {

    private final NbpDownloader downloader = new NbpDownloader();
    private final NbpXmlParser parser = new NbpXmlParser();

    @Override
    public CurrencyTable loadRates() throws Exception {
        byte[] data = downloader.download();
        return parser.parse(data);
    }
}