package facade;

import java.io.IOException;

/**
 * Client (Facade design pattern): demonstrates the facade with two real APIs
 * and shows how each kind of error is reported.
 */
public class Main {

    private static final String JOKE_URL = "https://api.chucknorris.io/jokes/random";
    private static final String RATES_URL = "https://api.fxratesapi.com/latest";

    public static void main(String[] args) {
        ApiFacade api = new ApiFacade();

        System.out.println("=== 1) Chuck Norris joke through JokeClient (uses the facade) ===");
        try {
            System.out.println(new JokeClient().getRandomJoke());
        } catch (Exception e) {
            System.out.println("Could not get a joke: " + e.getMessage());
        }

        System.out.println();
        System.out.println("=== 2) Another API: latest foreign exchange rates ===");
        show(api, RATES_URL, "base");
        show(api, RATES_URL, "date");
        show(api, RATES_URL, "EUR");    // nested inside "rates": found by the search

        System.out.println();
        System.out.println("=== 3) Error handling ===");
        show(api, "this is not a url", "value");                                // invalid URL
        show(api, "https://no-such-host.invalid/jokes", "value");               // request fails: unknown host
        show(api, "https://api.chucknorris.io/no-such-page", "value");          // request fails: HTTP error status
        show(api, JOKE_URL, "no_such_attribute");                               // attribute not found
    }

    /** Calls the facade and prints the value, or which exception was thrown and why. */
    private static void show(ApiFacade api, String url, String attribute) {
        try {
            String value = api.getAttributeValueFromJson(url, attribute);
            System.out.println(attribute + " = " + value);
        } catch (IOException e) {
            // Some failures arrive as subclasses of IOException, e.g. UnknownHostException
            String type = e.getClass().getSimpleName();
            String detail = type.equals("IOException") ? "" : " (" + type + ")";
            System.out.println(attribute + " -> IOException" + detail + ": " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println(attribute + " -> IllegalArgumentException: " + e.getMessage());
        }
    }
}
