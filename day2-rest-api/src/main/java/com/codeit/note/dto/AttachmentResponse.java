package com.codeit.note.dto;

// 첨부 파일 업로드 결과: {"fileName": "...", "size": 1234}
public record AttachmentResponse(String fileName, long size) {
}
