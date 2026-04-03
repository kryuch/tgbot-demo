package ru.irlix.partners;

import org.springframework.core.env.Environment;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.scheduling.annotation.EnableScheduling;
import ru.irlix.partners.util.AppInfo;

@EnableFeignClients
@SpringBootApplication
@EnableScheduling
@EnableJpaAuditing
public class PartnersApplication {

    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(PartnersApplication.class);
        Environment env = app.run(args).getEnvironment();
        AppInfo.logApplicationStartup(env);
    }

}
