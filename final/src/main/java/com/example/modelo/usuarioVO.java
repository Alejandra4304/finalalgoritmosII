// @author Alejandra Lozada
// esta clase contiene los atributos de la tabla usuarios

package com.example.modelo;

import java.io.Serializable;

public class usuarioVO implements Serializable {

    private int idUsuario;
    private String usuario_sistema;
    private String usuario_clave;
    private String nombre;
    private String apellido;

    public usuarioVO() {
    }
    
    public usuarioVO(int idUsuario, String usuario_sistema, String usuario_clave, String nombre, String apellido) {
        this.idUsuario = idUsuario;
        this.usuario_sistema = usuario_sistema;
        this.usuario_clave = usuario_clave;
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getUsuario_sistema() {
        return usuario_sistema;
    }

    public void setUsuario_sistema(String usuario_sistema) {
        this.usuario_sistema = usuario_sistema;
    }

    public String getUsuario_clave() {
        return usuario_clave;
    }

    public void setUsuario_clave(String usuario_clave) {
        this.usuario_clave = usuario_clave;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    @Override
    public String toString() {
        return "usuarioVO [idUsuario=" + idUsuario + ", usuario_sistema=" + usuario_sistema + ", usuario_clave="
                + usuario_clave + ", nombre=" + nombre + ", apellido=" + apellido + "]";
    }    
}
