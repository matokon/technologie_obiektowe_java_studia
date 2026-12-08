package source;

import model.Currency;
import model.CurrencyTable;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.ByteArrayInputStream;
import java.math.BigDecimal;

public class NbpXmlParser {

    public CurrencyTable parse(byte[] data) throws Exception {
        DocumentBuilder builder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
        Document document = builder.parse(new ByteArrayInputStream(data));
        Element root = document.getDocumentElement();

        String tableNumber = getText(root, "numer_tabeli");
        String publicationDate = getText(root, "data_publikacji");
        CurrencyTable table = new CurrencyTable(tableNumber, publicationDate);

        NodeList positions = root.getElementsByTagName("pozycja");
        for (int i = 0; i < positions.getLength(); i++) {
            Element position = (Element) positions.item(i);

            String code = getText(position, "kod_waluty");
            String name = getText(position, "nazwa_waluty");
            int multiplier = Integer.parseInt(getText(position, "przelicznik"));
            BigDecimal rate = new BigDecimal(getText(position, "kurs_sredni").replace(',', '.'));

            table.add(new Currency(code, name, multiplier, rate));
        }

        table.add(new Currency("PLN", "złoty polski", 1, BigDecimal.ONE));
        return table;
    }

    private String getText(Element parent, String tagName) {
        return parent.getElementsByTagName(tagName).item(0).getTextContent().trim();
    }
}