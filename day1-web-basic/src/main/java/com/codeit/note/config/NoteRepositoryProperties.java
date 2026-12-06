package com.codeit.note.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

// application.yaml의 note.repository 아래 값을 묶어서 받습니다.
// file-directory는 fileDirectory로 자동 변환되어 들어옵니다.
@ConfigurationProperties(prefix = "note.repository")
public record NoteRepositoryProperties(String type, String fileDirectory) {
}
