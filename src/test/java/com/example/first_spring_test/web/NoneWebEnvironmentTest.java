package com.example.first_spring_test.web;

import com.example.first_spring_test.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * NONE 웹 환경 테스트
 * 웹 환경 없이 서비스 계층만 테스트
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
@ActiveProfiles("test")
class NoneWebEnvironmentTest {

    @Autowired
    private UserService userService;

    /**
     * 웹 계층 없이 서비스 계층만 로딩되는지 확인
     */
    @Test
    void serviceLayerOnlyWithoutWeb() {
        // Then: 서비스는 정상 주입
        assertThat(userService).isNotNull();

        System.out.println("✅ 웹 환경 없이 서비스 계층 테스트");
        System.out.println("🔧 웹 환경: NONE (웹 서버 시작하지 않음)");
    }

    /**
     * 비즈니스 로직 테스트에 집중
     */
    @Test
    void focusOnBusinessLogic() {
        // Given: 웹 환경 없이

        // When: 비즈니스 로직을 실행하면
        long initialCount = userService.getUserCount();

        // Then: 정상 동작해야 함
        assertThat(initialCount).isGreaterThanOrEqualTo(0);

        System.out.println("✅ 비즈니스 로직 테스트 집중 가능");
        System.out.println("📊 초기 데이터 확인: " + initialCount);

        // 더 빠른 테스트 실행 (웹 서버 시작 시간 없음)
        long startTime = System.currentTimeMillis();
        for (int i = 0; i < 10; i++) {
            userService.getUserCount();
        }
        long endTime = System.currentTimeMillis();

        System.out.println("⏱️ 10회 호출 시간: " + (endTime - startTime) + "ms");
    }
}