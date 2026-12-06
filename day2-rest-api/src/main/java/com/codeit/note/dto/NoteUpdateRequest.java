package com.codeit.note.dto;

// 노트 수정 요청 본문: 바꿀 필드만 보냅니다.
public record NoteUpdateRequest(String title, String content) {
}
