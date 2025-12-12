package br.unipar.climahub.repositories;

import br.unipar.climahub.entities.WeatherLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WeatherLogRepository extends JpaRepository<WeatherLog, Long> {
}
