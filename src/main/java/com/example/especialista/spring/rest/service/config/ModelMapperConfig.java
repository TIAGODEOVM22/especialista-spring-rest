package com.example.especialista.spring.rest.service.config;

import com.example.especialista.spring.rest.domain.model.Endereco;
import com.example.especialista.spring.rest.domain.model.dto.EnderecoModel;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {

    @Bean
    public ModelMapper modelMapper() {
        var modelMapper = new ModelMapper();

       var enderecoToEnderecoModelTypeMap  = modelMapper.createTypeMap(Endereco.class, EnderecoModel.class);
         enderecoToEnderecoModelTypeMap.<String>addMapping(
                enderecoSrc -> enderecoSrc.getCidade().getEstado().getNome(),
                (enderecoModelDest, value) -> enderecoModelDest.getCidade().setEstado(value));

        return modelMapper;
    }

}
