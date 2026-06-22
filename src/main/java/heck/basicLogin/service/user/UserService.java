package heck.basicLogin.service.user;

import heck.basicLogin.domain.entity.User;
import heck.basicLogin.dto.login.request.RegisterUserRequestDTO;
import heck.basicLogin.dto.login.response.RegisterUserResponseDTO;
import heck.basicLogin.infra.repository.UserRepository;
import heck.basicLogin.service.mapper.user.UserRegisterMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    private final UserRegisterMapper userRegisterMapper;

    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, UserRegisterMapper userRegisterMapper, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.userRegisterMapper = userRegisterMapper;
        this.passwordEncoder = passwordEncoder;
    }

    public RegisterUserResponseDTO register (RegisterUserRequestDTO request) {
        User newUser = userRegisterMapper.toEntity(request);
        newUser.setPassword(passwordEncoder.encode(request.password()));

        userRepository.save(newUser);

        return userRegisterMapper.toResponse(newUser);
    }
}
