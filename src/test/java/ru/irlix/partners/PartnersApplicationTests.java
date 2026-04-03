package ru.irlix.partners;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Getter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.context.WebApplicationContext;
import org.testcontainers.containers.PostgreSQLContainer;

import static org.springframework.boot.test.context.SpringBootTest.WebEnvironment.RANDOM_PORT;
import static org.springframework.test.web.servlet.setup.MockMvcBuilders.webAppContextSetup;

@AutoConfigureMockMvc
@SpringBootTest(webEnvironment = RANDOM_PORT)
@ContextConfiguration(classes = PartnersApplication.class)
public class PartnersApplicationTests {

	public static PostgreSQLContainer<?> postgresqlContainer = new PostgreSQLContainer<>("postgres:16.1-alpine")
			.withDatabaseName("tg")
			.withUsername("postgres")
			.withPassword("postgres");

	@DynamicPropertySource
	static void configureProperties(DynamicPropertyRegistry registry) {
		registry.add("spring.datasource.url", postgresqlContainer::getJdbcUrl);
		registry.add("spring.datasource.username", postgresqlContainer::getUsername);
		registry.add("spring.datasource.password", postgresqlContainer::getPassword);
	}

	static {
		postgresqlContainer.start();
	}

	@Autowired
	protected MockMvc mockMvc;

	@Getter
	@Autowired
	ObjectMapper mapper;

	@Autowired
	WebApplicationContext webApplicationContext;

	@BeforeEach
	public void initMockWvc() {
		mockMvc = webAppContextSetup(webApplicationContext)
				.addFilter(((request, response, chain) -> {
					String charsetUtf8 = "UTF-8";
					request.setCharacterEncoding(charsetUtf8);
					response.setCharacterEncoding(charsetUtf8);
					chain.doFilter(request, response);
				})).build();
	}

}
