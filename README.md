# Spring MVC 자율실습 모범 답안

SB 17기 "Spring MVC: 비즈니스 로직" 토픽의 자율실습(17:00~19:00) 모범 답안입니다.
Spring Boot 4.1.2, Java 21, Gradle(Groovy)로 확인했습니다.

두 자율실습은 "Spring Beans의 이해와 사용" 자율실습에서 만든 노트 앱에 이어서 진행합니다.
시작 상태는 [spring-beans-practice-answer](https://github.com/AydenCha/spring-beans-practice-answer)의 `day2-di-config` 폴더입니다.

| 폴더 | 자율실습 | 내용 |
|---|---|---|
| `day1-web-basic` | 자율실습(목요일) | `@Controller` + `@ResponseBody`로 노트 수와 목록을 JSON으로 응답(`/api/notes/count`, `/api/notes`), `application-dev.yaml`에 `org.springframework.web: DEBUG` |
| `day2-rest-api` | 자율실습(금요일) | `@Controller` + `@ResponseBody`로 노트 만들기(`@RequestBody`, 201)와 조회(`@PathVariable`, `@RequestParam` 검색), 첨부 파일 업로드(`MultipartFile`, 201)와 내려받기(`Content-Disposition`), `@ControllerAdvice` + `@ResponseBody`로 없는 노트 404 오류 응답 |

각 폴더는 따로 여는 Gradle 프로젝트입니다. IntelliJ에서 폴더를 열고 `NoteApplication`의 `main`을 실행하세요.
기본 프로필이 dev라서 주소 앞에 context-path `/dev`가 붙습니다. 예: `http://localhost:8080/dev/api/notes`

같은 8080 포트를 쓰는 다른 애플리케이션(수업의 `coffee` 프로젝트 등)은 먼저 멈춘 뒤 실행합니다.
