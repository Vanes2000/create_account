package crm;

import crm.service.AccountService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Component;

@Component
@SpringBootApplication
@RequiredArgsConstructor
public class GeneratorRunner implements CommandLineRunner {

	private final AccountService accountService;

	public static void main(String[] args) {
		SpringApplication.run(GeneratorRunner.class, args);
	}

	@Override
	public void run(String... args) {
		accountService.generateVerticalRetail();
	}
}