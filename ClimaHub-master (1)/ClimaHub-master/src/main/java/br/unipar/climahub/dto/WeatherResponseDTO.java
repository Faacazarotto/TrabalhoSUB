package br.unipar.climahub.dto;

import lombok.Data;

@Data
public class WeatherResponseDTO {
    private String city;
    private Double tempC;
    private Double precipMm;
}
