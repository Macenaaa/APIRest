package com.weg.primaeiraapi.service;

import com.weg.primaeiraapi.model.Usuario;
import com.weg.primaeiraapi.repository.UsuarioDAO;
import org.springframework.stereotype.Service;

import java.sql.SQLException;

@Service
public class UsuarioService {

    private final UsuarioDAO repository;
    public UsuarioService (UsuarioDAO repository){
        this.repository = repository;


    }

    public Usuario criarUsuario (Usuario usuario ) throws SQLException {
        return repository.saveUser(usuario);
    }


}
