package heck.basicLogin.infra.security.config;

import heck.basicLogin.infra.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AuthConfig implements UserDetailsService {

    private final UserRepository userRepository;

    public AuthConfig(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // Esse parametro PRECISA se chamar username, o que acontece: Quando o usuario manda a senha e o username dele, o meu AuthService
    //vai estar a receber essa request, ele transforma essa request num objeto chamado UsernamePasswordAuthenticationToken, para que o spring possa ler,
    //esse objeto vai conter o nome e a senha, em seguida ele passa esse objeto para o AutheticationManager, que vai por sua vez procurar um provider que,
    //consiga ler esse objeto/token que você criou em cima do request, esse AuthentificationProvider por padrao que vai conseguir ler o token especifico
    //por padrao é o DaoAuthentificationProvider e para ele conseguir buscar e validar esses
    //dados ele vai buscar uma classe chamada UserDetailsService, que no caso desse código, é justamente essa clase daqui, e para realizar a busca ele usa
    //a UserDetails, por isso, tem que ser username.
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findUserByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException(username));
    }
}
