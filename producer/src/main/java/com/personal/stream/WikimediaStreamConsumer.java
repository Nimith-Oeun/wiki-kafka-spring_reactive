package com.personal.stream;

import com.personal.service.WikiProducerService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@Slf4j
public class WikimediaStreamConsumer {

    private final WebClient webClient;
    private final WikiProducerService producer;

    public WikimediaStreamConsumer(WebClient.Builder webClientBuilder, WikiProducerService producer) {
        this.webClient = webClientBuilder
                .baseUrl("https://stream.wikimedia.org/v2")
                .build();
        this.producer = producer;
    }

    public void consumeStreamAndPublish() {
        webClient.get()
                .uri("/stream/recentchange")
                .retrieve()
                .bodyToFlux(String.class)
                .subscribe(event -> {
                    log.info("Received event: {}", event);
                    producer.sendMessage(event);
                }, error -> log.error("Error in stream: ", error));
    }
}
