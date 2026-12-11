package com.codeit.note.exception;

import java.util.UUID;

// 노트를 찾지 못했을 때 던지는 예외입니다. RuntimeException이라 throws를 적지 않아도 됩니다.
public class NoteNotFoundException extends RuntimeException {

    // 없는 id를 메시지에 넣어 부모에 넘깁니다. e.getMessage()로 꺼낼 수 있습니다.
    public NoteNotFoundException(UUID id) {
        super("노트가 없습니다: " + id);
    }
}
