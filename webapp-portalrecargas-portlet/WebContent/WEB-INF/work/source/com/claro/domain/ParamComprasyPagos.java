package com.claro.domain;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize.Inclusion;

@JsonSerialize(include = Inclusion.NON_NULL)
public class ParamComprasyPagos {

  private String idProductoDeCompra;
  private String idCategoriaDeCompra;
  private String idMetodoPago;
  private String idCategoria;
  private String codigoCategoria;
  private String claroPuntosCliente;
  private String importePago;
  private String precioPuntos;
  private String precioMoneda;
  private String numeroOrden;
  private String objeto;
  private String tipoValidacion;
  private String vigenciaProducto;
  private String codTipoLinea;
  private String emailBeneficiario;
  private String nombreBeneficiario;
  private String mensaje;
  private String nombreComprador;
  private String flagCopiaComprador;
  private String notificacionURLImage;
  private String asuntoCorreoCanje;
  private String textoNotificacionCorreoCanje;
  private String fechaSorteoCanje;
  private String linkCondicionesSorteo;
  private String emailNotificacion;
  private String isPaymentEngine;
  private String accion;
  private String idProducto;
  private String flagFavorito;
  private String userAgent;
  private String admin;
  private String canalTemporal;
  private String marketActivity;

  private String idContrato;
  private String coIdPub;
  private String csId;
  private String contractIdPub;

  public String getIdContrato() {
    return idContrato;
  }

  public void setIdContrato(String idContrato) {
    this.idContrato = idContrato;
  }

  public String getCoIdPub() {
    return coIdPub;
  }

  public void setCoIdPub(String coIdPub) {
    this.coIdPub = coIdPub;
  }

  public String getCsId() {
    return csId;
  }

  public void setCsId(String csId) {
    this.csId = csId;
  }

  public String getContractIdPub() {
    return contractIdPub;
  }

  public void setContractIdPub(String contractIdPub) {
    this.contractIdPub = contractIdPub;
  }

  public String getAccion() {
    return accion;
  }

  public void setAccion(String accion) {
    this.accion = accion;
  }

  public String getIdProducto() {
    return idProducto;
  }

  public void setIdProducto(String idProducto) {
    this.idProducto = idProducto;
  }

  public String getIsPaymentEngine() {
    return isPaymentEngine;
  }

  public void setIsPaymentEngine(String isPaymentEngine) {
    this.isPaymentEngine = isPaymentEngine;
  }

  public String getEmailNotificacion() {
    return emailNotificacion;
  }

  public void setEmailNotificacion(String emailNotificacion) {
    this.emailNotificacion = emailNotificacion;
  }

  public String getEmailBeneficiario() {
    return emailBeneficiario;
  }

  public void setEmailBeneficiario(String emailBeneficiario) {
    this.emailBeneficiario = emailBeneficiario;
  }

  public String getNombreBeneficiario() {
    return nombreBeneficiario;
  }

  public void setNombreBeneficiario(String nombreBeneficiario) {
    this.nombreBeneficiario = nombreBeneficiario;
  }

  public String getMensaje() {
    return mensaje;
  }

  public void setMensaje(String mensaje) {
    this.mensaje = mensaje;
  }

  public String getNombreComprador() {
    return nombreComprador;
  }

  public void setNombreComprador(String nombreComprador) {
    this.nombreComprador = nombreComprador;
  }

  public String getFlagCopiaComprador() {
    return flagCopiaComprador;
  }

  public void setFlagCopiaComprador(String flagCopiaComprador) {
    this.flagCopiaComprador = flagCopiaComprador;
  }

  public String getCodTipoLinea() {
    return codTipoLinea;
  }

  public void setCodTipoLinea(String codTipoLinea) {
    this.codTipoLinea = codTipoLinea;
  }

  public String getTipoValidacion() {
    return tipoValidacion;
  }

  public void setTipoValidacion(String tipoValidacion) {
    this.tipoValidacion = tipoValidacion;
  }

  public String getVigenciaProducto() {
    return vigenciaProducto;
  }

  public void setVigenciaProducto(String vigenciaProducto) {
    this.vigenciaProducto = vigenciaProducto;
  }

  public String getNumeroOrden() {
    return numeroOrden;
  }

  public void setNumeroOrden(String numeroOrden) {
    this.numeroOrden = numeroOrden;
  }

  public String getObjeto() {
    return objeto;
  }

  public void setObjeto(String objeto) {
    this.objeto = objeto;
  }

  public String getPrecioPuntos() {
    return precioPuntos;
  }

  public void setPrecioPuntos(String precioPuntos) {
    this.precioPuntos = precioPuntos;
  }

  public String getPrecioMoneda() {
    return precioMoneda;
  }

  public void setPrecioMoneda(String precioMoneda) {
    this.precioMoneda = precioMoneda;
  }

  public String getImportePago() {
    return importePago;
  }

  public void setImportePago(String importePago) {
    this.importePago = importePago;
  }

  public String getIdProductoDeCompra() {
    return idProductoDeCompra;
  }

  public void setIdProductoDeCompra(String idProductoDeCompra) {
    this.idProductoDeCompra = idProductoDeCompra;
  }

  public String getIdCategoriaDeCompra() {
    return idCategoriaDeCompra;
  }

  public void setIdCategoriaDeCompra(String idCategoriaDeCompra) {
    this.idCategoriaDeCompra = idCategoriaDeCompra;
  }

  public String getIdMetodoPago() {
    return idMetodoPago;
  }

  public void setIdMetodoPago(String idMetodoPago) {
    this.idMetodoPago = idMetodoPago;
  }

  public String getIdCategoria() {
    return idCategoria;
  }

  public void setIdCategoria(String idCategoria) {
    this.idCategoria = idCategoria;
  }

  public String getCodigoCategoria() {
    return codigoCategoria;
  }

  public void setCodigoCategoria(String codigoCategoria) {
    this.codigoCategoria = codigoCategoria;
  }

  public String getClaroPuntosCliente() {
    return claroPuntosCliente;
  }

  public void setClaroPuntosCliente(String claroPuntosCliente) {
    this.claroPuntosCliente = claroPuntosCliente;
  }

  public String getNotificacionURLImage() {
    return notificacionURLImage;
  }

  public void setNotificacionURLImage(String notificacionURLImage) {
    this.notificacionURLImage = notificacionURLImage;
  }

  public String getFechaSorteoCanje() {
    return fechaSorteoCanje;
  }

  public void setFechaSorteoCanje(String fechaSorteoCanje) {
    this.fechaSorteoCanje = fechaSorteoCanje;
  }

  public String getAsuntoCorreoCanje() {
    return asuntoCorreoCanje;
  }

  public void setAsuntoCorreoCanje(String asuntoCorreoCanje) {
    this.asuntoCorreoCanje = asuntoCorreoCanje;
  }

  public String getTextoNotificacionCorreoCanje() {
    return textoNotificacionCorreoCanje;
  }

  public void setTextoNotificacionCorreoCanje(
      String textoNotificacionCorreoCanje) {
    this.textoNotificacionCorreoCanje = textoNotificacionCorreoCanje;
  }

  public String getLinkCondicionesSorteo() {
    return linkCondicionesSorteo;
  }

  public void setLinkCondicionesSorteo(String linkCondicionesSorteo) {
    this.linkCondicionesSorteo = linkCondicionesSorteo;
  }

  public String getFlagFavorito() {
    return flagFavorito;
  }

  public void setFlagFavorito(String flagFavorito) {
    this.flagFavorito = flagFavorito;
  }

  public String getUserAgent() {
    return userAgent;
  }

  public void setUserAgent(String userAgent) {
    this.userAgent = userAgent;
  }

  public String getAdmin() {
    return admin;
  }

  public void setAdmin(String admin) {
    this.admin = admin;
  }

  public String getCanalTemporal() {
    return canalTemporal;
  }

  public void setCanalTemporal(String canalTemporal) {
    this.canalTemporal = canalTemporal;
  }

  public String getMarketActivity() {
    return marketActivity;
  }

  public void setMarketActivity(String marketActivity) {
    this.marketActivity = marketActivity;
  }

}
