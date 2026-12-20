package com.masmatix.suite;

import org.springframework.boot.autoconfigure.flyway.FlywayMigrationStrategy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

/**
 * Tests: every Spring context starts from an empty, freshly migrated database, so test classes do not see each
 * other's rows (the seed data is loaded again on start-up).
 */
@Configuration
@Profile("test")
class CleanDatabaseConfig {

    @Bean
    FlywayMigrationStrategy cleanThenMigrate() {
        return flyway -> {
            flyway.clean();
            flyway.migrate();
        };
    }
}
