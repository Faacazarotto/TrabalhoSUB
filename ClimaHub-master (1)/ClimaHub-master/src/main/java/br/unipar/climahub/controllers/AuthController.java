package br.unipar.climahub.controllers;

import br.unipar.climahub.dto.LoginRequest;
import br.unipar.climahub.dto.LoginResponse;
import br.unipar.climahub.entities.User;
import br.unipar.climahub.repositories.UserRepository;
import br.unipar.climahub.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        UsernamePasswordAuthenticationToken token =
                new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword());

        try {
            authenticationManager.authenticate(token);
        } catch (BadCredentialsException ex) {
            return ResponseEntity.status(401).body("Credenciais inválidas");
        }

        User user = userRepository.findByUsername(req.getUsername()).orElseThrow();
        String jwt = jwtUtil.generateToken(user.getUsername());

        return ResponseEntity.ok(new LoginResponse(jwt));
    }
}
