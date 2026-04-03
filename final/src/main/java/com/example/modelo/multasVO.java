// @author Alejandra Lozada
// esta clase contiene los atributos de la tabla multas 

package com.example.modelo;

import java.io.Serializable;

public class multasVO implements Serializable {

    private int id_multa;
    private int id_usuario;
    private String fecha;
    private String patente;
    private String calle;
    private int altura;
    private int vel_permitida;
    private int vel_registrada;
    private int valor_multa;
    private String usuario;

    public multasVO() {}

    public multasVO(int id_multa, int id_usuario, String fecha, String patente, String calle, int altura,
            int vel_permitida, int vel_registrada, int valor_multa, String usuario) {
        this.id_multa = id_multa;
        this.id_usuario = id_usuario;
        this.fecha = fecha;
        this.patente = patente;
        this.calle = calle;
        this.altura = altura;
        this.vel_permitida = vel_permitida;
        this.vel_registrada = vel_registrada;
        this.valor_multa = valor_multa;
        this.usuario = usuario;
    }

    public int getId_multa() {
        return id_multa;
    }

    public void setId_multa(int id_multa) {
        this.id_multa = id_multa;
    }

    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public int getAltura() {
        return altura;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }

    public int getVel_permitida() {
        return vel_permitida;
    }

    public void setVel_permitida(int vel_permitida) {
        this.vel_permitida = vel_permitida;
    }

    public int getVel_registrada() {
        return vel_registrada;
    }

    public void setVel_registrada(int vel_registrada) {
        this.vel_registrada = vel_registrada;
    }

    public int getValor_multa() {
        return valor_multa;
    }

    public void setValor_multa(int valor_multa) {
        this.valor_multa = valor_multa;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    @Override
    public String toString() {
        return "multasVO [id_multa=" + id_multa + ", id_usuario=" + id_usuario + ", fecha=" + fecha + ", patente="
                + patente + ", calle=" + calle + ", altura=" + altura + ", vel_permitida=" + vel_permitida
                + ", vel_registrada=" + vel_registrada + ", valor_multa=" + valor_multa + ", usuario=" + usuario + "]";
    }
    
}
