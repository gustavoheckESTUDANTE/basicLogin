package heck.basicLogin.service.mapper.user;

import heck.basicLogin.domain.entity.User;
import heck.basicLogin.dto.login.request.RegisterUserRequestDTO;
import heck.basicLogin.dto.login.response.RegisterUserResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class UserRegisterMapper {

    public User toEntity (RegisterUserRequestDTO request) {
        return new User(
          request.name(),
          request.email(),
          request.password()
        );
    }

    public RegisterUserResponseDTO toResponse (User user) {
        return new RegisterUserResponseDTO(
                user.getName(),
                user.getEmail()
        );
    }
}
