package com.example.first_spring_test;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Spring Boot 애플리케이션 컨텍스트 로딩 테스트
 * 가장 기본적인 통합 테스트
 */
@SpringBootTest
class FirstSpringTestApplicationTests {

	@Autowired
	private ApplicationContext applicationContext;

	/**
	 * 애플리케이션 컨텍스트가 정상적으로 로딩되는지 확인
	 */
	@Test
	void contextLoads() {
		// Given: Spring Boot 애플리케이션이 시작되면

		// When: 애플리케이션 컨텍스트를 주입받으면

		// Then: 컨텍스트가 null이 아니어야 함
		assertThat(applicationContext).isNotNull();

		// 그리고 컨텍스트 ID가 존재해야 함
		assertThat(applicationContext.getId()).isNotNull();

		System.out.println("✅ 애플리케이션 컨텍스트 로딩 성공");
		System.out.println("📋 컨텍스트 ID: " + applicationContext.getId());
	}

	/**
	 * 등록된 Bean의 개수 확인
	 */
	@Test
	void checkBeanCount() {
		// Given: Spring Boot 애플리케이션이 시작되면

		// When: 등록된 Bean들을 조회하면
		String[] beanNames = applicationContext.getBeanDefinitionNames();

		// Then: Bean이 100개 이상 등록되어야 함 (Spring Boot의 자동 구성)
		assertThat(beanNames.length).isGreaterThan(100);

		System.out.println("📊 등록된 Bean 개수: " + beanNames.length);

		// 주요 Bean들이 존재하는지 확인
		assertThat(applicationContext.containsBean("userService")).isTrue();
		assertThat(applicationContext.containsBean("userRepository")).isTrue();
		assertThat(applicationContext.containsBean("userController")).isTrue();

		System.out.println("✅ 핵심 Bean들이 정상 등록됨");
	}
}