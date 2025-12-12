package br.unipar.climahub.controllers;

import br.unipar.climahub.dto.WeatherResponseDTO;
import br.unipar.climahub.entities.WeatherLog;
import br.unipar.climahub.repositories.WeatherLogRepository;
import br.unipar.climahub.services.WeatherService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/weather")
@RequiredArgsConstructor
public class WeatherController {

    private final WeatherService weatherService;
    private final WeatherLogRepository weatherLogRepository;

    @GetMapping("/current")
    public ResponseEntity<WeatherResponseDTO> current(@RequestParam String city) {
        WeatherResponseDTO dto = weatherService.fetchCurrentWeather(city);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/logs")
    public ResponseEntity<List<WeatherLog>> logs() {
        return ResponseEntity.ok(weatherLogRepository.findAll());
    }
}
