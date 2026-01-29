package utn.frc.backend.api_pruebas.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import utn.frc.backend.api_pruebas.dto.ConfiguracionDto;
import utn.frc.backend.api_pruebas.dto.ZonaRestringidaDto;

@Service
public class GeolocalizacionService {
    private static final String URL = "https://labsys.frc.utn.edu.ar/apps-disponibilizadas/backend/api/v1/configuracion/";
    @Autowired
    private RestTemplate restTemplate;

    public ConfiguracionDto getConfiguracion() {

        ConfiguracionDto conf = restTemplate.getForObject(URL, ConfiguracionDto.class);
        System.out.println(conf);
        return conf;
    }


    public boolean verificarFueraDeLimites(double latitud, double longitud, ConfiguracionDto config) {

        // Calcular la distancia euclídea
        double distancia = Math.sqrt(
                Math.pow(latitud - config.getCoordenadasAgencia().getLat(), 2) +
                        Math.pow(longitud - config.getCoordenadasAgencia().getLon(), 2)
        );

        // Verificar si la distancia excede el radio permitido
        if (distancia > config.getRadioAdmitidoKm()) {
            return true;
        }

        // Verificar si está dentro de una zona peligrosa
        for (ZonaRestringidaDto zona : config.getZonasRestringidas()) {
            if (latitud >= zona.getNoroeste().getLat() && latitud <= zona.getSureste().getLat() &&
                    longitud >= zona.getNoroeste().getLon() && longitud <= zona.getSureste().getLon()) {
                return true;
            }
        }

        return false;
    }
}
