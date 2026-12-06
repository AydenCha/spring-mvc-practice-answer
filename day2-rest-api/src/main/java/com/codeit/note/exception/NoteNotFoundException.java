package com.codeit.note.exception;

import java.util.UUID;

public class NoteNotFoundException extends RuntimeException {

    public NoteNotFoundException(UUID id) {
        super("노트가 없습니다: " + id);
    }
}
