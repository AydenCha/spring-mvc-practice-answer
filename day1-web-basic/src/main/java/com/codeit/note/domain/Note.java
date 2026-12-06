package com.codeit.note.domain;

import java.io.Serializable;
import java.time.Instant;
import java.util.UUID;
import lombok.Getter;

@Getter
public class Note implements Serializable {

    private static final long serialVersionUID = 1L;

    private final UUID id;
    private final Instant createdAt;
    private String title;
    private String content;

    public Note(String title, String content, Instant createdAt) {
        this.id = UUID.randomUUID();
        this.createdAt = createdAt;
        this.title = title;
        this.content = content;
    }

    @Override
    public String toString() {
        return "Note{title='" + title + "', content='" + content + "'}";
    }
}
