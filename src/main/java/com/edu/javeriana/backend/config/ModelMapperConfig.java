package com.edu.javeriana.backend.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {

    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }
}
// Mapea objetos de entidad a DTO o viceversa automáticamente, evitando asignaciones manuales de campos.
