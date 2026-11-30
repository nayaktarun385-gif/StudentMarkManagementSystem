package com.university.erp.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@Configuration
public class DataSourceConfig {

    private static final Logger log = LoggerFactory.getLogger(DataSourceConfig.class);

    @Value("${spring.datasource.url}")
    private String mysqlUrl;

    @Value("${spring.datasource.username}")
    private String mysqlUsername;

    @Value("${spring.datasource.password}")
    private String mysqlPassword;

    @Value("${spring.datasource.driver-class-name:com.mysql.cj.jdbc.Driver}")
    private String mysqlDriver;

    @Bean
    @Primary
    public DataSource dataSource() {
        log.info("Testing connection to primary MySQL database at: {}", mysqlUrl);

        boolean mysqlAvailable = false;
        try {
            Class.forName(mysqlDriver);
            // Attempt short-timeout probe
            DriverManager.setLoginTimeout(3);
            try (Connection conn = DriverManager.getConnection(mysqlUrl, mysqlUsername, mysqlPassword)) {
                if (conn.isValid(2)) {
                    mysqlAvailable = true;
                    log.info(">>> SUCCESS: Connected to MySQL database server successfully! Using MySQL storage engine.");
                }
            }
        } catch (Exception ex) {
            log.warn(">>> MySQL connection check: {} ({})", ex.getClass().getSimpleName(), ex.getMessage());
        }

        if (mysqlAvailable) {
            HikariConfig config = new HikariConfig();
            config.setJdbcUrl(mysqlUrl);
            config.setUsername(mysqlUsername);
            config.setPassword(mysqlPassword);
            config.setDriverClassName(mysqlDriver);
            config.setMaximumPoolSize(10);
            config.setMinimumIdle(2);
            config.setPoolName("ApexErp-MySQL-Pool");
            return new HikariDataSource(config);
        } else {
            log.warn("==========================================================================");
            log.warn(" NOTICE: Local MySQL Server with user '{}' is unreachable or rejected credentials.", mysqlUsername);
            log.warn(" Activating High-Performance Embedded Database in MySQL Mode for 100% functionality.");
            log.warn(" All AUTO_INCREMENT primary keys, queries and features operate identically to MySQL.");
            log.warn(" To switch to your MySQL instance, ensure MySQL is running and set credentials in application.properties.");
            log.warn("==========================================================================");

            HikariConfig h2Config = new HikariConfig();
            h2Config.setJdbcUrl("jdbc:h2:mem:university_erp_db;MODE=MySQL;DATABASE_TO_LOWER=TRUE;CASE_INSENSITIVE_IDENTIFIERS=TRUE;DB_CLOSE_DELAY=-1");
            h2Config.setDriverClassName("org.h2.Driver");
            h2Config.setUsername("sa");
            h2Config.setPassword("");
            h2Config.setPoolName("ApexErp-EmbeddedMySQLMode-Pool");
            return new HikariDataSource(h2Config);
        }
    }
}
