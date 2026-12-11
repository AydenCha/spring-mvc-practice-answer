package com.codeit.note.controller;

import com.codeit.note.dto.AttachmentResponse;
import com.codeit.note.service.NoteService;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.MediaTypeFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

// 노트에 파일을 붙이고 내려받는 Controller입니다.
// @Controller: 요청을 처리하는 Controller Bean으로 등록합니다.
// @ResponseBody: 업로드 결과(AttachmentResponse)를 JSON 응답 본문으로 씁니다.
// @RequestMapping: 모든 핸들러 메서드 주소 앞에 /api/notes/{note-id}/attachments를 붙입니다. {note-id}는 메서드에서 @PathVariable로 받습니다.
// @RequiredArgsConstructor: final 필드를 받는 생성자를 Lombok이 만들어 생성자 주입이 됩니다.
@Controller
@ResponseBody
@RequestMapping("/api/notes/{note-id}/attachments")
@RequiredArgsConstructor
public class NoteAttachmentController {

    // 첨부 파일을 저장할 폴더: 프로젝트 폴더 아래 .data/attachments/노트id
    private static final Path ATTACHMENT_DIR = Path.of(".data", "attachments");

    // 노트가 있는지 확인할 때 씁니다.
    private final NoteService noteService;

    // POST /api/notes/{note-id}/attachments: multipart/form-data의 file 파트를 저장 -> 201
    @PostMapping
    public ResponseEntity<AttachmentResponse> upload(@PathVariable("note-id") UUID noteId,
                                                     @RequestParam("file") MultipartFile file) throws IOException {
        // 1. 노트가 없으면 NoteNotFoundException(실습 3에서 404로 바꿈)
        noteService.find(noteId);

        // 2. 파일을 고르지 않고 보냈으면 400
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        // 3. .data/attachments/노트id 폴더를 만들고 원래 파일 이름으로 저장합니다.
        Path dir = ATTACHMENT_DIR.resolve(noteId.toString());
        Files.createDirectories(dir);
        String fileName = file.getOriginalFilename();
        file.transferTo(dir.resolve(fileName));

        // 4. 201 Created와 저장한 파일 이름, 크기(바이트)를 보냅니다.
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new AttachmentResponse(fileName, file.getSize()));
    }

    // GET /api/notes/{note-id}/attachments/{file-name}: 파일 내려받기 -> 200, 파일이 없으면 404
    @GetMapping("/{file-name}")
    public ResponseEntity<Resource> download(@PathVariable("note-id") UUID noteId,
                                             @PathVariable("file-name") String fileName) {
        Path filePath = ATTACHMENT_DIR.resolve(noteId.toString()).resolve(fileName);
        if (!Files.exists(filePath)) {
            return ResponseEntity.notFound().build();   // 파일이 없으면 본문 없이 404
        }

        // 확장자로 Content-Type을 정하고, 모르면 바이너리 파일 형식으로 보냅니다.
        MediaType mediaType = MediaTypeFactory.getMediaType(fileName)
                .orElse(MediaType.APPLICATION_OCTET_STREAM);
        // attachment: 브라우저가 화면에 표시하지 않고 파일로 저장합니다. 한글 이름도 UTF-8로 넣습니다.
        ContentDisposition disposition = ContentDisposition.attachment()
                .filename(fileName, StandardCharsets.UTF_8)
                .build();

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, disposition.toString())
                .contentType(mediaType)
                .body(new FileSystemResource(filePath));
    }
}
