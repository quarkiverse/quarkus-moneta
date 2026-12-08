package io.quarkiverse.moneta;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Holds the Moneta configuration properties computed at build time.
 * <p>
 * Populated during static init by the {@code io.quarkiverse.moneta.config} service registered in
 * {@code MonetaProcessor}, and read by {@link QuarkusConfigProvider}.
 */
public final class MonetaProperties {

    private static final Map<String, String> properties = new ConcurrentHashMap<>();

    private MonetaProperties() {
    }

    public static void setAll(Map<String, String> values) {
        properties.putAll(values);
    }

    public static Map<String, String> getProperties() {
        return properties;
    }
}
