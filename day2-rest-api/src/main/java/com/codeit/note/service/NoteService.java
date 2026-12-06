package com.codeit.note.service;

import com.codeit.note.domain.Note;
import java.util.List;
import java.util.UUID;

public interface NoteService {

    Note create(String title, String content);

    Note find(UUID id);

    List<Note> findAll();

    Note update(UUID id, String title, String content);

    void delete(UUID id);
}
