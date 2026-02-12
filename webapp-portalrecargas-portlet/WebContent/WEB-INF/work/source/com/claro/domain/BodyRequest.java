package com.claro.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize.Inclusion;

@JsonSerialize(include = Inclusion.NON_NULL)
public class BodyRequest {

  private BodyIdentificadorUsuario bodyIdentificadorUsuario;
  private BodyNotificaciones bodyNotificaciones;
  private BodyListaRecibos bodyListaRecibos;
  private BodyAuditoria bodyAuditoria;
  private ConsultarLineaCuentaRequest consultarLineaCuentaRequest;
  private String msisdn;
  private String idProductoServicio;
  private String tipoCliente;
  private String tipoLinea;
  private String tipoPermiso;
  private String idCategoriaDeCompra;
  private String ClaroPuntosCliente;
  private String idCuenta;
  private String idRecibo;
  private String idProductoDeCompra;
  private String pais;
  private String plan;
  private Double precioMoneda;
  private Double precioPuntos;
  private String idMetodoPago;
  private String numeroLinea;
  private String numLinea;
  private String tipoTransaccion;
  private String categoria;
  private String idDireccion;
  private String idServicioPrincipalFijo;
  private String idAplicacionSolicitante;
  private Double importePago;
  private String codigoMoneda;
  private String numeroOrden;
  private String objeto;
  private String tipoValidacion;
  private String vigenciaProducto;
  private String codigocaptcha;
  private String idContrato;// contractNumber
  private String origen;
  private String correo; // Header:emailUsuarioAnonimo body:emailUsuarioClaro
  private String codCliente; // codCliente
  private String custCode; // custCode
  private String nombre; // nombre usuario
  private String wsIp;
  private String codigoPlanTarifario;
  private String codigoPlanComercial;
  private String desPlanTarifario;
  private String tipoDocumento;
  private String numeroDocumento;
  private String mailCelEnvio;
  private String iporigen;
  private String codigoSecreto;
  private String mail;
  private String email;
  private String contrasena;
  private String flagValidarCuentaBloqueada;
  private String titularidadServicio;
  private String pagina;
  private String cantResultadosPagina;
  private String productoPrincipalXidRecibo;
  private String afiliadoCorporativo;
  private String nombreProducto;
  private String codigoCanal;
  private String tmCode;
  private String tmcode;
  private String prepagoCode;
  private String idCategoria;
  private String codigoCategoria;
  private String emailNotificacion;
  private String productoServicioPagador;
  private String productoServicioBeneficiario;
  private String idTransaccionCompra;
  private String idTransaccion;
  private String flagEstadoMail;
  private String tipoUsuario;
  private String tipoCuenta;
  private String codPerfil;
  private String idLinea;
  private String system;
  private String codTipoLinea;
  private String nombres;
  private String apellidos;
  private String razonSocial;
  private String direccion;
  private String ciudad;
  private String notificacionURLImage;
  private String asuntoCorreoCanje;
  private String textoNotificacionCorreoCanje;
  private String fechaSorteoCanje;
  private String linkCondicionesSorteo;
  private String codigoPortal;
  private String direccionIP;
  private String isPaymentEngine;
  private String accion;
  private String idProducto;
  private String idSesion;
  private String flagFavorito;
  private String tmCodePagador;
  private String prepagoCodePagador;
  private String admin;
  private String canal;
  private String flagPivot;
  // cambio de nombre
  // private String lineaOne;
  private String coIdPub;

  private String csIdPub;

  private String marketActivity;

  private String contractIdPub;

  private String csId;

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

  public String getTmcode() {
    return tmcode;
  }

  public void setTmcode(String tmcode) {
    this.tmcode = tmcode;
  }

  public String getNumLinea() {
    return numLinea;
  }

  public void setNumLinea(String numLinea) {
    this.numLinea = numLinea;
  }

  public String getIdTransaccion() {
    return idTransaccion;
  }

  public void setIdTransaccion(String idTransaccion) {
    this.idTransaccion = idTransaccion;
  }

  public String getCsIdPub() {
    return csIdPub;
  }

  public void setCsIdPub(String csIdPub) {
    this.csIdPub = csIdPub;
  }

  public String getAccion() {
    return accion;
  }

  public String getCoIdPub() {
    return coIdPub;
  }

  public void setCoIdPub(String coIdPub) {
    this.coIdPub = coIdPub;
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

  public String getDireccionIP() {
    return direccionIP;
  }

  public void setDireccionIP(String direccionIP) {
    this.direccionIP = direccionIP;
  }

  public String getCodigoPortal() {
    return codigoPortal;
  }

  public void setCodigoPortal(String codigoPortal) {
    this.codigoPortal = codigoPortal;
  }

  public String getNombres() {
    return nombres;
  }

  public void setNombres(String nombres) {
    this.nombres = nombres;
  }

  public String getApellidos() {
    return apellidos;
  }

  public void setApellidos(String apellidos) {
    this.apellidos = apellidos;
  }

  public String getRazonSocial() {
    return razonSocial;
  }

  public void setRazonSocial(String razonSocial) {
    this.razonSocial = razonSocial;
  }

  public String getDireccion() {
    return direccion;
  }

  public void setDireccion(String direccion) {
    this.direccion = direccion;
  }

  public String getCiudad() {
    return ciudad;
  }

  public void setCiudad(String ciudad) {
    this.ciudad = ciudad;
  }

  public String getCodTipoLinea() {
    return codTipoLinea;
  }

  public void setCodTipoLinea(String codTipoLinea) {
    this.codTipoLinea = codTipoLinea;
  }

  public String getSystem() {
    return system;
  }

  public void setSystem(String system) {
    this.system = system;
  }

  public String getIdLinea() {
    return idLinea;
  }

  public void setIdLinea(String idLinea) {
    this.idLinea = idLinea;
  }

  public String getTipoUsuario() {
    return tipoUsuario;
  }

  public void setTipoUsuario(String tipoUsuario) {
    this.tipoUsuario = tipoUsuario;
  }

  public String getTipoCuenta() {
    return tipoCuenta;
  }

  public void setTipoCuenta(String tipoCuenta) {
    this.tipoCuenta = tipoCuenta;
  }

  public String getCodPerfil() {
    return codPerfil;
  }

  public void setCodPerfil(String codPerfil) {
    this.codPerfil = codPerfil;
  }

  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public String getIdTransaccionCompra() {
    return idTransaccionCompra;
  }

  public void setIdTransaccionCompra(String idTransaccionCompra) {
    this.idTransaccionCompra = idTransaccionCompra;
  }

  public String getFlagEstadoMail() {
    return flagEstadoMail;
  }

  public void setFlagEstadoMail(String flagEstadoMail) {
    this.flagEstadoMail = flagEstadoMail;
  }

  public String getEmailNotificacion() {
    return emailNotificacion;
  }

  public void setEmailNotificacion(String emailNotificacion) {
    this.emailNotificacion = emailNotificacion;
  }

  public String getProductoServicioPagador() {
    return productoServicioPagador;
  }

  public void setProductoServicioPagador(String productoServicioPagador) {
    this.productoServicioPagador = productoServicioPagador;
  }

  public String getProductoServicioBeneficiario() {
    return productoServicioBeneficiario;
  }

  public void setProductoServicioBeneficiario(
      String productoServicioBeneficiario) {
    this.productoServicioBeneficiario = productoServicioBeneficiario;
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

  public BodyRequest() {

  }

  public String getCodigoCanal() {
    return codigoCanal;
  }

  public void setCodigoCanal(String codigoCanal) {
    this.codigoCanal = codigoCanal;
  }

  public String getPrepagoCode() {
    return prepagoCode;
  }

  public void setPrepagoCode(String prepagoCode) {
    this.prepagoCode = prepagoCode;
  }

  public String getCodigoPlanComercial() {
    return codigoPlanComercial;
  }

  public void setCodigoPlanComercial(String codigoPlanComercial) {
    this.codigoPlanComercial = codigoPlanComercial;
  }

  public String getTitularidadServicio() {
    return titularidadServicio;
  }

  public void setTitularidadServicio(String titularidadServicio) {
    this.titularidadServicio = titularidadServicio;
  }

  public String getPagina() {
    return pagina;
  }

  public void setPagina(String pagina) {
    this.pagina = pagina;
  }

  public String getCantResultadosPagina() {
    return cantResultadosPagina;
  }

  public void setCantResultadosPagina(String cantResultadosPagina) {
    this.cantResultadosPagina = cantResultadosPagina;
  }

  public String getProductoPrincipalXidRecibo() {
    return productoPrincipalXidRecibo;
  }

  public void setProductoPrincipalXidRecibo(String productoPrincipalXidRecibo) {
    this.productoPrincipalXidRecibo = productoPrincipalXidRecibo;
  }

  public String getAfiliadoCorporativo() {
    return afiliadoCorporativo;
  }

  public void setAfiliadoCorporativo(String afiliadoCorporativo) {
    this.afiliadoCorporativo = afiliadoCorporativo;
  }

  public String getNombreProducto() {
    return nombreProducto;
  }

  public void setNombreProducto(String nombreProducto) {
    this.nombreProducto = nombreProducto;
  }

  public String getFlagValidarCuentaBloqueada() {
    return flagValidarCuentaBloqueada;
  }

  public void setFlagValidarCuentaBloqueada(String flagValidarCuentaBloqueada) {
    this.flagValidarCuentaBloqueada = flagValidarCuentaBloqueada;
  }

  public String getMail() {
    return mail;
  }

  public void setMail(String mail) {
    this.mail = mail;
  }

  public String getContrasena() {
    return contrasena;
  }

  public void setContrasena(String contrasena) {
    this.contrasena = contrasena;
  }

  @JsonProperty("auditoria")
  public BodyAuditoria getBodyAuditoria() {
    return bodyAuditoria;
  }

  @JsonProperty("auditoria")
  public void setBodyAuditoria(BodyAuditoria bodyAuditoria) {
    this.bodyAuditoria = bodyAuditoria;
  }

  public String getTipoDocumento() {
    return tipoDocumento;
  }

  public void setTipoDocumento(String tipoDocumento) {
    this.tipoDocumento = tipoDocumento;
  }

  public String getNumeroDocumento() {
    return numeroDocumento;
  }

  public void setNumeroDocumento(String numeroDocumento) {
    this.numeroDocumento = numeroDocumento;
  }

  public String getMailCelEnvio() {
    return mailCelEnvio;
  }

  public void setMailCelEnvio(String mailCelEnvio) {
    this.mailCelEnvio = mailCelEnvio;
  }

  public String getIporigen() {
    return iporigen;
  }

  public void setIporigen(String iporigen) {
    this.iporigen = iporigen;
  }

  public String getCodigoSecreto() {
    return codigoSecreto;
  }

  public void setCodigoSecreto(String codigoSecreto) {
    this.codigoSecreto = codigoSecreto;
  }

  public Double getPrecioMoneda() {
    return precioMoneda;
  }

  public void setPrecioMoneda(Double precioMoneda) {
    this.precioMoneda = precioMoneda;
  }

  public Double getPrecioPuntos() {
    return precioPuntos;
  }

  public void setPrecioPuntos(Double precioPuntos) {
    this.precioPuntos = precioPuntos;
  }

  public String getCodigoPlanTarifario() {
    return codigoPlanTarifario;
  }

  public void setCodigoPlanTarifario(String codigoPlanTarifario) {
    this.codigoPlanTarifario = codigoPlanTarifario;
  }

  public String getDesPlanTarifario() {
    return desPlanTarifario;
  }

  public void setDesPlanTarifario(String desPlanTarifario) {
    this.desPlanTarifario = desPlanTarifario;
  }

  public String getWsIp() {
    return wsIp;
  }

  public void setWsIp(String wsIp) {
    this.wsIp = wsIp;
  }

  public String getIdAplicacionSolicitante() {
    return idAplicacionSolicitante;
  }

  public void setIdAplicacionSolicitante(String idAplicacionSolicitante) {
    this.idAplicacionSolicitante = idAplicacionSolicitante;
  }

  public Double getImportePago() {
    return importePago;
  }

  public void setImportePago(Double importePago) {
    this.importePago = importePago;
  }

  public String getCodigocaptcha() {
    return codigocaptcha;
  }

  public void setCodigocaptcha(String codigocaptcha) {
    this.codigocaptcha = codigocaptcha;
  }

  public String getVigenciaProducto() {
    return vigenciaProducto;
  }

  public void setVigenciaProducto(String vigenciaProducto) {
    this.vigenciaProducto = vigenciaProducto;
  }

  public String getTipoValidacion() {
    return tipoValidacion;
  }

  public void setTipoValidacion(String tipoValidacion) {
    this.tipoValidacion = tipoValidacion;
  }

  public String getObjeto() {
    return objeto;
  }

  public void setObjeto(String objeto) {
    this.objeto = objeto;
  }

  public String getNumeroOrden() {
    return numeroOrden;
  }

  public void setNumeroOrden(String numeroOrden) {
    this.numeroOrden = numeroOrden;
  }

  public String getMsisdn() {
    return msisdn;
  }

  public void setMsisdn(String msisdn) {
    this.msisdn = msisdn;
  }

  public String getIdProductoServicio() {
    return idProductoServicio;
  }

  public void setIdProductoServicio(String idProductoServicio) {
    this.idProductoServicio = idProductoServicio;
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

  public String getTipoPermiso() {
    return tipoPermiso;
  }

  public void setTipoPermiso(String tipoPermiso) {
    this.tipoPermiso = tipoPermiso;
  }

  public String getIdCategoriaDeCompra() {
    return idCategoriaDeCompra;
  }

  public void setIdCategoriaDeCompra(String idCategoriaDeCompra) {
    this.idCategoriaDeCompra = idCategoriaDeCompra;
  }

  public String getClaroPuntosCliente() {
    return ClaroPuntosCliente;
  }

  public void setClaroPuntosCliente(String claroPuntosCliente) {
    ClaroPuntosCliente = claroPuntosCliente;
  }

  public String getIdCuenta() {
    return idCuenta;
  }

  public void setIdCuenta(String idCuenta) {
    this.idCuenta = idCuenta;
  }

  public String getIdRecibo() {
    return idRecibo;
  }

  public void setIdRecibo(String idRecibo) {
    this.idRecibo = idRecibo;
  }

  public String getIdProductoDeCompra() {
    return idProductoDeCompra;
  }

  public void setIdProductoDeCompra(String idProductoDeCompra) {
    this.idProductoDeCompra = idProductoDeCompra;
  }

  public String getPais() {
    return pais;
  }

  public void setPais(String pais) {
    this.pais = pais;
  }

  public String getPlan() {
    return plan;
  }

  public void setPlan(String plan) {
    this.plan = plan;
  }

  public String getIdMetodoPago() {
    return idMetodoPago;
  }

  public void setIdMetodoPago(String idMetodoPago) {
    this.idMetodoPago = idMetodoPago;
  }

  public String getNumeroLinea() {
    return numeroLinea;
  }

  public String getTipoTransaccion() {
    return tipoTransaccion;
  }

  public void setTipoTransaccion(String tipoTransaccion) {
    this.tipoTransaccion = tipoTransaccion;
  }

  public String getCategoria() {
    return categoria;
  }

  public void setCategoria(String categoria) {
    this.categoria = categoria;
  }

  public String getIdDireccion() {
    return idDireccion;
  }

  public void setIdDireccion(String idDireccion) {
    this.idDireccion = idDireccion;
  }

  public String getIdServicioPrincipalFijo() {
    return idServicioPrincipalFijo;
  }

  public void setIdServicioPrincipalFijo(String idServicioPrincipalFijo) {
    this.idServicioPrincipalFijo = idServicioPrincipalFijo;
  }

  public String getCodigoMoneda() {
    return codigoMoneda;
  }

  public void setCodigoMoneda(String codigoMoneda) {
    this.codigoMoneda = codigoMoneda;
  }

  public void setNumeroLinea(String numeroLinea) {
    this.numeroLinea = numeroLinea;
  }

  public String getIdContrato() {
    return idContrato;
  }

  public void setIdContrato(String idContrato) {
    this.idContrato = idContrato;
  }

  public String getOrigen() {
    return origen;
  }

  public void setOrigen(String origen) {
    this.origen = origen;
  }

  public String getCorreo() {
    return correo;
  }

  public void setCorreo(String correo) {
    this.correo = correo;
  }

  public String getCodCliente() {
    return codCliente;
  }

  public void setCodCliente(String codCliente) {
    this.codCliente = codCliente;
  }

  public String getCustCode() {
    return custCode;
  }

  public void setCustCode(String custCode) {
    this.custCode = custCode;
  }

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  @JsonProperty("identificadorUsuarioRequest")
  public BodyIdentificadorUsuario getBodyIdentificadorUsuario() {
    return bodyIdentificadorUsuario;
  }

  @JsonProperty("identificadorUsuarioRequest")
  public void setBodyIdentificadorUsuario(
      BodyIdentificadorUsuario bodyIdentificadorUsuario) {
    this.bodyIdentificadorUsuario = bodyIdentificadorUsuario;
  }

  @JsonProperty("listaRecibos")
  public BodyListaRecibos getBodyListaRecibos() {
    return bodyListaRecibos;
  }

  @JsonProperty("listaRecibos")
  public void setBodyListaRecibos(BodyListaRecibos bodyListaRecibos) {
    this.bodyListaRecibos = bodyListaRecibos;
  }

  @JsonProperty("notificacionBeneficiario")
  public BodyNotificaciones getBodyNotificaciones() {
    return bodyNotificaciones;
  }

  @JsonProperty("notificacionBeneficiario")
  public void setBodyNotificaciones(BodyNotificaciones bodyNotificaciones) {
    this.bodyNotificaciones = bodyNotificaciones;
  }

  public String getTmCode() {
    return tmCode;
  }

  public void setTmCode(String tmCode) {
    this.tmCode = tmCode;
  }

  public String getNotificacionURLImage() {
    return notificacionURLImage;
  }

  public void setNotificacionURLImage(String notificacionURLImage) {
    this.notificacionURLImage = notificacionURLImage;
  }

  public String getAsuntoCorreoCanje() {
    return asuntoCorreoCanje;
  }

  public void setAsuntoCorreoCanje(String asuntoCorreoCanje) {
    this.asuntoCorreoCanje = asuntoCorreoCanje;
  }

  public String getFechaSorteoCanje() {
    return fechaSorteoCanje;
  }

  public void setFechaSorteoCanje(String fechaSorteoCanje) {
    this.fechaSorteoCanje = fechaSorteoCanje;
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

  public String getIdSesion() {
    return idSesion;
  }

  public void setIdSesion(String idSesion) {
    this.idSesion = idSesion;
  }

  public String getTmCodePagador() {
    return tmCodePagador;
  }

  public void setTmCodePagador(String tmCodePagador) {
    this.tmCodePagador = tmCodePagador;
  }

  public String getPrepagoCodePagador() {
    return prepagoCodePagador;
  }

  public void setPrepagoCodePagador(String prepagoCodePagador) {
    this.prepagoCodePagador = prepagoCodePagador;
  }

  public String getAdmin() {
    return admin;
  }

  public void setAdmin(String admin) {
    this.admin = admin;
  }

  public String getCanal() {
    return canal;
  }

  public void setCanal(String canal) {
    this.canal = canal;
  }

  public ConsultarLineaCuentaRequest getConsultarLineaCuentaRequest() {
    return consultarLineaCuentaRequest;
  }

  public void setConsultarLineaCuentaRequest(
      ConsultarLineaCuentaRequest consultarLineaCuentaRequest) {
    this.consultarLineaCuentaRequest = consultarLineaCuentaRequest;
  }

  public String getflagPivot() {
    return flagPivot;
  }

  public void setflagPivot(String flagPivot) {
    this.flagPivot = flagPivot;
  }

  public String getMarketActivity() {
    return marketActivity;
  }

  public void setMarketActivity(String marketActivity) {
    this.marketActivity = marketActivity;
  }

}
