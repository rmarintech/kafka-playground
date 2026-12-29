package com.rubenmarin.kafkaplayground;

import org.springframework.boot.SpringApplication;

public class TestKafkaPlaygroundApplication {

    public static void main(String[] args) {
        SpringApplication.from(KafkaPlaygroundApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
