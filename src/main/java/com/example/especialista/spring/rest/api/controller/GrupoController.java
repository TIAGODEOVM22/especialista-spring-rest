package com.example.especialista.spring.rest.api.controller;

import com.example.especialista.spring.rest.assembler.GrupoAssembler;
import com.example.especialista.spring.rest.domain.model.Grupo;
import com.example.especialista.spring.rest.domain.model.dto.GrupoModel;
import com.example.especialista.spring.rest.domain.model.input.GrupoInput;
import com.example.especialista.spring.rest.domain.repository.GrupoRepository;
import com.example.especialista.spring.rest.domain.service.CadastroGrupoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping(value = "/grupos")
public class GrupoController {

    @Autowired
    private CadastroGrupoService cadastroGrupoService;

    @Autowired
    private GrupoAssembler grupoAssembler;

    @Autowired
    private GrupoRepository grupoRepository;

    @GetMapping
    public List<GrupoModel> listar(){
        return grupoAssembler.toCollectionModel(grupoRepository.findAll());
    }

    @GetMapping("/{grupoId}")
    public GrupoModel buscar(@PathVariable Long grupoId){
        Grupo grupo = cadastroGrupoService.buscarOuFalhar(grupoId);

        return grupoAssembler.toModel(grupo);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GrupoModel adicionar(@RequestBody @Valid GrupoInput grupoInput){
            Grupo grupo = grupoAssembler.toDomainObject(grupoInput);
            return grupoAssembler.toModel(cadastroGrupoService.salvar(grupo));
        }

    @PutMapping("/{grupoId}")
    public GrupoModel atualizar(@PathVariable Long grupoId, @RequestBody @Valid GrupoInput grupoInput){
        Grupo grupoAtual = cadastroGrupoService.buscarOuFalhar(grupoId);
        grupoAssembler.copyToDomainObject(grupoInput, grupoAtual);
        return grupoAssembler.toModel(cadastroGrupoService.salvar(grupoAtual));
    }

}




