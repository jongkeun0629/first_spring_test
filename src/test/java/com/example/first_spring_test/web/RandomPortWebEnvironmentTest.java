package com.example.first_spring_test.web;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * RANDOM_PORT 웹 환경 테스트
 * 실제 웹 서버를 임의 포트로 시작
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
public class RandomPortWebEnvironmentTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    /**
     * 실제 웹 서버가 시작되고 포트가 할당되는지 확인
     */
    @Test
    void realServerStartsWithRandomPort() {
        // Then: 포트가 할당되어야 함
        assertThat(port).isGreaterThan(0);
        assertThat(restTemplate).isNotNull();

        System.out.println("✅ 실제 웹 서버 시작됨");
        System.out.println("🌐 할당된 포트: " + port);
        System.out.println("🔧 웹 환경: RANDOM_PORT");
    }

    /**
     * 실제 HTTP 요청을 통한 API 테스트
     */
    @Test
    void httpRequestToActualServer() {
        // Given: 실제 웹 서버가 시작되면

        // When: HTTP GET 요청을 보내면
        ResponseEntity<String> response = restTemplate.getForEntity(
                "http://localhost:" + port + "/api/users/count", String.class);

        // Then: 정상 응답을 받아야 함
        assertThat(response.getStatusCode().is2xxSuccessful()).isTrue();
        assertThat(response.getBody()).isNotNull();

        System.out.println("✅ HTTP 요청 성공");
        System.out.println("📡 응답 상태: " + response.getStatusCode());
        System.out.println("📄 응답 본문: " + response.getBody());
    }

    /**
     * 여러 엔드포인트 테스트
     */
    @Test
    void multipleEndpointsWork() {
        // 사용자 목록 조회
        ResponseEntity<String> usersResponse = restTemplate.getForEntity(
                "http://localhost:" + port + "/api/users", String.class);
        assertThat(usersResponse.getStatusCode().is2xxSuccessful()).isTrue();

        // 사용자 수 조회
        ResponseEntity<Long> countResponse = restTemplate.getForEntity(
                "http://localhost:" + port + "/api/users/count", Long.class);
        assertThat(countResponse.getStatusCode().is2xxSuccessful()).isTrue();
        assertThat(countResponse.getBody()).isNotNull();

        System.out.println("✅ 다중 엔드포인트 테스트 성공");
        System.out.println("👥 사용자 목록 API: " + usersResponse.getStatusCode());
        System.out.println("📊 사용자 수 API: " + countResponse.getBody());
    }
}
