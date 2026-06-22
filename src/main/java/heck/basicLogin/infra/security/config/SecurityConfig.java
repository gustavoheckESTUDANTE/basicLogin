package heck.basicLogin.infra.security.config;

import jakarta.servlet.DispatcherType;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

//Isso aponta que meu filterChain é essa classe
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final SecurityFilter securityFilter;

    public SecurityConfig(SecurityFilter securityFilter) {
        this.securityFilter = securityFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain (HttpSecurity http) {
        return http
                .csrf(csrf -> csrf.disable())
                //Desativa configuração de segurança importante para aplicações com sessão de formulário (Difere da JWT essa config não é util aqui
                //por isso desativamos ela)
                .cors(cors -> cors.configure(http))
                // O cors precisa ser configurado, nesse projeto não configurei, o que o cors faz nesse modo é impedir que aplicações que não sejam a mesma
                //por (protocolo EX: http e https), (Dominio EX: site.com e outrosite.com) e (Porta EX: 8080 e 3030) de se comunicar, se esses dados se diferem
                //as aplicações não conversam, então quando for conectar front e back é essencial que isso esteja configurado para poder comunicar
                //as duas aplicações que provavelmente vão se diferir.
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                //Diz que a api é statless
                .authorizeHttpRequests(authorize -> authorize
                        .dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()
                        //Diz que paginas de erro não vao pedir autentificação
                        .requestMatchers(HttpMethod.POST, "/auth/login").permitAll()
                        .requestMatchers(HttpMethod.POST, "/auth/register").permitAll()
                        //Diz que essas páginas sempre podem receber post
                        .anyRequest().authenticated())
                        //Diz que todo o resto precisa obrigatoriamente pedir autentificação
                .addFilterBefore(securityFilter, UsernamePasswordAuthenticationFilter.class)
                // Adiciona o filtro de autentificação do token antes do de autentifição de Username E Senha, o motivo é por que esse filtro é um dos
                //primeiros da cadeia, então para posicionar nosso filtro personalizado no inicio da cadeia, colocamos antes do UsernamePasswordAuthenticationFilter
                //A utilidade real desse UsernamePasswordFilter é para páginas de login receber username e senha e fazer o processo de validação, ou seja,
                //o unico motivo de colocarmos o nosso filtro antes desse e para posicionar ele no ínicio mesmo
                //Fazemos isso por que alguns filtros futuros precisam de coisas que o nosso filtro vai fazer, como definir as roles do usuario, e também
                //economizar processamento
                .build();
    }

    // Bean necessário para o Spring encontrar o AuthentificationManager e injetar, o security por padrão ja cria essa classe,
    //porém ele esconde da gente para ninguem mexer nela, como estamos criando um filtro personalizado e precisamos dela,
    //esse metodo busca nas configuracoes padrao do spring AuthenticationConfiguration e retorna ele dentro de um @Bean para o spring
    //poder injetar na nossa classe de filtro personalizada!
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) {
        return authenticationConfiguration.getAuthenticationManager();
    }

    //Não estranhe o fato desta função ser extremamente pequena, só isso de fato já da conta do B.O!
    //Quando o spring buscar o usuario com o DAOAuthentificationProvider ele usa esse metodo para validar a senha!
    @Bean
    public PasswordEncoder passwordEncoder () {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

}
