package com.claro.domain;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize.Inclusion;

@JsonSerialize(include = Inclusion.NON_NULL)
public class ConsultarLineaCuentaRequest {
  private String tipoConsulta;
  private String valorConsulta;

  public String getTipoConsulta() {
    return tipoConsulta;
  }

  public void setTipoConsulta(String tipoConsulta) {
    this.tipoConsulta = tipoConsulta;
  }

  public String getValorConsulta() {
    return valorConsulta;
  }

  public void setValorConsulta(String valorConsulta) {
    this.valorConsulta = valorConsulta;
  }
}
