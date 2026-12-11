package com.codeit.note.exception;

// 오류 응답 본문: {"code": "...", "message": "..."}
public record ErrorResponse(String code, String message) {
}
