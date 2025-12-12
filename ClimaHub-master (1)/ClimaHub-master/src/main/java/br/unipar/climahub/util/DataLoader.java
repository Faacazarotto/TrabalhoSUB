package br.unipar.climahub.util;

import br.unipar.climahub.entities.City;
import br.unipar.climahub.repositories.CityRepository;
import br.unipar.climahub.services.AuthService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataLoader {

    private final AuthService authService;
    private final CityRepository cityRepository;

    @PostConstruct
    public void init() {
        // Cria usuário admin com senha 123 (vai ser codificada)
        authService.createUserIfNotExists("admin", "123", "ROLE_ADMIN,ROLE_USER");

        // Cria cidade de exemplo
        if (cityRepository.count() == 0) {
            City c = City.builder().name("Curitiba").country("BR").build();
            cityRepository.save(c);
        }
    }
}
