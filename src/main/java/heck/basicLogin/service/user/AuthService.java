package heck.basicLogin.service.user;

import heck.basicLogin.domain.entity.User;
import heck.basicLogin.dto.login.request.LoginRequestDTO;
import heck.basicLogin.dto.login.response.LoginResponseDTO;
import heck.basicLogin.infra.security.config.TokenConfig;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final TokenConfig tokenConfig;

    public AuthService(AuthenticationManager authenticationManager, TokenConfig tokenConfig) {
        this.authenticationManager = authenticationManager;
        this.tokenConfig = tokenConfig;
    }

    public LoginResponseDTO login (LoginRequestDTO request) {

        UsernamePasswordAuthenticationToken userAndPass = new UsernamePasswordAuthenticationToken(request.email(), request.password());
        Authentication authentication = authenticationManager.authenticate(userAndPass);
        // Esse metodo acima joga uma excessao caso a senha não bata, a magia da senha ta aqui, por isso ele não cria o ‘token’ caso a senha seja inválida!
        //Isso acontece por que ele vai chamar o Provider e ele joga uma excessão caso de dados incoerentes.

        User user = (User) authentication.getPrincipal(); // Caso de tudo certo ele pega o usuario encontrado
        String token = tokenConfig.generateToken(user); // e passa o usuario para gerar um token para ele!

        return new LoginResponseDTO(token);
    }
}
