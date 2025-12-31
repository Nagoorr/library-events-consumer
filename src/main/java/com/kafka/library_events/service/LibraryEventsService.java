package com.kafka.library_events.service;

import com.kafka.library_events.entity.LibraryEvent;

public interface LibraryEventsService {
    void saveLibraryEvents(LibraryEvent libraryEvent);
}
