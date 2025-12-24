package ma.xproce.exam;

import ma.xproce.exam.dao.entities.Conference;
import ma.xproce.exam.dao.repositories.ConferenceRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@SpringBootApplication
public class ExamApplication {

    public static void main(String[] args) {
        SpringApplication.run(ExamApplication.class, args);
    }

    @Bean
    CommandLineRunner seedConferences(ConferenceRepository conferenceRepository) {
        return args -> {

            Conference c1 = new Conference(null, "Spring Boot Intro",
                    "Basics of Spring Boot + REST",
                    LocalDate.of(2026, 1, 10),
                    LocalTime.of(9, 0),
                    LocalTime.of(10, 30));

            Conference c2 = new Conference(null, "Thymeleaf Workshop",
                    "Templates, forms, validation",
                    LocalDate.of(2026, 1, 11),
                    LocalTime.of(14, 0),
                    LocalTime.of(16, 0));

            Conference c3 = new Conference(null, "Microservices Patterns",
                    "Designing resilient microservices",
                    LocalDate.of(2026, 1, 12),
                    LocalTime.of(10, 0),
                    LocalTime.of(12, 0));

            Conference c4 = new Conference(null, "Reactive Spring",
                    "WebFlux and reactive programming",
                    LocalDate.of(2026, 1, 13),
                    LocalTime.of(9, 30),
                    LocalTime.of(11, 30));

            Conference c5 = new Conference(null, "Database Best Practices",
                    "JPA, transactions and performance",
                    LocalDate.of(2026, 1, 14),
                    LocalTime.of(13, 0),
                    LocalTime.of(15, 0));

            Conference c6 = new Conference(null, "Security in Spring",
                    "Spring Security fundamentals and OAuth2",
                    LocalDate.of(2026, 1, 15),
                    LocalTime.of(11, 0),
                    LocalTime.of(12, 30));

            Conference c7 = new Conference(null, "Testing Spring Apps",
                    "Unit, integration and end-to-end testing",
                    LocalDate.of(2026, 1, 16),
                    LocalTime.of(9, 0),
                    LocalTime.of(10, 30));

            Conference c8 = new Conference(null, "DevOps for Java",
                    "CI/CD, containerization and monitoring",
                    LocalDate.of(2026, 1, 17),
                    LocalTime.of(14, 30),
                    LocalTime.of(16, 0));

            Conference c9 = new Conference(null, "Cloud-Native Java",
                    "Deploying Spring Boot on cloud platforms",
                    LocalDate.of(2026, 1, 18),
                    LocalTime.of(10, 0),
                    LocalTime.of(11, 30));

            Conference c10 = new Conference(null, "GraphQL with Spring",
                    "Building GraphQL APIs using Spring",
                    LocalDate.of(2026, 1, 19),
                    LocalTime.of(15, 0),
                    LocalTime.of(16, 30));

            Conference c11 = new Conference(null, "Performance Tuning",
                    "Profiling, tuning JVM and GC",
                    LocalDate.of(2026, 1, 20),
                    LocalTime.of(9, 0),
                    LocalTime.of(10, 30));

            Conference c12 = new Conference(null, "Event-Driven Architectures",
                    "Kafka, messaging and eventual consistency",
                    LocalDate.of(2026, 1, 21),
                    LocalTime.of(11, 0),
                    LocalTime.of(12, 30));

            conferenceRepository.saveAll(List.of(
                    c1, c2, c3, c4, c5, c6, c7, c8, c9, c10, c11, c12
            ));
        };
    }
}
