package com.codeit.note.controller;

import com.codeit.note.domain.Note;
import com.codeit.note.service.NoteService;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/api/notes")
@RequiredArgsConstructor
public class NoteQueryController {

    private final NoteService noteService;

    // GET /api/notes/count: 저장된 노트 수
    @GetMapping("/count")
    @ResponseBody
    public Map<String, Integer> count() {
        return Map.of("count", noteService.findAll().size());
    }

    // GET /api/notes: 노트 목록
    @GetMapping
    @ResponseBody
    public List<Note> findAll() {
        return noteService.findAll();
    }
}
