package com.personal.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import static java.lang.String.format;

@Service
@RequiredArgsConstructor
@Slf4j
public class WikiProducerService {

    private final KafkaTemplate<String,String> kafkaTemplate;

    public void sendMessage(String message) {
//        log.info(format("Sending message to Nimith topic: %s", message));
        kafkaTemplate.send("WikiTopic", message);
    }
}
