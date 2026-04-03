// @author Alejandra Lozada
package com.example.controlador;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.example.modelo.usuarioVO;

public class usuarioDAO {
    // Verifica usuario y clave.
    //Retorna el id_usuario si existe o 0 si no existe.
    public int leerUsuario(usuarioVO usuario) {

        int idUsuario = 0;
        conectarBase conexion = new conectarBase();

        String sql =
            "SELECT id_usuario " +
            "FROM usuarios " +
            "WHERE usuario_sistema = ? AND usuario_clave = ?";

        try {
            PreparedStatement ps = conexion.conectar().prepareStatement(sql);
            ps.setString(1, usuario.getUsuario_sistema());
            ps.setString(2, usuario.getUsuario_clave());

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                idUsuario = rs.getInt("id_usuario"); 
            }

            rs.close();
            ps.close();

        } catch (Exception ex) {
            System.out.println("Error login: " + ex.getMessage());
        }

        return idUsuario;
    }
}
