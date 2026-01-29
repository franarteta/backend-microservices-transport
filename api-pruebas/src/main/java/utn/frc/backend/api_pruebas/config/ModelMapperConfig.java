package utn.frc.backend.api_pruebas.config;


import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import utn.frc.backend.api_pruebas.dto.PruebaDto;
import utn.frc.backend.api_pruebas.mapping.Prueba;

@Configuration
public class ModelMapperConfig {

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();

        modelMapper.typeMap(PruebaDto.class, Prueba.class).addMappings(mapper -> {
            mapper.<Integer>map(src -> src.getEmpleado().getLegajo(), (dest, value) -> dest.getEmpleado().setLegajo(Long.valueOf(value)));
            mapper.<Integer>map(src -> src.getInteresado().getId(), (dest, value) -> dest.getInteresado().setId(Long.valueOf(value)));
            mapper.<Integer>map(src -> src.getVehiculo().getId(), (dest, value) -> dest.getVehiculo().setId(Long.valueOf(value)));
            mapper.<Integer>map(src -> src.getVehiculo().getModelo().getId(), (dest, value) -> dest.getVehiculo().getModelo().setId(Long.valueOf(value)));
            mapper.<Integer>map(src -> src.getVehiculo().getModelo().getMarca().getId(), (dest, value) -> dest.getVehiculo().getModelo().getMarca().setId(Long.valueOf(value)));
        });

        modelMapper.typeMap(Prueba.class, PruebaDto.class).addMappings(mapper -> {
            mapper.<Integer>map(Prueba::getId, PruebaDto::setId);
        });

        return modelMapper;
    }
}
