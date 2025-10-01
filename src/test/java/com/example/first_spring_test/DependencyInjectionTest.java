package com.example.first_spring_test;

import com.example.first_spring_test.controller.UserController;
import com.example.first_spring_test.repository.UserRepository;
import com.example.first_spring_test.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * 의존성 주입이 정상적으로 동작하는지 확인하는 테스트
 */
@SpringBootTest
public class DependencyInjectionTest {

    @Autowired
    private UserController userController;

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    /**
     * 모든 계층의 Bean이 정상적으로 주입되는지 확인
     */
    @Test
    void allBeansAreInjected() {
        // Then: 모든 Bean이 null이 아니어야 함
        assertThat(userController).isNotNull();
        assertThat(userService).isNotNull();
        assertThat(userRepository).isNotNull();

        System.out.println("✅ Controller 주입 성공: " + userController.getClass().getSimpleName());
        System.out.println("✅ Service 주입 성공: " + userService.getClass().getSimpleName());
        System.out.println("✅ Repository 주입 성공: " + userRepository.getClass().getSimpleName());     // JpaRepository 상속
    }

    /**
     * 서비스 계층의 의존성 주입 확인
     */
    @Test
    void serviceLayerDependencyInjection() {
        // Given: UserService가 주입되면

        // 유저 생성 로직
        // userService.createUser("testName","testEmail");

        // When: 서비스의 기본 기능을 호출하면
        long initialCount = userService.getUserCount();

        // Then: 정상적으로 동작해야 함
        // 유저 생성 로직 추가 후 유저 생성 시 테스트 결과 영향
        // 현재 유저 생성하지 않아서 0과 일치. 유저 1명 생성(0,1) 유저 2명 생성(0,1,2)
        assertThat(initialCount).isGreaterThanOrEqualTo(0);

        System.out.println("✅ Service 계층 의존성 주입 및 동작 확인");
        System.out.println("📊 초기 사용자 수: " + initialCount);
    }
}