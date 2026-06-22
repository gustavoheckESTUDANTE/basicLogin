package heck.basicLogin.infra.security.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.util.Strings;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Optional;

@Component
public class SecurityFilter extends OncePerRequestFilter {

    private final TokenConfig tokenConfig;

    public SecurityFilter(TokenConfig tokenConfig) {
        this.tokenConfig = tokenConfig;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String authorizedHeader = request.getHeader("Authorization"); // Essas duas linhas verificam se tem ou não algum token
        if (Strings.isNotEmpty(authorizedHeader) && authorizedHeader.startsWith("Bearer ")) {

            //Remove o header bearer e captura o token puro
            String token = authorizedHeader.substring("Bearer ".length());

            //Valida o token e guarda o que foi retornado da validação!
            Optional<JWTUserData> optUser = tokenConfig.validateToken(token);

            if (optUser.isPresent()) {
                JWTUserData userData = optUser.get();
                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(userData, null, null);
                // Esse terceiro campo é onde eu passo as roles do usuario caso eu tenha configurado!
                // Configurar as roles é importantissimo, lembrar de fazer isso em uma aplicacao real!
                // O segundo campo so faz sentido em sessões normais, como a autentificação aqui é feita por JWT, não precisa mais guardar a senha!
                SecurityContextHolder.getContext().setAuthentication(authentication);
                // O SecurityContextHolder é onde fica guardado as informações de autentificação do usuario logado, porém como a api é stateless
                //esses dados so ficam ali nos milisegundos de execução da tarefa como um POST

            }
        }
        // Passa para o proximo filtro independente da situação, ele so manda os dados que eu ja tenho que o usuario me mandou request
        //e o response vazio, já que ele não escreve nada na resposta, esse response é importante para outros filtros, como o de roles!
        filterChain.doFilter(request, response);
    }
}
