package com.codeit.note;

import com.codeit.note.repository.NoteRepository;
import com.codeit.note.service.NoteService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
@ConfigurationPropertiesScan // @ConfigurationProperties가 붙은 클래스를 찾아 Bean으로 등록합니다.
public class NoteApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(NoteApplication.class, args);

        NoteRepository repository = context.getBean(NoteRepository.class);
        System.out.println("사용 중인 저장소: " + repository.getClass().getSimpleName());

        NoteService noteService = context.getBean(NoteService.class);
        System.out.println("시작할 때 노트 수: " + noteService.findAll().size());
        noteService.create("자습 노트", "실행할 때마다 하나씩 늘어납니다");
        System.out.println("저장한 뒤 노트 수: " + noteService.findAll().size());
    }
}
