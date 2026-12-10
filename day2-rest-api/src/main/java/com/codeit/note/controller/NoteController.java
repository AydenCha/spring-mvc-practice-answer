package com.codeit.note.controller;

import com.codeit.note.domain.Note;
import com.codeit.note.dto.NoteCreateRequest;
import com.codeit.note.dto.NoteResponse;
import com.codeit.note.dto.NoteUpdateRequest;
import com.codeit.note.service.NoteService;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@ResponseBody
@RequestMapping("/api/notes")
@RequiredArgsConstructor
public class NoteController {

    private final NoteService noteService;

    // POST /api/notes: 노트 만들기 -> 201
    @PostMapping
    public ResponseEntity<NoteResponse> create(@RequestBody NoteCreateRequest request) {
        Note note = noteService.create(request.title(), request.content());
        return ResponseEntity.status(HttpStatus.CREATED).body(NoteResponse.from(note));
    }

    // GET /api/notes: 노트 목록 -> 200
    @GetMapping
    public ResponseEntity<List<NoteResponse>> findAll() {
        List<NoteResponse> responses = noteService.findAll().stream()
                .map(NoteResponse::from)
                .toList();
        return ResponseEntity.ok(responses);
    }

    // GET /api/notes/{note-id}: 노트 하나 -> 200, 없으면 404
    @GetMapping("/{note-id}")
    public ResponseEntity<NoteResponse> find(@PathVariable("note-id") UUID noteId) {
        return ResponseEntity.ok(NoteResponse.from(noteService.find(noteId)));
    }

    // PATCH /api/notes/{note-id}: 노트 고치기 -> 200, 없으면 404
    @PatchMapping("/{note-id}")
    public ResponseEntity<NoteResponse> update(@PathVariable("note-id") UUID noteId,
                                               @RequestBody NoteUpdateRequest request) {
        Note note = noteService.update(noteId, request.title(), request.content());
        return ResponseEntity.ok(NoteResponse.from(note));
    }

    // DELETE /api/notes/{note-id}: 노트 지우기 -> 204, 없으면 404
    @DeleteMapping("/{note-id}")
    public ResponseEntity<Void> delete(@PathVariable("note-id") UUID noteId) {
        noteService.delete(noteId);
        return ResponseEntity.noContent().build();
    }
}
