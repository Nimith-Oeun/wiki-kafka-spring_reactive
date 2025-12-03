package com.personal.rest;

import com.personal.service.WikiProducerService;
import com.personal.stream.WikimediaStreamConsumer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/wiki")
@Slf4j
@RequiredArgsConstructor
public class WikiController {

    private final WikimediaStreamConsumer wikimediaStreamConsumer;

    @GetMapping()
    public void publishMessage() {
        wikimediaStreamConsumer.consumeStreamAndPublish();
    }
}
