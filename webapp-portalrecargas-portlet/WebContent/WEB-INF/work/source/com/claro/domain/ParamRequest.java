package com.claro.domain;

public class ParamRequest {

  private String msisdn;
  private String codigocaptcha;
  private String fuenteIngreso;
  private boolean autenticado;
  private String isPontisEnabled;

  public String getFuenteIngreso() {
    return fuenteIngreso;
  }

  public void setFuenteIngreso(String fuenteIngreso) {
    this.fuenteIngreso = fuenteIngreso;
  }

  public boolean isAutenticado() {
    return autenticado;
  }

  public void setAutenticado(boolean autenticado) {
    this.autenticado = autenticado;
  }

  public String getMsisdn() {
    return msisdn;
  }

  public void setMsisdn(String msisdn) {
    this.msisdn = msisdn;
  }

  public String getCodigocaptcha() {
    return codigocaptcha;
  }

  public void setCodigocaptcha(String codigocaptcha) {
    this.codigocaptcha = codigocaptcha;
  }

  public String getIsPontisEnabled() {
    return isPontisEnabled;
  }

  public void setIsPontisEnabled(String isPontisEnabled) {
    this.isPontisEnabled = isPontisEnabled;
  }

}
