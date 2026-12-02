package facade;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.nio.charset.StandardCharsets;

/**
 * Subsystem 2 (Facade design pattern): response handling.
 *
 * Sends the prepared request, checks the HTTP status code and reads the
 * response body as text. A failed request is reported as an IOException.
 */
public class ResponseHandler {

    public String readBody(HttpURLConnection connection) throws IOException {
        try {
            int status = connection.getResponseCode();      // the request is actually sent here
            if (status < 200 || status >= 300) {
                throw new IOException("HTTP request failed with status " + status + " for " + connection.getURL());
            }

            try (BufferedReader in = new BufferedReader(
                    new InputStreamReader(connection.getInputStream(), StandardCharsets.UTF_8))) {
                StringBuilder content = new StringBuilder();
                String line;
                while ((line = in.readLine()) != null) {
                    content.append(line);
                }
                return content.toString();
            }
        } finally {
            connection.disconnect();
        }
    }
}
