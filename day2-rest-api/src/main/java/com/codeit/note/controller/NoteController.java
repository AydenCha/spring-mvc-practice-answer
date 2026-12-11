package com.codeit.note.controller;

import com.codeit.note.domain.Note;
import com.codeit.note.dto.NoteCreateRequest;
import com.codeit.note.dto.NoteResponse;
import com.codeit.note.service.NoteService;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

// @Controller: 요청을 처리하는 Controller Bean으로 등록합니다.
// @ResponseBody: 클래스에 붙였으므로 모든 메서드의 반환값이 JSON 응답 본문이 됩니다.
// @RequestMapping: 모든 핸들러 메서드 주소 앞에 /api/notes를 붙입니다.
// @RequiredArgsConstructor: final 필드를 받는 생성자를 Lombok이 만들어 생성자 주입이 됩니다.
@Controller
@ResponseBody
@RequestMapping("/api/notes")
@RequiredArgsConstructor
public class NoteController {

    // 노트 만들기와 조회를 맡길 서비스입니다.
    private final NoteService noteService;

    // POST /api/notes: JSON 본문으로 노트 만들기 -> 201
    @PostMapping
    public ResponseEntity<NoteResponse> create(@RequestBody NoteCreateRequest request) {
        // 요청 본문에서 꺼낸 제목과 내용으로 노트를 만듭니다.
        Note note = noteService.create(request.title(), request.content());
        // 201 Created와 만든 노트(응답 DTO)를 보냅니다.
        return ResponseEntity.status(HttpStatus.CREATED).body(NoteResponse.from(note));
    }

    // GET /api/notes, GET /api/notes?keyword=장보기: 노트 목록 -> 200
    // required = false: keyword 없이 요청해도 400이 나지 않고 null이 들어옵니다.
    @GetMapping
    public ResponseEntity<List<NoteResponse>> findAll(
            @RequestParam(value = "keyword", required = false) String keyword) {
        List<NoteResponse> responses = noteService.findAll().stream()
                // keyword가 없으면 모두, 있으면 제목에 keyword가 들어간 노트만 남깁니다.
                .filter(note -> keyword == null || note.getTitle().contains(keyword))
                .map(NoteResponse::from)
                .toList();
        return ResponseEntity.ok(responses);   // 200 OK와 목록(JSON 배열)
    }

    // GET /api/notes/{note-id}: 노트 하나 -> 200
    @GetMapping("/{note-id}")
    public ResponseEntity<NoteResponse> find(@PathVariable("note-id") UUID noteId) {
        // 주소의 note-id를 UUID로 받아 노트를 찾고 응답 DTO로 바꿔 200으로 보냅니다.
        return ResponseEntity.ok(NoteResponse.from(noteService.find(noteId)));
    }
}
