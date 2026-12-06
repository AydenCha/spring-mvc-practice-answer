package com.codeit.note.config;

import java.time.Clock;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    // Clock은 JDK 클래스라 @Component를 붙일 수 없으므로 @Bean 메서드로 등록합니다.
    @Bean
    public Clock clock() {
        return Clock.systemUTC();
    }
}
