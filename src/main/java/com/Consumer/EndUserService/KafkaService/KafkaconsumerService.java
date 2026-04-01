package com.Consumer.EndUserService.KafkaService;

import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.KafkaListener;

@Configuration
public class KafkaconsumerService {

    @KafkaListener(topics = AppConstants.update_location,groupId = AppConstants.group)
    public void updateLocation(String value){

        System.out.println(value);

    }
}
