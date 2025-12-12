package br.unipar.climahub.controllers;

import br.unipar.climahub.entities.City;
import br.unipar.climahub.services.CityService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cities")
@RequiredArgsConstructor
public class CityController {

    private final CityService cityService;

    @PostMapping
    public ResponseEntity<City> create(@RequestBody City city) {
        City saved = cityService.save(city);
        return ResponseEntity.ok(saved);
    }

    @GetMapping
    public ResponseEntity<List<City>> list() {
        return ResponseEntity.ok(cityService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<City> get(@PathVariable Long id) {
        City c = cityService.findById(id);
        if (c == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(c);
    }

    @PutMapping("/{id}")
    public ResponseEntity<City> update(@PathVariable Long id, @RequestBody City city) {
        City existing = cityService.findById(id);
        if (existing == null) return ResponseEntity.notFound().build();
        existing.setName(city.getName());
        existing.setCountry(city.getCountry());
        City updated = cityService.save(existing);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        cityService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
