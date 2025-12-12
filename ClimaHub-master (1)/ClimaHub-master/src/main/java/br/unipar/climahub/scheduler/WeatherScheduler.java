package br.unipar.climahub.scheduler;

import br.unipar.climahub.entities.City;
import br.unipar.climahub.services.WeatherService;
import br.unipar.climahub.repositories.CityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class WeatherScheduler {

    private final CityRepository cityRepository;
    private final WeatherService weatherService;

    // fixedRate - executa a cada 30s (30_000 ms)
    @Scheduled(fixedRate = 30000)
    public void fixedRateJob() {
        List<City> cities = cityRepository.findAll();
        if (cities.isEmpty()) return;
        // consulta a primeira cidade (para ser simples)
        City c = cities.get(0);
        weatherService.fetchCurrentWeather(c.getName());
    }

    // cron - todos os dias às 06:00
    // Spring cron tem 6 campos: segundos minutos horas diaDoMes mes diaDaSemana
    @Scheduled(cron = "0 0 6 * * *")
    public void dailyAtSix() {
        List<City> cities = cityRepository.findAll();
        for (City c : cities) {
            weatherService.fetchCurrentWeather(c.getName());
        }
    }
}
