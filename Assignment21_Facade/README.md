# Assignment 21 — API facade (Facade pattern)

Calling a web API takes three separate jobs: sending an HTTP request, handling
the response, and parsing the JSON that comes back. The assignment's
`JokeClient` did all three itself. This project puts each job in its own
subsystem class and hides them behind one simple method:

```java
String getAttributeValueFromJson(String urlString, String attributeName)
        throws IllegalArgumentException, IOException;
```

This is the **Facade** design pattern.

## The pattern in this project

| Role (GoF / course slides) | Class | Responsibility |
|----------------------------|-------|----------------|
| **Facade** | `ApiFacade` | One method, `getAttributeValueFromJson`, that uses the three subsystems in the right order. |
| **Subsystem class** | `HttpRequestHandler` | HTTP request handling: validates the URL and prepares a GET request (timeouts, `Accept: application/json`). |
| **Subsystem class** | `ResponseHandler` | Response handling: sends the request, checks the status code and reads the body. |
| **Subsystem class** | `JsonAttributeExtractor` | Data parsing: parses the JSON with JSON.simple and finds the attribute. |
| **Client** | `JokeClient`, `Main` | Use only the facade. |

The subsystem classes do not know the facade exists. The client could still
use them directly if it needed something the facade does not offer.

## Error handling

| Situation | Exception |
|-----------|-----------|
| URL empty, malformed, not absolute, or not HTTP/HTTPS | `IOException` |
| The request fails: unknown host, no connection, timeout | `IOException` (for example `UnknownHostException`, a subclass) |
| The server answers with a status outside 200–299 (e.g. 404) | `IOException` |
| The response is not valid JSON | `IOException` (the response could not be handled) |
| The attribute is not found | `IllegalArgumentException` |
| The attribute name is empty | `IllegalArgumentException` |

## Finding the attribute

The JSON is searched completely, including nested objects and arrays, so an
attribute such as `EUR`, which is inside `rates` in the exchange rate API, is
found too.

If several attributes have the same name, the **first one in the JSON text**
is returned. JSON.simple normally stores objects in a `HashMap`, which does not
keep the order of the attributes, so the parser is given a `ContainerFactory`
that creates a `LinkedHashMap` instead. The search then goes through the
document depth-first, in the order it is written. For example, in
`{"a": {"id": 1}, "id": 2}` the value of `id` is `1`.

The value is returned as text: strings as they are, numbers and booleans as
text, and nested objects or arrays as JSON text.

## The JokeClient, before and after

The original `JokeClient` had about 30 lines of connection, reading and parsing
code. Using the facade, it becomes:

```java
public String getRandomJoke() throws IOException {
    return api.getAttributeValueFromJson(JOKE_URL, "value");
}
```

## Output

`Main` shows a Chuck Norris joke through `JokeClient`, three values from the
exchange rate API (`base`, `date`, and `EUR` nested inside `rates`), and one
example of each kind of error. The joke and the rates change on every run. The
error section looks like this:

```
=== 3) Error handling ===
value -> IOException: Invalid URL: this is not a url
value -> IOException (UnknownHostException): no-such-host.invalid
value -> IOException: HTTP request failed with status 404 for https://api.chucknorris.io/no-such-page
no_such_attribute -> IllegalArgumentException: Attribute not found: no_such_attribute
```

The third line shows the status code the server returns for a page that does
not exist (normally 404).

The calls are synchronous, as the assignment allows.

## Run

The project needs the JSON.simple library, so it is a small **Maven** project
(like Assignments 11, 17 and 19).

- **IntelliJ IDEA:** open the `Assignment21_Facade` folder (detected as a Maven
  project) and run `facade.Main`.
- **Command line:** `mvn compile exec:java -Dexec.mainClass=facade.Main`

An internet connection is needed for the API calls.

## Files

- `ApiFacade.java` — the facade.
- `HttpRequestHandler.java`, `ResponseHandler.java`, `JsonAttributeExtractor.java` — the subsystems.
- `JokeClient.java` — the assignment's joke client, rewritten to use the facade.
- `Main.java` — the demonstrations.
