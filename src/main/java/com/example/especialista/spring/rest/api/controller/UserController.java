package com.example.especialista.spring.rest.api.controller;

import com.example.especialista.spring.rest.assembler.UsuarioAssembler;
import com.example.especialista.spring.rest.domain.model.Usuario;
import com.example.especialista.spring.rest.domain.model.dto.UsuarioModel;
import com.example.especialista.spring.rest.domain.model.input.SenhaInput;
import com.example.especialista.spring.rest.domain.model.input.UsuarioComSenhaInput;
import com.example.especialista.spring.rest.domain.model.input.UsuarioInput;
import com.example.especialista.spring.rest.domain.repository.UsuarioRepository;
import com.example.especialista.spring.rest.domain.service.CadastroUsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UserController {

    @Autowired
    private CadastroUsuarioService cadastroUsuarioService;

    @Autowired
    private UsuarioAssembler usuarioAssembler;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping
    public List<UsuarioModel> listar() {
        List<Usuario> todosUsuarios = usuarioRepository.findAll();
        return usuarioAssembler.toCollectionModel(todosUsuarios);

    }

//    public List<UsuarioModel> listar() {
//        return usuarioRepository.findAll()
//                .stream()
//                .map(usuarioAssembler::toModel)
//                .collect(Collectors.toList());
//    }

    @GetMapping("/{usuarioId}")
    public UsuarioModel buscar(@PathVariable Long usuarioId) {
        Usuario usuario = cadastroUsuarioService.buscarOuFalhar(usuarioId);
        return usuarioAssembler.toModel(usuario);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioModel adicionar(@RequestBody @Valid UsuarioComSenhaInput usuarioInput) {
        Usuario usuario = usuarioAssembler.toDomainObject(usuarioInput);
        usuario = cadastroUsuarioService.salvar(usuario);
        return usuarioAssembler.toModel(usuario);
    }

    @PutMapping("/{usuarioId}")
    public UsuarioModel atualizar(@PathVariable Long usuarioId, @RequestBody @Valid UsuarioInput usuarioInput) {
        Usuario usuarioAtual = cadastroUsuarioService.buscarOuFalhar(usuarioId);
        usuarioAssembler.copyToDomainObject(usuarioInput, usuarioAtual);
        usuarioAtual = cadastroUsuarioService.salvar(usuarioAtual);
        return usuarioAssembler.toModel(usuarioAtual);
    }

    @PutMapping("/{usuarioId}/senha")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void alterarSenha(@PathVariable Long usuarioId, @RequestBody @Valid SenhaInput senhaInput) {
        cadastroUsuarioService.alterarSenha(usuarioId, senhaInput.getSenhaAtual(), senhaInput.getNovaSenha());
    }


}
