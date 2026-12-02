package facade;

import java.io.IOException;
import java.net.HttpURLConnection;

/**
 * Facade (Facade design pattern).
 *
 * One simple method instead of three subsystems: the client gives a URL and
 * an attribute name and gets the attribute's value back. How the HTTP request
 * is made, how the response is read and how the JSON is parsed stays hidden.
 */
public class ApiFacade {

    private final HttpRequestHandler requestHandler = new HttpRequestHandler();
    private final ResponseHandler responseHandler = new ResponseHandler();
    private final JsonAttributeExtractor jsonExtractor = new JsonAttributeExtractor();

    /**
     * Sends an HTTP GET request to the URL, reads the JSON response and returns
     * the value of the given attribute. If the attribute appears more than once,
     * the first one in the JSON is returned.
     *
     * @throws IOException              if the URL is invalid or the HTTP request fails
     * @throws IllegalArgumentException if the attribute is not found
     */
    public String getAttributeValueFromJson(String urlString, String attributeName)
            throws IllegalArgumentException, IOException {
        if (attributeName == null || attributeName.isBlank()) {
            throw new IllegalArgumentException("The attribute name is empty");
        }
        HttpURLConnection request = requestHandler.openGetRequest(urlString);   // 1) HTTP request
        String json = responseHandler.readBody(request);                       // 2) response
        return jsonExtractor.extractFirst(json, attributeName);                // 3) parsing
    }
}
