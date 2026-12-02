package facade;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.json.simple.JSONValue;
import org.json.simple.parser.ContainerFactory;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

/**
 * Subsystem 3 (Facade design pattern): data parsing.
 *
 * Parses a JSON text with JSON.simple and finds the value of an attribute,
 * searching the whole document, including nested objects and arrays.
 */
public class JsonAttributeExtractor {

    /** Marks "attribute not found" (an attribute can legally have the value null). */
    private static final Object NOT_FOUND = new Object();

    /**
     * Makes JSON.simple keep the attributes in the order they are written,
     * so "the first one found" means the first one in the JSON text.
     */
    @SuppressWarnings("rawtypes")   // JSON.simple's ContainerFactory uses raw Map and List
    private static final ContainerFactory KEEP_ORDER = new ContainerFactory() {
        @Override
        public Map createObjectContainer() {
            return new LinkedHashMap();
        }

        @Override
        public List creatArrayContainer() {      // the method name is spelled this way in JSON.simple
            return new ArrayList();
        }
    };

    /**
     * Returns the value of the first attribute with the given name.
     *
     * @throws IOException              if the text is not valid JSON
     * @throws IllegalArgumentException if no attribute has that name
     */
    public String extractFirst(String json, String attributeName) throws IOException {
        Object document;
        try {
            document = new JSONParser().parse(json, KEEP_ORDER);
        } catch (ParseException e) {
            throw new IOException("The response is not valid JSON", e);
        }

        Object value = findFirst(document, attributeName);
        if (value == NOT_FOUND) {
            throw new IllegalArgumentException("Attribute not found: " + attributeName);
        }
        return asText(value);
    }

    /** Depth-first search in document order: the first match in the JSON text wins. */
    private Object findFirst(Object node, String attributeName) {
        if (node instanceof Map) {
            for (Object entryObject : ((Map<?, ?>) node).entrySet()) {
                Map.Entry<?, ?> entry = (Map.Entry<?, ?>) entryObject;
                if (attributeName.equals(entry.getKey())) {
                    return entry.getValue();
                }
                Object nested = findFirst(entry.getValue(), attributeName);
                if (nested != NOT_FOUND) {
                    return nested;
                }
            }
        } else if (node instanceof List) {
            for (Object element : (List<?>) node) {
                Object nested = findFirst(element, attributeName);
                if (nested != NOT_FOUND) {
                    return nested;
                }
            }
        }
        return NOT_FOUND;
    }

    /** Text as it is; objects and arrays as JSON text; numbers, booleans and null as text. */
    private String asText(Object value) {
        if (value instanceof String) {
            return (String) value;
        }
        if (value instanceof Map || value instanceof List) {
            return JSONValue.toJSONString(value);
        }
        return String.valueOf(value);
    }
}
