package com.mertcanspring.config;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.orm.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(basePackages = "com.mertcanspring.repository",
        entityManagerFactoryRef = "vtEntityManagerFactory",
        transactionManagerRef = "vtTransactionManagerFactory")
public class Config {

    @Primary
    @Bean
    @ConfigurationProperties("spring.datasource")
    public DataSourceProperties vtDataSourceProperties() {
        return new DataSourceProperties();
    }

    @Primary
    @Bean
    @ConfigurationProperties("spring.datasource.configuration")
    public DataSource vtDataSource() {
        return vtDataSourceProperties().initializeDataSourceBuilder().type(HikariDataSource.class).build();
    }

    @Primary
    @Bean(name = "vtEntityManagerFactory")
    public LocalContainerEntityManagerFactoryBean vtEntityManagerFactory(EntityManagerFactoryBuilder builder) {
        return builder.dataSource(vtDataSource()).packages("com.mertcanspring.entities").build(); //KENDİ ENTITY PACKAGE
    }

    @Primary
    @Bean
    public PlatformTransactionManager vtTransactionManagerFactory
            (final @Qualifier("vtEntityManagerFactory") LocalContainerEntityManagerFactoryBean vtEntityManagerFactory) {
        return new JpaTransactionManager(vtEntityManagerFactory.getObject());
    }
}
