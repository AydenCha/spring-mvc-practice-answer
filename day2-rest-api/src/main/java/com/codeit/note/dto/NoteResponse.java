package com.codeit.note.dto;

import com.codeit.note.domain.Note;
import java.time.Instant;
import java.util.UUID;

// 노트 응답 본문
public record NoteResponse(UUID id, String title, String content, Instant createdAt) {

    // Note(도메인 객체)에서 응답에 필요한 값만 꺼내 NoteResponse를 만듭니다.
    public static NoteResponse from(Note note) {
        return new NoteResponse(note.getId(), note.getTitle(), note.getContent(), note.getCreatedAt());
    }
}
