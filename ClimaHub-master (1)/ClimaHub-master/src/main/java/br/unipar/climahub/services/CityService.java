package br.unipar.climahub.services;

import br.unipar.climahub.entities.City;
import br.unipar.climahub.repositories.CityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CityService {

    private final CityRepository cityRepository;

    public City save(City city) {
        return cityRepository.save(city);
    }

    public List<City> findAll() {
        return cityRepository.findAll();
    }

    public void delete(Long id) {
        cityRepository.deleteById(id);
    }

    public City findById(Long id) {
        return cityRepository.findById(id).orElse(null);
    }
}
