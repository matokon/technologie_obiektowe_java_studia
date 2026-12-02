import model.Currency;
import source.NbpDownloader;
import java.math.BigDecimal;

void main() throws Exception {
    Currency usd = new Currency("USD", "dolar amerykański", 1, new BigDecimal("4.05"));
    Currency jpy = new Currency("JPY", "jen japoński", 100, new BigDecimal("2.65"));

    NbpDownloader nbpDownloader = new NbpDownloader();
    byte[] data = nbpDownloader.download();
    String text = new String(data, Charset.forName("ISO-8859-2"));
    IO.println(text);
//    IO.println(jpy);


}