package com.claro.domain;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize.Inclusion;

@JsonSerialize(include = Inclusion.NON_NULL)
public class BodyAuditoria {

  private String idTransaccional;
  private String idAplicacionSolicitante;
  private String usuarioLogueado;
  private String fecha;
  private String hora;
  private String ipOrigen;
  private String usuarioDueno;
  private String usuarioVinculado;
  private String nombrePC;

  public String getNombrePC() {
    return nombrePC;
  }

  public void setNombrePC(String nombrePC) {
    this.nombrePC = nombrePC;
  }

  public String getIdTransaccional() {
    return idTransaccional;
  }

  public void setIdTransaccional(String idTransaccional) {
    this.idTransaccional = idTransaccional;
  }

  public String getIdAplicacionSolicitante() {
    return idAplicacionSolicitante;
  }

  public void setIdAplicacionSolicitante(String idAplicacionSolicitante) {
    this.idAplicacionSolicitante = idAplicacionSolicitante;
  }

  public String getUsuarioLogueado() {
    return usuarioLogueado;
  }

  public void setUsuarioLogueado(String usuarioLogueado) {
    this.usuarioLogueado = usuarioLogueado;
  }

  public String getFecha() {
    return fecha;
  }

  public void setFecha(String fecha) {
    this.fecha = fecha;
  }

  public String getHora() {
    return hora;
  }

  public void setHora(String hora) {
    this.hora = hora;
  }

  public String getIpOrigen() {
    return ipOrigen;
  }

  public void setIpOrigen(String ipOrigen) {
    this.ipOrigen = ipOrigen;
  }

  public String getUsuarioDueno() {
    return usuarioDueno;
  }

  public void setUsuarioDueno(String usuarioDueno) {
    this.usuarioDueno = usuarioDueno;
  }

  public String getUsuarioVinculado() {
    return usuarioVinculado;
  }

  public void setUsuarioVinculado(String usuarioVinculado) {
    this.usuarioVinculado = usuarioVinculado;
  }

}
