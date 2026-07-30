package com.example.spring_mongodb_jwt_api.config;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.AbstractMongoClientConfiguration;

@Configuration
public class MongoConfig extends AbstractMongoClientConfiguration {


    @Override
    protected String getDatabaseName() {
        return "mongodb_api_db";
    }


    @Override
    public MongoClient mongoClient() {

        ConnectionString connectionString =
                new ConnectionString(
                        "mongodb://admin:admin123@localhost:27017/mongodb_api_db?authSource=admin"
                );


        MongoClientSettings settings =
                MongoClientSettings.builder()
                        .applyConnectionString(connectionString)
                        .build();


        return MongoClients.create(settings);
    }


    @Override
    protected boolean autoIndexCreation() {
        return true;
    }
}