package com.example.especialista.spring.rest.assembler;

import com.example.especialista.spring.rest.domain.model.FormaPagamento;
import com.example.especialista.spring.rest.domain.model.dto.FormaPagamentoModel;
import com.example.especialista.spring.rest.domain.model.input.FormaPagamentoInput;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class FormaPagamentoAssembler {

    @Autowired
    private ModelMapper modelMapper;

    /*TRANSFORMA PARA DTO*/
    public FormaPagamentoModel toModel(FormaPagamento formaPagamento) {
        return modelMapper.map(formaPagamento, FormaPagamentoModel.class);
    }

    /*TRANSFORMA PARA DOMAIN*/
    public FormaPagamento toEntity(FormaPagamentoModel formaPagamentoModel) {
        return modelMapper.map(formaPagamentoModel, FormaPagamento.class);
    }

    /*TRANSFORMA LISTA DE DOMAIN PARA DTO*/
    public List<FormaPagamentoModel> toCollectionModel(Collection<FormaPagamento> formasPagamento) {
        return formasPagamento.stream()
                .map(formaPagamento -> toModel(formaPagamento))
                .collect(Collectors.toList());
    }

    /*TRANSFORMA DE FORMA INTELIGENTE DE DTOinput PARA DOMAIN*/
    public void copyToDomainObject(FormaPagamentoInput formaPagamentoInput, FormaPagamento formaPagamento) {
        modelMapper.map(formaPagamentoInput, formaPagamento);
    }

    public FormaPagamento toDomainObject(FormaPagamentoInput formaPagamentoInput) {
        return modelMapper.map(formaPagamentoInput, FormaPagamento.class);
    }

}
