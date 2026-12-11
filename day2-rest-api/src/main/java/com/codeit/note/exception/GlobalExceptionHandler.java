package com.codeit.note.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

// @ControllerAdvice: 모든 Controller에서 난 예외를 이 클래스에서 처리합니다.
// @ResponseBody: 처리 메서드의 반환값을 JSON 응답 본문으로 씁니다.
@ControllerAdvice
@ResponseBody
public class GlobalExceptionHandler {

    // NoteNotFoundException이 나면 404와 오류 응답 JSON을 보냅니다.
    @ExceptionHandler(NoteNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNoteNotFound(NoteNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse("NOTE_NOT_FOUND", e.getMessage()));
    }
}
