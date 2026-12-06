package br.com.loja.missusa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class MissUsaApplication {

	public static void main(String[] args) {
		SpringApplication.run(MissUsaApplication.class, args);
	}

	@Bean
	CommandLineRunner criarUsuarioInicial(UserRepository repository, PasswordEncoder encoder) {
		return args -> {
			if (repository.findByUsername("admin").isEmpty()) {
				repository.save(new User(null, "admin", encoder.encode("123456"), "ROLE_ADMIN"));

			}
		};
	}
}
