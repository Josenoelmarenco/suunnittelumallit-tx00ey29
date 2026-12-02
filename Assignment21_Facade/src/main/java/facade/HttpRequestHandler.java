package facade;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;

/**
 * Subsystem 1 (Facade design pattern): HTTP request handling.
 *
 * Turns a URL string into an HTTP GET request that is ready to be sent.
 * Any problem with the URL is reported as an IOException.
 */
public class HttpRequestHandler {

    private static final int CONNECT_TIMEOUT_MS = 5_000;
    private static final int READ_TIMEOUT_MS = 10_000;

    public HttpURLConnection openGetRequest(String urlString) throws IOException {
        if (urlString == null || urlString.isBlank()) {
            throw new IOException("The URL is empty");
        }

        URL url;
        try {
            url = new URI(urlString.trim()).toURL();
        } catch (URISyntaxException | IllegalArgumentException e) {
            // URISyntaxException: not a valid URI; IllegalArgumentException: not an absolute URL
            throw new IOException("Invalid URL: " + urlString, e);
        }

        URLConnection connection = url.openConnection();
        if (!(connection instanceof HttpURLConnection)) {
            throw new IOException("Not an HTTP or HTTPS URL: " + urlString);
        }

        HttpURLConnection http = (HttpURLConnection) connection;
        http.setRequestMethod("GET");
        http.setRequestProperty("Accept", "application/json");
        http.setConnectTimeout(CONNECT_TIMEOUT_MS);
        http.setReadTimeout(READ_TIMEOUT_MS);
        return http;
    }
}
