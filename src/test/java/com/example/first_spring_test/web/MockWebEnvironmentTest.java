package com.example.first_spring_test.web;

import com.example.first_spring_test.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureWebMvc;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * MOCK 웹 환경 테스트 (기본값)
 * 실제 서버를 시작하지 않고 MockMvc를 사용
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.MOCK)
@AutoConfigureWebMvc
@ActiveProfiles("test")
class MockWebEnvironmentTest {

    @Autowired
    private UserService userService;

    /**
     * MOCK 환경에서는 실제 서버 포트가 할당되지 않음
     */
    @Test
    void mockEnvironmentCharacteristics() {
        // Then: 서비스 Bean은 정상 주입
        assertThat(userService).isNotNull();

        System.out.println("✅ MOCK 환경에서 서비스 계층 테스트 가능");
        System.out.println("🔧 웹 환경: MOCK (실제 서버 시작하지 않음)");
    }

    @Test
    void serviceLayerWorksInMockEnvironment() {
        // Given: MOCK 환경에서

        // When: 서비스 메서드를 호출하면
        long userCount = userService.getUserCount();

        // Then: 정상적으로 동작해야 함
        assertThat(userCount).isGreaterThanOrEqualTo(0);

        System.out.println("✅ MOCK 환경에서 데이터 액세스 정상 동작");
        System.out.println("📊 사용자 수: " + userCount);
    }
}