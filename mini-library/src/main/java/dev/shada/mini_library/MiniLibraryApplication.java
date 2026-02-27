package dev.shada.mini_library;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;



@SpringBootApplication
public class MiniLibraryApplication {

	private static final Logger log = (Logger) LoggerFactory.getLogger(MiniLibraryApplication.class);

	public static void main(String[] args) {

		SpringApplication.run(MiniLibraryApplication.class, args);
		log.info("Welcome to the library");
	}

}
