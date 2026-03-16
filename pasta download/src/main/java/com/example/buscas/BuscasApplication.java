package com.example.buscas;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class BuscasApplication {

	public static void main(String[] args) {
		SpringApplication.run(BuscasApplication.class, args);
	}

	@Bean
	public CommandLineRunner run() {
		return args -> {
			RestTemplate restTemplate = new RestTemplate();

			String url = "https://jsonplaceholder.typicode.com/posts/1";

			Post post = restTemplate.getForObject(url, Post.class);
			if (post != null) {
				System.out.println("Post: " + post.title());
			}
		};
	}
	

}
