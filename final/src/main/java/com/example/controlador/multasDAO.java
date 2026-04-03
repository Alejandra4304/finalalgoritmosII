// @author Alejandra Lozada

package com.example.controlador;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

import com.example.modelo.multasVO;

// Clase DAO encargada de acceder a la base de datos para gestionar las multas.
// Contiene métodos CRUD y la lógica para el cálculo del valor de la multa
public class multasDAO {

    public int insertarMulta(multasVO multa) {
        // Inserta una nueva multa en la base de datos.
        // Calcula previamente el valor de la multa según la velocidad permitida y
        // registrada.
        // Devuelve el ID generado automáticamente o 0 si no hay infracción.

        conectarBase conexion = new conectarBase();

        String sql = """
                    INSERT INTO multas
                    (fecha, patente, calle, altura, vel_permitida, vel_registrada, valor_multa, id_usuario)
                    VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                """;

        int valor = calcularMulta(
                multa.getVel_permitida(),
                multa.getVel_registrada());

        if (valor == -1) {
            return 0;
        }

        multa.setValor_multa(valor);

        try (PreparedStatement ps = conexion.conectar().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, multa.getFecha());
            ps.setString(2, multa.getPatente());
            ps.setString(3, multa.getCalle());
            ps.setInt(4, multa.getAltura());
            ps.setInt(5, multa.getVel_permitida());
            ps.setInt(6, multa.getVel_registrada());
            ps.setInt(7, multa.getValor_multa());
            ps.setInt(8, multa.getId_usuario());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                multa.setId_multa(rs.getInt(1));
            }

        } catch (Exception e) {
            System.out.println("Error insertar multa: " + e.getMessage());
        }

        return multa.getId_multa();
    }

    // Elimina una multa de la base de datos a partir de su ID.
    public int borrarMulta(int id) {

        conectarBase conexion = new conectarBase();
        String sql = "DELETE FROM multas WHERE id_multa = ?";

        try (PreparedStatement ps = conexion.conectar().prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Error borrar multa: " + e.getMessage());
        }
        return 0;
    }

    // Actualiza los datos de una multa existente.
    public int actualizarMulta(multasVO multa) {

        conectarBase conexion = new conectarBase();

        String sql = """
                    UPDATE multas
                    SET fecha=?, patente=?, calle=?, altura=?,
                        vel_permitida=?, vel_registrada=?, valor_multa=?, id_usuario=?
                    WHERE id_multa=?
                """;

        try (PreparedStatement ps = conexion.conectar().prepareStatement(sql)) {

            ps.setString(1, multa.getFecha());
            ps.setString(2, multa.getPatente());
            ps.setString(3, multa.getCalle());
            ps.setInt(4, multa.getAltura());
            ps.setInt(5, multa.getVel_permitida());
            ps.setInt(6, multa.getVel_registrada());
            ps.setInt(7, multa.getValor_multa());
            ps.setInt(8, multa.getId_usuario());
            ps.setInt(9, multa.getId_multa());

            return ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Error actualizar multa: " + e.getMessage());
        }
        return 0;
    }

    //Obtiene una lista de multas desde la base de datos.
    //Permite aplicar filtros y realiza un INNER JOIN con usuarios
    //para obtener el nombre y apellido del usuario que cargó la multa.
    public ArrayList<multasVO> leerMultas(String filtros) {

        ArrayList<multasVO> lista = new ArrayList<>();
        conectarBase conexion = new conectarBase();

        String sql = "SELECT m.id_multa, m.id_usuario, m.fecha, m.patente, m.calle, m.altura, " +
                "m.vel_permitida, m.vel_registrada, m.valor_multa, " +
                "u.nombre, u.apellido " +
                "FROM multas m " +
                "INNER JOIN usuarios u ON m.id_usuario = u.id_usuario";

        if (filtros != null && !filtros.isBlank()) { // si hay filtros, los agrega a la consulta
            sql += " WHERE " + filtros; 
        }

        try (PreparedStatement ps = conexion.conectar().prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                multasVO m = new multasVO();

                m.setId_multa(rs.getInt("id_multa"));
                m.setId_usuario(rs.getInt("id_usuario"));
                m.setFecha(rs.getString("fecha"));
                m.setPatente(rs.getString("patente"));
                m.setCalle(rs.getString("calle"));
                m.setAltura(rs.getInt("altura"));
                m.setVel_permitida(rs.getInt("vel_permitida"));
                m.setVel_registrada(rs.getInt("vel_registrada"));
                m.setValor_multa(rs.getInt("valor_multa"));
                m.setUsuario(rs.getString("nombre") + " " + rs.getString("apellido"));

                lista.add(m);
            }

        } catch (Exception e) {
            System.out.println("Error al leer multas: " + e.getMessage());
        }

        return lista;
    }

    //Calcula el valor de la multa basado en la velocidad permitida y registrada.
    //Si la velocidad registrada es menor a la permitida, devuelve -1.
    public int calcularMulta(int permitida, int registrada) {

        int diferencia = registrada - permitida;

        if (diferencia <= 0) {
            return -1;
        }

        double porcentaje = (double) diferencia / permitida;

        if (porcentaje < 0.10) {
            return 50000;
        } else {
            return 50000 + (15000 * diferencia);
        }
    }
}
