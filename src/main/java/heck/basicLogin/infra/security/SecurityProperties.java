package heck.basicLogin.infra.security;

import org.springframework.boot.context.properties.ConfigurationProperties;

//Propriedades padrao do token guardadas na app properties
@ConfigurationProperties(prefix = "api.security")
public record SecurityProperties(Token token) {

    public record Token(String secret, Long expirationInMinutes) {}
}
