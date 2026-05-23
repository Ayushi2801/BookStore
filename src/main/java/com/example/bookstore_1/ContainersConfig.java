package com.example.bookstore_1;

import io.micrometer.core.instrument.binder.db.PostgreSQLDatabaseMetrics;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.utility.DockerImageName;

/*      Spring Boot Test
        ↓
        ContainersConfig bean loads
        ↓
        PostgreSQLContainer starts
        ↓
        Testcontainers asks Docker:
        "Start postgres:16-alpine"
        ↓
        Temporary PostgreSQL DB starts
        ↓
        Tests connect to it
*/

@TestConfiguration(proxyBeanMethods = false)
public class ContainersConfig
{
    @Bean
    PostgreSQLContainer<?> postgreSQLContainer()
    {
        return new PostgreSQLContainer<>(DockerImageName.parse("postgres:16-alpine"));
    }
}
