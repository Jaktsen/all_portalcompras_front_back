package com.claro.domain;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize.Inclusion;

@JsonSerialize(include = Inclusion.NON_NULL)
public class BodyListaRecibos {
  private String idReciboProducto;
  private String fechaEmision;
  private String monto;
  private String numeroRecibo;
  private String tipoReciboDocumentoPago;

  public String getIdReciboProducto() {
    return idReciboProducto;
  }

  public void setIdReciboProducto(String idReciboProducto) {
    this.idReciboProducto = idReciboProducto;
  }

  public String getFechaEmision() {
    return fechaEmision;
  }

  public void setFechaEmision(String fechaEmision) {
    this.fechaEmision = fechaEmision;
  }

  public String getMonto() {
    return monto;
  }

  public void setMonto(String monto) {
    this.monto = monto;
  }

  public String getNumeroRecibo() {
    return numeroRecibo;
  }

  public void setNumeroRecibo(String numeroRecibo) {
    this.numeroRecibo = numeroRecibo;
  }

  public String getTipoReciboDocumentoPago() {
    return tipoReciboDocumentoPago;
  }

  public void setTipoReciboDocumentoPago(String tipoReciboDocumentoPago) {
    this.tipoReciboDocumentoPago = tipoReciboDocumentoPago;
  }

}
