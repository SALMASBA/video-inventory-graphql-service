package ma.xproce.inventory_service;

import ma.xproce.inventory_service.Repositories.CreatorRepository;
import ma.xproce.inventory_service.Repositories.VideoRepository;
import ma.xproce.inventory_service.entities.Creator;
import ma.xproce.inventory_service.entities.Video;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.util.List;

@SpringBootApplication
public class InventoryServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventoryServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner start(CreatorRepository creatorRepository, VideoRepository videoRepository) {
		return args -> {
			// Créateurs
			List<Creator> creators = List.of(
					Creator.builder().name("Alice").email("alice@mail.com").build(),
					Creator.builder().name("Bob").email("bob@mail.com").build(),
					Creator.builder().name("Charlie").email("charlie@mail.com").build()
			);
			creators.forEach(creatorRepository::save);

			// Vidéos
			List<Video> videos = List.of(
					Video.builder().name("Spring Boot Tutorial")
							.url("https://example.com/spring")
							.description("Introduction à Spring Boot")
							.datePublication(LocalDate.now())
							.creator(creators.get(0))
							.build(),
					Video.builder().name("GraphQL Basics")
							.url("https://example.com/graphql")
							.description("Découverte de GraphQL avec Spring Boot")
							.datePublication(LocalDate.now())
							.creator(creators.get(1))
							.build()
			);
			videos.forEach(videoRepository::save);
		};
	}
}
