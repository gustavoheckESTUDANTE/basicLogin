package heck.basicLogin.infra.security.config;

import lombok.Builder;

//Record criado para poder manipular os dados do token descriptografado
@Builder
public record JWTUserData(Long userID, String email) {
}
