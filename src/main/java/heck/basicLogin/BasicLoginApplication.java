package heck.basicLogin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

// ESSE PROJETO NÃO POSSUI UMA COISA FUNDAMENTA: CONFIG DO CORS! Quando for aplicar de fato um security
//lembrar de configurar o cors para conectar-se ao frontend!

// ESSE PROJETO USOU CRIPTOGRAFIA SIMETRICA PARA OS TOKENS!

@SpringBootApplication
@ConfigurationPropertiesScan
public class BasicLoginApplication {

	public static void main(String[] args) {
		SpringApplication.run(BasicLoginApplication.class, args);
	}

}
