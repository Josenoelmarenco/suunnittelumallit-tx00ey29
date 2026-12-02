package facade;

import java.io.IOException;

/**
 * The assignment's JokeClient, rewritten to use the facade.
 *
 * The original version opened the HTTP connection, read the response and
 * parsed the JSON itself (about 30 lines). Now one facade call does it all.
 */
public class JokeClient {

    private static final String JOKE_URL = "https://api.chucknorris.io/jokes/random";

    private final ApiFacade api = new ApiFacade();

    public String getRandomJoke() throws IOException {
        return api.getAttributeValueFromJson(JOKE_URL, "value");
    }
}
