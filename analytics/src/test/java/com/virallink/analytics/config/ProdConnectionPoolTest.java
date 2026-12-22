package com.virallink.analytics.config;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.IOException;
import java.util.Properties;
import org.junit.jupiter.api.Test;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.support.PropertiesLoaderUtils;

/** Production must hold no idle database connections, or Neon never suspends and its free compute hours run out. */
class ProdConnectionPoolTest {

    @Test
    void prodProfileKeepsNoIdleConnections() throws IOException {
        Properties effective = new Properties();
        for (String file : new String[] {"application.properties", "application-prod.properties"}) {
            effective.putAll(PropertiesLoaderUtils.loadProperties(new ClassPathResource(file))); // prod wins, as in Spring
        }

        assertEquals("0", effective.getProperty("spring.datasource.hikari.minimum-idle"));
        assertEquals("0", effective.getProperty("spring.datasource.hikari.keepalive-time"));
        assertEquals("60000", effective.getProperty("spring.datasource.hikari.idle-timeout"));
    }
}
