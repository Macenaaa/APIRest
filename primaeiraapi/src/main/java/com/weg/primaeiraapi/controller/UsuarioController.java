package com.weg.primaeiraapi.controller;

import com.weg.primaeiraapi.Conexao;
import com.weg.primaeiraapi.model.Usuario;
import com.weg.primaeiraapi.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/usuario")

public class UsuarioController {

    private final UsuarioService service;


    public UsuarioController(UsuarioService service){
        this.service = service;

    }

    @GetMapping
    public List<Usuario> getUsers(){
        List<Usuario> usuario = new ArrayList<>();

        String query = """
                SELECT id,nome,email
                FROM usuarios
                """;

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(query)) {

            ResultSet rs = stmt.executeQuery();

            while(rs.next()){
                int id =  rs.getInt("id");
                String nome = rs.getString("nome");
                String email = rs.getString("email");

                var usuarios = new Usuario(id,nome,email);
                usuario.add(usuarios);
            }

        } catch (SQLException e){
            e.printStackTrace();
        }

        return usuario;

    }

    @PostMapping
    public Usuario cretaeUser(
            @RequestBody Usuario usuario

    ){

        Usuario newUser = new Usuario();
        try{
             newUser = service.criarUsuario(usuario);
        }catch (SQLException e){
            e.printStackTrace();
        }
        return newUser;


    }


}
