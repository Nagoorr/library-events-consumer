package com.kafka.library_events.consumer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.kafka.library_events.entity.LibraryEvent;
import com.kafka.library_events.service.LibraryEventsService;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class LibraryEventsConsumer {

    @Autowired
    private LibraryEventsService libraryEventsService;

    @Autowired
    private ObjectMapper objectMapper;

    @KafkaListener(
            topics = "library-events",
            groupId = "library-events-group"
    )
    public void onMessage(ConsumerRecord<Integer,String> consumerRecord) throws JsonProcessingException {
        log.info("consume message {} "+ consumerRecord);
        LibraryEvent libraryEvent = objectMapper.readValue(consumerRecord.value(),LibraryEvent.class);
        libraryEventsService.saveLibraryEvents(libraryEvent);
    }
}
