package com.weg.primaeiraapi.repository;

import com.weg.primaeiraapi.Conexao;
import com.weg.primaeiraapi.model.Usuario;
import org.springframework.stereotype.Repository;

import javax.xml.transform.Result;
import java.sql.*;

import static java.sql.Statement.RETURN_GENERATED_KEYS;

@Repository
public class UsuarioDAO {

    public Usuario saveUser(Usuario usuario) throws SQLException {

        String query = """
                INSERT INTO usuarios
                (nome,email)
                VALUES
                (?,?)
                """;

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(query, Statement.RETURN_GENERATED_KEYS)){
            stmt.setString(1,usuario.getNome());
            stmt.setString(1,usuario.getEmai());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();

            if(rs.next()){
                usuario.setId(rs.getInt(1));
            }
        }
        return usuario;
    }
}
