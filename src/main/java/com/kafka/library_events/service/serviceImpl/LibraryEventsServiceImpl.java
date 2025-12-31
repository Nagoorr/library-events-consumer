package com.kafka.library_events.service.serviceImpl;

import com.kafka.library_events.entity.LibraryEvent;
import com.kafka.library_events.repo.LibraryEventsRepository;
import com.kafka.library_events.service.LibraryEventsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LibraryEventsServiceImpl implements LibraryEventsService {

    @Autowired
    private LibraryEventsRepository libraryEventsRepository;

    @Override
    public void saveLibraryEvents(LibraryEvent libraryEvent) {
        libraryEvent.getBook().setLibraryEvent(libraryEvent);
        libraryEventsRepository.save(libraryEvent);
    }
}
