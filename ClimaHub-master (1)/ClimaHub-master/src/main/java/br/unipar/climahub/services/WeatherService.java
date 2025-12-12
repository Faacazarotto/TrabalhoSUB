package br.unipar.climahub.services;

import br.unipar.climahub.dto.WeatherResponseDTO;
import br.unipar.climahub.entities.WeatherLog;
import br.unipar.climahub.repositories.WeatherLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.time.LocalDateTime;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class WeatherService {

    @Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.api.url}")
    private String apiUrl;

    private final WeatherLogRepository weatherLogRepository;
    private final RestTemplate restTemplate = new RestTemplate();

    public WeatherResponseDTO fetchCurrentWeather(String city) {
        String url = UriComponentsBuilder.fromHttpUrl(apiUrl)
                .queryParam("key", apiKey)
                .queryParam("q", city)
                .toUriString();

        // A resposta JSON de weatherapi tem um objeto "current", dentro do qual estão temp_c e precip_mm
        Map<String, Object> resp = restTemplate.getForObject(url, Map.class);

        WeatherResponseDTO dto = new WeatherResponseDTO();
        dto.setCity(city);

        if (resp != null && resp.containsKey("current")) {
            Map<String, Object> current = (Map<String, Object>) resp.get("current");
            Object tempObj = current.get("temp_c");
            Object precipObj = current.get("precip_mm");

            Double tempC = tempObj == null ? null : ((Number) tempObj).doubleValue();
            Double precip = precipObj == null ? null : ((Number) precipObj).doubleValue();

            dto.setTempC(tempC);
            dto.setPrecipMm(precip);

            // gravar log
            WeatherLog log = WeatherLog.builder()
                    .cityName(city)
                    .tempC(tempC)
                    .precipMm(precip)
                    .timestamp(LocalDateTime.now())
                    .build();
            weatherLogRepository.save(log);
        }

        return dto;
    }
}
