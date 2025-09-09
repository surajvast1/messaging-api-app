package org.example.messagingapiapp2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.converter.json.GsonBuilderUtils;

@SpringBootApplication
public class MessagingApiApp2Application {

    public static void main(String[] args) {

        SpringApplication.run(MessagingApiApp2Application.class, args);
        System.out.println("Server Started");
    }

}
