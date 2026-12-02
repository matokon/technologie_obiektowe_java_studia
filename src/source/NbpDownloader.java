package source;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class NbpDownloader {

    private static final String URL = "https://static.nbp.pl/dane/kursy/xml/LastA.xml";

    private final HttpClient client = HttpClient.newHttpClient();

    public byte[] download() throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder(URI.create(URL)).GET().build();
        HttpResponse<byte[]> response = client.send(request, HttpResponse.BodyHandlers.ofByteArray());

        if (response.statusCode() != 200) {
            throw new IOException("NBP zwrócił kod " + response.statusCode());
        }
        return response.body();
    }
}