package com.kafka.library_events.entity;

import com.kafka.library_events.enums.LibraryEventType;
import jakarta.persistence.*;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class LibraryEvent {
    @Id
    private Integer libraryEventId;
    @Enumerated(EnumType.STRING)
    private LibraryEventType libraryEventType;
    @OneToOne(mappedBy = "libraryEvent",cascade = CascadeType.ALL)
    @ToString.Exclude
    private Book book;
}
