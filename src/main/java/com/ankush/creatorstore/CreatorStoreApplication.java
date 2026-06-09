package com.ankush.creatorstore;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CreatorStoreApplication {

    public static void main(String[] args) {

        // Configuration of dotenv-java , ignore if any thing missing and load the content of .env file
        Dotenv dotenv = Dotenv.configure().ignoreIfMissing().load();

        dotenv.entries().forEach(entry -> System.setProperty(
                entry.getKey(), entry.getValue()
        ));

        SpringApplication.run(CreatorStoreApplication.class, args);
    }

}
