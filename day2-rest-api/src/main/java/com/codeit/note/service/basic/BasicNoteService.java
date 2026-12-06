package com.codeit.note.service.basic;

import com.codeit.note.domain.Note;
import com.codeit.note.exception.NoteNotFoundException;
import com.codeit.note.repository.NoteRepository;
import com.codeit.note.service.NoteService;
import java.time.Clock;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor // final 필드를 받는 생성자를 Lombok이 만들어 줍니다.
public class BasicNoteService implements NoteService {

    private static final Logger log = LoggerFactory.getLogger(BasicNoteService.class);

    private final NoteRepository noteRepository;
    private final Clock clock;

    @Override
    public Note create(String title, String content) {
        // {} 자리에 뒤의 값이 들어갑니다.
        log.debug("노트 저장을 시작합니다. 제목: {}", title);
        Note note = noteRepository.save(new Note(title, content, Instant.now(clock)));
        log.info("노트를 저장했습니다. {}", note);
        return note;
    }

    @Override
    public Note find(UUID id) {
        return noteRepository.findById(id)
                .orElseThrow(() -> new NoteNotFoundException(id));
    }

    @Override
    public List<Note> findAll() {
        return noteRepository.findAll();
    }

    @Override
    public Note update(UUID id, String title, String content) {
        Note note = find(id);          // 없으면 NoteNotFoundException
        note.update(title, content);
        return noteRepository.save(note); // 파일 저장소는 같은 파일을 덮어씁니다.
    }

    @Override
    public void delete(UUID id) {
        find(id);                      // 없으면 NoteNotFoundException
        noteRepository.deleteById(id);
    }
}
