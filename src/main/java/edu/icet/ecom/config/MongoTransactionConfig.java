package edu.icet.ecom.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.MongoDatabaseFactory;
import org.springframework.data.mongodb.MongoTransactionManager;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * MongoDB Configuration for Notes API
 *
 * This configuration enables transaction support for MongoDB operations.
 * Transactions ensure data consistency across multiple operations.
 */
@Configuration
@EnableTransactionManagement
public class MongoTransactionConfig {

    /**
     * Create a MongoTransactionManager bean to manage MongoDB transactions
     *
     * @param dbFactory MongoDB database factory
     * @return MongoTransactionManager bean
     */
    @Bean
    MongoTransactionManager transactionManager(MongoDatabaseFactory dbFactory) {
        return new MongoTransactionManager(dbFactory);
    }
}

