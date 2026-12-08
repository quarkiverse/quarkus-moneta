package io.quarkiverse.moneta.deployment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Optional;

import org.javamoney.moneta.spi.MonetaryConfig;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

import io.quarkus.test.QuarkusExtensionTest;

/**
 * Verifies that the static-init service registered by {@code MonetaProcessor} hands the build-time
 * properties to Moneta through {@code QuarkusConfigProvider}.
 */
public class MonetaPropertiesTest {

    @RegisterExtension
    static final QuarkusExtensionTest config = new QuarkusExtensionTest()
            .overrideConfigKey("quarkus.moneta.conversion.enabled", "false")
            .overrideConfigKey("quarkus.moneta.conversion.default-chain", "IDENT");

    @Test
    public void buildTimePropertiesReachMoneta() {
        assertEquals(Optional.of("IDENT"), MonetaryConfig.getString("conversion.default-chain"));
        assertEquals(Optional.of("256"), MonetaryConfig.getString("org.javamoney.moneta.Money.defaults.precision"));
        assertEquals(Optional.of("NEVER"), MonetaryConfig.getString("load.IMFRateProvider.type"));
    }
}
