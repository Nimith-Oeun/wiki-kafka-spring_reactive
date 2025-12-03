package com.personal.service;


import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import static java.lang.String.format;

@Service
@Slf4j
public class WikiConsumer {


    @KafkaListener(topics = "WikiTopic" , groupId = "wikiGroup")
    public void consumeMessage(String message) {

        log.info(format("Consuming message from Wikimedia topic:: %s" , message));

    }


}
