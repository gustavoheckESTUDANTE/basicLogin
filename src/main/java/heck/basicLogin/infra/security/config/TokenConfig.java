package heck.basicLogin.infra.security.config;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import heck.basicLogin.domain.entity.User;
import heck.basicLogin.infra.security.SecurityProperties;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Optional;

@Component
public class TokenConfig {

    private final SecurityProperties securityProperties;

    public TokenConfig(SecurityProperties securityProperties) {
        this.securityProperties = securityProperties;
    }

    public String generateToken(User user) {

        //Esse tipo de criptografia é a criptografia simetrica, ela funciona com apenas uma chave
        //o padrão do mercado é usar o tipo de criptografia Assimétrica que vai usar uma chave pública e privada
        //tente lembrar disso e aplicar o tipo assimétrico em um próximo projeto, vai precisar de algumas mudanças mais e interassante.
        Algorithm algorithm = Algorithm.HMAC256(securityProperties.token().secret());

        return JWT.create()
                .withClaim("userId", user.getId()) // Adiciona uma info a mais ao cabeçalho, como ela é personalizada damos o nome dela e o valor
                .withSubject(user.getEmail()) // Adiciona info padrão ao cabeçalho de identificação, no casso passamos aqui o username
                .withExpiresAt(Instant.now().plus(securityProperties.token().expirationInMinutes(), ChronoUnit.MINUTES))
                // Adicionamos a info de tempo de expiração
                .sign(algorithm);
                //Assina o token com uma linha de criptografia gerada com base no meu secret, essa linha é adicionada no token junto a linha
                //com os payload convertida por base64 que qualquer um pode acessar, essa linha a mais é o que protege o token com criptografia!

                // COMO O TOKEN É
                // PARTE 1: (Header): Diz qual é o algoritmo (ex: HMAC256). É apenas Base64.
                // PARTE2 (Payload): Onde estão o seu userId, email e a data de expiração. É apenas Base64.
                // PARTE3 (Signature): Esta é a linha mágica que o .sign(algorithm) cria!
    }

    public Optional<JWTUserData> validateToken(String token) {
        Algorithm algorithm = Algorithm.HMAC256(securityProperties.token().secret());

        try {
            DecodedJWT decode = JWT.require(algorithm)
                    .build().verify(token); // Verifica se o token é valido caso não seja joga uma exceção

            return Optional.of(JWTUserData.builder() //Extrai os dados do token para jogar no ContextHolder mais tarde
                    .userID(decode.getClaim("userId").asLong())
                    .email(decode.getSubject())
                    .build());

        } catch (JWTVerificationException exception) {
            return Optional.empty(); // Joga um optional vazio caso o token seja inválido
        }
    }
}
