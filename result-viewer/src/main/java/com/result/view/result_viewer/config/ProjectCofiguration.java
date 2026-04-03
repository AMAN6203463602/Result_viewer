package com.result.view.result_viewer.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProjectCofiguration {
    @Bean
    public ModelMapper modelMapper(){
        return new ModelMapper();
    }
}
