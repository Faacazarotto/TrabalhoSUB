package br.unipar.climahub.services;

import br.unipar.climahub.entities.User;
import br.unipar.climahub.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User createUserIfNotExists(String username, String password, String roles) {
        return userRepository.findByUsername(username)
                .orElseGet(() -> {
                    User u = User.builder()
                            .username(username)
                            .password(passwordEncoder.encode(password))
                            .roles(roles)
                            .build();
                    return userRepository.save(u);
                });
    }
}
