package com.codeit.note.dto;

// 노트 생성 요청 본문: {"title": "...", "content": "..."}
public record NoteCreateRequest(String title, String content) {
}
