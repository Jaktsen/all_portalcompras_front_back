package com.claro.domain;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;

@JsonSerialize(include = JsonSerialize.Inclusion.NON_NULL)
public class BodyNotificaciones {
  private String emailBeneficiario;
  private String nombreBeneficiario;
  private String mensaje;
  private String nombreComprador;
  private String flagCopiaComprador;

  public String getFlagCopiaComprador() {
    return this.flagCopiaComprador;
  }

  public void setFlagCopiaComprador(String flagCopiaComprador) {
    this.flagCopiaComprador = flagCopiaComprador;
  }

  public String getEmailBeneficiario() {
    return this.emailBeneficiario;
  }

  public void setEmailBeneficiario(String emailBeneficiario) {
    this.emailBeneficiario = emailBeneficiario;
  }

  public String getNombreBeneficiario() {
    return this.nombreBeneficiario;
  }

  public void setNombreBeneficiario(String nombreBeneficiario) {
    this.nombreBeneficiario = nombreBeneficiario;
  }

  public String getMensaje() {
    return this.mensaje;
  }

  public void setMensaje(String mensaje) {
    this.mensaje = mensaje;
  }

  public String getNombreComprador() {
    return this.nombreComprador;
  }

  public void setNombreComprador(String nombreComprador) {
    this.nombreComprador = nombreComprador;
  }
}