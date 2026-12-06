package com.codeit.note.dto;

import com.codeit.note.domain.Note;
import java.time.Instant;
import java.util.UUID;

// 노트 응답 본문
public record NoteResponse(UUID id, String title, String content, Instant createdAt) {

    public static NoteResponse from(Note note) {
        return new NoteResponse(note.getId(), note.getTitle(), note.getContent(), note.getCreatedAt());
    }
}
