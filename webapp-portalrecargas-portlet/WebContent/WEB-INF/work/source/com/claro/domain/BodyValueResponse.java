package com.claro.domain;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize.Inclusion;

@JsonSerialize(include = Inclusion.NON_NULL)
public class BodyValueResponse {

  private Integer idRespuesta;
  private String mensaje;
  private String idTransaccional;
  private String msisdn;
  private String tipoCliente;
  private String tipoLinea;
  private Boolean emailClaro;
  private String PlanRoaming;
  private String codigoPlanComercial;
  private String codigoPlanTarifario;
  private String codigoBloqueo;
  private String csIdPub;
  private String pivot;

  private String codigoTipoLinea;
  private String codigoTipoPlan;

  public String getCodigoTipoLinea() {
    return codigoTipoLinea;
  }

  public void setCodigoTipoLinea(String codigoTipoLinea) {
    this.codigoTipoLinea = codigoTipoLinea;
  }

  public String getCodigoTipoPlan() {
    return codigoTipoPlan;
  }

  public void setCodigoTipoPlan(String codigoTipoPlan) {
    this.codigoTipoPlan = codigoTipoPlan;
  }

  public String getCsIdPub() {
    return csIdPub;
  }

  public void setCsIdPub(String csIdPub) {
    this.csIdPub = csIdPub;
  }

  public String getMsisdn() {
    return msisdn;
  }

  public void setMsisdn(String msisdn) {
    this.msisdn = msisdn;
  }

  public String getTipoCliente() {
    return tipoCliente;
  }

  public void setTipoCliente(String tipoCliente) {
    this.tipoCliente = tipoCliente;
  }

  public String getTipoLinea() {
    return tipoLinea;
  }

  public void setTipoLinea(String tipoLinea) {
    this.tipoLinea = tipoLinea;
  }

  public Boolean getEmailClaro() {
    return emailClaro;
  }

  public void setEmailClaro(Boolean emailClaro) {
    this.emailClaro = emailClaro;
  }

  public String getPlanRoaming() {
    return PlanRoaming;
  }

  public void setPlanRoaming(String planRoaming) {
    PlanRoaming = planRoaming;
  }

  public Integer getIdRespuesta() {
    return idRespuesta;
  }

  public void setIdRespuesta(Integer idRespuesta) {
    this.idRespuesta = idRespuesta;
  }

  public String getMensaje() {
    return mensaje;
  }

  public void setMensaje(String mensaje) {
    this.mensaje = mensaje;
  }

  public String getIdTransaccional() {
    return idTransaccional;
  }

  public void setIdTransaccional(String idTransaccional) {
    this.idTransaccional = idTransaccional;
  }

  public String getCodigoPlanComercial() {
    return codigoPlanComercial;
  }

  public void setCodigoPlanComercial(String codigoPlanComercial) {
    this.codigoPlanComercial = codigoPlanComercial;
  }

  public String getCodigoPlanTarifario() {
    return codigoPlanTarifario;
  }

  public void setCodigoPlanTarifario(String codigoPlanTarifario) {
    this.codigoPlanTarifario = codigoPlanTarifario;
  }

  public String getCodigoBloqueo() {
    return codigoBloqueo;
  }

  public void setCodigoBloqueo(String codigoBloqueo) {
    this.codigoBloqueo = codigoBloqueo;
  }

  public String getPivot() {
    return pivot;
  }

  public void setPivot(String pivot) {
    this.pivot = pivot;
  }

}
