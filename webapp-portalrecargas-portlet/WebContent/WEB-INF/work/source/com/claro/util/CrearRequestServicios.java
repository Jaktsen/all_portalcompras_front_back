package com.claro.util;

import java.io.Serializable;
import java.net.InetAddress;
import java.net.UnknownHostException;

import javax.naming.NamingException;

import org.apache.log4j.Logger;
import com.bowstreet.util.IXml;
import com.bowstreet.webapp.WebAppAccess;
import com.claro.domain.BodyAuditoria;
import com.claro.domain.BodyIdentificadorUsuario;
import com.claro.domain.BodyNotificaciones;
import com.claro.domain.BodyRequest;
import com.claro.domain.ParamComprasyPagos;
import com.claro.domain.ParamValidaciones;
import com.claro.domain.ParamValidarUsuario;
import com.claro.domain.ProductoParam;
import com.fasterxml.jackson.databind.ObjectMapper;

public class CrearRequestServicios implements Serializable {
  private Utils utils = new Utils();

  private static final long serialVersionUID = 1L;
  private static final ObjectMapper mapper = new ObjectMapper();
  private static final Logger log = Logger
      .getLogger(CrearRequestServicios.class);

  public BodyIdentificadorUsuario requestIdentificadorUsuario(
      WebAppAccess webAppAccess) {
    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);
    BodyIdentificadorUsuario bodyUsuario = new BodyIdentificadorUsuario();
    String email = datosSession.findElement(Constantes.SES_EMAIL_CLARO)
        .getText();
    String tipoDocumento = datosSession.findElement(Constantes.SES_TIPO_DOC)
        .getText();
    String numeroDocumento = datosSession.findElement(
        Constantes.SES_NUM_DOCUMENTO).getText();
    bodyUsuario.setEmail(email);
    bodyUsuario.setNumeroDocumento(numeroDocumento);
    bodyUsuario.setTipoDocumento(tipoDocumento);

    return bodyUsuario;
  }

  public BodyNotificaciones requestNotificaciones(
      ParamComprasyPagos paramComprasyPagos) {
    BodyNotificaciones bodyNotificaciones = new BodyNotificaciones();

    String mensaje = paramComprasyPagos.getMensaje() != null ? paramComprasyPagos
        .getMensaje() : "";
    String nombreComprador = paramComprasyPagos.getNombreComprador() != null ? paramComprasyPagos
        .getNombreComprador() : "";
    String flagCopiaComprador = paramComprasyPagos.getFlagCopiaComprador() != null ? paramComprasyPagos
        .getFlagCopiaComprador() : "";
    String emailBeneficiario = paramComprasyPagos.getEmailBeneficiario() != null ? paramComprasyPagos
        .getEmailBeneficiario() : "";
    String nombreBeneficiario = paramComprasyPagos.getNombreBeneficiario() != null ? paramComprasyPagos
        .getNombreBeneficiario() : "";

    bodyNotificaciones.setMensaje(mensaje);
    bodyNotificaciones.setNombreComprador(nombreComprador);
    bodyNotificaciones.setFlagCopiaComprador(flagCopiaComprador);
    bodyNotificaciones.setEmailBeneficiario(emailBeneficiario);
    bodyNotificaciones.setNombreBeneficiario(nombreBeneficiario);

    return bodyNotificaciones;
  }

  public BodyRequest bodyRequestCategoria(WebAppAccess webAppAccess) {
    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);
    BodyRequest bodyRequest = new BodyRequest();
    String tipoLinea = datosSession.findElement(Constantes.SES_TIPO_LINEA)
        .getText();
    String tmcode = datosSession.findElement(Constantes.SES_COD_PLAN_TARIFARIO)
        .getText();
    String prepagoCode = datosSession.findElement(
        Constantes.SES_COD_PLAN_COMERCIAL).getText();
    bodyRequest.setTipoLinea(tipoLinea);
    bodyRequest.setTmCode(tmcode);
    bodyRequest.setPrepagoCode(prepagoCode);
    bodyRequest.setCodigoCanal(Constantes.VALOR_ID_APLICACION_SOLICITANTE);

    utils.setBodyRequestSessionId(datosSession, bodyRequest);

    return bodyRequest;
  }

  public BodyRequest bodyRequestCategoriasXproducto(WebAppAccess webAppAccess,
      String requestJson) {
    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);
    log.info("Categoriaxprod requestJson bodyRequestCategoriasXproducto :");
    BodyRequest bodyRequest = new BodyRequest();
    String idProducto = "";
    if (datosSession.findElement(Constantes.SES_CANAL).getText() == "3") {
      idProducto = datosSession.findElement(Constantes.SES_ID_PRODUCTO)
          .getText();
      log.info("Categoriaxprod requestJson bodyRequestCategoriasXproducto :"
          + idProducto);

    } else {
      try {
        ProductoParam param = mapper
            .readValue(requestJson, ProductoParam.class);
        idProducto = param.getIdProducto();
      } catch (Exception e) {
        log.info("error mapeo par�metros :" + e);

      }

      // JSONObject jsonObj = new JSONObject(jsonString.toString());

    }

    // String idSesion =
    // datosSession.findElement(Constantes.SES_ID_SESION).getText();
    bodyRequest.setIdProducto(idProducto);
    log.info("Categoriaxprod requestJson :" + idProducto);
    // bodyRequest.setIdSesion(idSesion);
    // log.info("Categoriaxprod requestJson :" + idSesion);
    utils.setBodyRequestSessionId(datosSession, bodyRequest);

    return bodyRequest;
  }

  public BodyRequest bodyRequestProductos(WebAppAccess webAppAccess,
      ParamComprasyPagos paramComprasyPagos) {
    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);
    BodyRequest bodyRequest = new BodyRequest();
    String idCategoria = paramComprasyPagos.getIdCategoria();
    String codigoCategoria = paramComprasyPagos.getCodigoCategoria();
    String tmcode = datosSession.findElement(Constantes.SES_COD_PLAN_TARIFARIO)
        .getText();
    String prepagoCode = datosSession.findElement(
        Constantes.SES_COD_PLAN_COMERCIAL).getText();
    String idContrato = datosSession
        .findElement(Constantes.SES_CONTRACT_NUMBER).getText();

    String numLinea = datosSession.findElement(Constantes.SES_NUM_LINEA)
        .getText();

    bodyRequest.setPrepagoCode(prepagoCode);
    bodyRequest.setTmCode(tmcode);
    bodyRequest.setIdCategoria(idCategoria);
    bodyRequest.setCodigoCategoria(codigoCategoria);
    bodyRequest.setIdContrato(idContrato);
    bodyRequest.setNumeroLinea(numLinea != Constantes.VALOR_VACIO ? numLinea
        : Constantes.VALOR_VACIO);

    utils.setBodyRequestSessionId(datosSession, bodyRequest);

    return bodyRequest;
  }

  public BodyRequest bodyRequestMetodosPago(WebAppAccess webAppAccess,
      ParamComprasyPagos paramComprasyPagos) {
    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);
    String idProductoDeCompra = paramComprasyPagos.getIdProductoDeCompra() != null ? paramComprasyPagos
        .getIdProductoDeCompra() : "";
    String tipoDocumento = datosSession.findElement(Constantes.SES_TIPO_DOC)
        .getText();
    String tipoLinea = datosSession.findElement(Constantes.SES_TIPO_LINEA)
        .getText();
    String idProductoServicio = datosSession.findElement(
        Constantes.SES_ID_PRODUCTO_SERVICIO).getText();
    String numeroDocumento = datosSession.findElement(
        Constantes.SES_NUM_DOCUMENTO).getText();
    String codTipoLinea = paramComprasyPagos.getCodTipoLinea() != null ? paramComprasyPagos
        .getCodTipoLinea() : "";
    String flagAdmin = paramComprasyPagos.getAdmin() != null ? paramComprasyPagos
        .getAdmin() : "0";
    BodyRequest bodyRequest = new BodyRequest();
    bodyRequest.setIdProductoDeCompra(idProductoDeCompra);
    bodyRequest.setTipoDocumento(tipoDocumento);
    bodyRequest.setTipoLinea(tipoLinea);
    bodyRequest.setIdProductoServicio(idProductoServicio);
    bodyRequest.setNumeroDocumento(numeroDocumento);
    bodyRequest.setCodTipoLinea(codTipoLinea);
    bodyRequest.setAdmin(flagAdmin);
    bodyRequest.setCanal(datosSession.findElement(Constantes.SES_CANAL)
        .getText());

    String idContrato = paramComprasyPagos.getIdContrato() != null ? paramComprasyPagos
        .getIdContrato() : "";
    String coIdPub = paramComprasyPagos.getCoIdPub() != null ? paramComprasyPagos
        .getCoIdPub() : "";
    String csId = paramComprasyPagos.getCsId() != null ? paramComprasyPagos
        .getCsId() : "";
    String contractIdPub = paramComprasyPagos.getContractIdPub() != null ? paramComprasyPagos
        .getContractIdPub() : "";

    bodyRequest.setIdContrato(idContrato);
    bodyRequest.setCoIdPub(coIdPub);
    bodyRequest.setCsId(csId);
    bodyRequest.setContractIdPub(contractIdPub);

    utils.setBodyRequestSessionId(datosSession, bodyRequest);
    return bodyRequest;
  }

  public BodyRequest bodyRequestBase(WebAppAccess webAppAccess) {
    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);
    BodyRequest bodyRequest = new BodyRequest();
    bodyRequest.setIdCuenta(datosSession.findElement(Constantes.SES_ID_CUENTA)
        .getText());
    bodyRequest.setIdRecibo(datosSession.findElement(Constantes.SES_ID_RECIBO)
        .getText());
    bodyRequest.setIdProductoServicio(datosSession.findElement(
        Constantes.SES_ID_PRODUCTO_SERVICIO).getText());
    bodyRequest.setTipoCliente(datosSession.findElement(
        Constantes.SES_TIPO_CLIENTE).getText());
    bodyRequest.setTipoLinea(datosSession
        .findElement(Constantes.SES_TIPO_LINEA).getText());
    bodyRequest.setTipoPermiso(datosSession.findElement(
        Constantes.SES_TIPO_PERMISO).getText());

    utils.setBodyRequestSessionId(datosSession, bodyRequest);

    return bodyRequest;
  }

  public BodyRequest bodyRequestBaseAlterno(WebAppAccess webAppAccess) {
    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);
    BodyRequest bodyRequest = new BodyRequest();
    bodyRequest.setIdCuenta(datosSession.findElement(Constantes.SES_ID_CUENTA)
        .getText());
    bodyRequest.setIdRecibo(datosSession.findElement(Constantes.SES_ID_RECIBO)
        .getText());
    bodyRequest.setIdProductoServicio(datosSession.findElement(
        Constantes.SES_ID_PRODUCTO_SERVICIO).getText());
    bodyRequest.setTipoCliente(datosSession.findElement(
        Constantes.SES_TIPO_CLIENTE).getText());
    bodyRequest.setTipoPermiso(datosSession.findElement(
        Constantes.SES_TIPO_PERMISO).getText());
    return bodyRequest;
  }

  public BodyRequest bodyRequestRoaming(WebAppAccess webAppAccess) {
    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);

    CrearRequestServicios crearRequestServicios = new CrearRequestServicios();
    BodyRequest bodyRequest = crearRequestServicios
        .bodyRequestBase(webAppAccess);
    bodyRequest.setIdLinea("2");
    bodyRequest.setTipoUsuario(Constantes.VALOR_TIPO_PERMISO);
    bodyRequest.setTipoCuenta("P");
    bodyRequest.setCodPerfil("P");
    bodyRequest.setSystem("");
    bodyRequest.setWsIp(Constantes.VALOR_WSIP_PAGAR);
    bodyRequest
        .setIdAplicacionSolicitante(Constantes.VALOR_ID_APLICACION_SOLICITANTE);

    log.info("flagPivot Valores de Session: "
        + utils.getSafelySessionVariableItem(datosSession,
            Constantes.QUERY_PIVOT_LINETYPE));
    bodyRequest.setflagPivot(utils.getSafelySessionVariableItem(datosSession,
        Constantes.QUERY_PIVOT_LINETYPE));
    log.info("flagPivot - BodyRequest:" + bodyRequest.getflagPivot());

    return bodyRequest;
  }

  public BodyRequest bodyPagarProducto(WebAppAccess webAppAccess,
      BodyRequest bodyRequest, ParamComprasyPagos paramComprasyPagos) {
    try {
      IXml datosSession = webAppAccess.getVariables().getXml(
          Constantes.VAR_DATOS_SESION);
      String tipoLineaSes = datosSession.findElement(Constantes.SES_TIPO_LINEA)
          .getText();
      String tipoLinea = Utilitarios.getValueOrEmptyString(paramComprasyPagos
          .getCodTipoLinea());
      String claroPuntosCliente = Utilitarios
          .getValueOrEmptyString(paramComprasyPagos.getClaroPuntosCliente());
      String idProductoDeCompra = Utilitarios
          .getValueOrEmptyString(paramComprasyPagos.getIdProductoDeCompra());

      String idCategoriaDeCompra = Utilitarios
          .getValueOrEmptyString(paramComprasyPagos.getIdCategoriaDeCompra());
      String idMetodoPago = Utilitarios
          .getValueOrEmptyString(paramComprasyPagos.getIdMetodoPago());

      String urlNotificacionImage = Utilitarios
          .getValueOrEmptyString(paramComprasyPagos.getNotificacionURLImage());
      String fechaSorteoCanje = Utilitarios
          .getValueOrEmptyString(paramComprasyPagos.getFechaSorteoCanje());
      String asuntoCorreoCanje = Utilitarios
          .getValueOrEmptyString(paramComprasyPagos.getAsuntoCorreoCanje());
      String textoNotificacionCorreoCanje = Utilitarios
          .getValueOrEmptyString(paramComprasyPagos
              .getTextoNotificacionCorreoCanje());
      String linkCondicionesSorteo = Utilitarios
          .getValueOrEmptyString(paramComprasyPagos.getLinkCondicionesSorteo());
      String flagFavorito = Utilitarios
          .getValueOrEmptyString(paramComprasyPagos.getFlagFavorito());

      bodyRequest.setTipoLinea(tipoLinea);
      bodyRequest.setIdCategoriaDeCompra(idCategoriaDeCompra);
      bodyRequest.setClaroPuntosCliente(claroPuntosCliente);
      bodyRequest.setIdProductoDeCompra(idProductoDeCompra);
      bodyRequest.setIdMetodoPago(idMetodoPago);
      bodyRequest.setOrigen(datosSession.findElement(Constantes.SES_ORIGEN)
          .getText());
      bodyRequest.setCodCliente(datosSession.findElement(
          Constantes.SES_COD_CLIENTE).getText());
      bodyRequest
          .setIdAplicacionSolicitante(Constantes.VALOR_ID_APLICACION_SOLICITANTE);
      bodyRequest.setIdContrato(datosSession.findElement(
          Constantes.SES_CONTRACT_NUMBER).getText());
      if (Integer.parseInt(tipoLineaSes) == 1) {
        bodyRequest.setCustCode(Constantes.VALOR_TIPO_LINEA_PREPAGO);
      } else {
        bodyRequest.setCustCode(datosSession.findElement(
            Constantes.SES_CUST_CODE).getText());
      }
      bodyRequest.setEmailNotificacion(datosSession.findElement(
          Constantes.SES_EMAIL_NOTIFICACION).getText());
      bodyRequest.setTmCode(datosSession.findElement(
          Constantes.SES_COD_PLAN_TARIFARIO).getText());
      bodyRequest.setPrepagoCode(datosSession.findElement(
          Constantes.SES_COD_PLAN_COMERCIAL).getText());
      bodyRequest.setCodigoCanal(Constantes.VALOR_ID_APLICACION_SOLICITANTE);
      bodyRequest.setProductoServicioBeneficiario(datosSession.findElement(
          Constantes.SES_ID_PRODUCTO_SERVICIO).getText());
      setLineaOriginal(bodyRequest, datosSession,
          bodyRequest.getProductoServicioBeneficiario());
      bodyRequest.setNotificacionURLImage(urlNotificacionImage);
      bodyRequest.setFechaSorteoCanje(fechaSorteoCanje);
      bodyRequest.setAsuntoCorreoCanje(asuntoCorreoCanje);
      bodyRequest.setTextoNotificacionCorreoCanje(textoNotificacionCorreoCanje);
      bodyRequest.setLinkCondicionesSorteo(linkCondicionesSorteo);
      bodyRequest.setFlagFavorito(flagFavorito);

      log.info("flagPivot Valores de Session: "
          + utils.getSafelySessionVariableItem(datosSession,
              Constantes.QUERY_PIVOT_LINETYPE));
      bodyRequest.setflagPivot(utils.getSafelySessionVariableItem(datosSession,
          Constantes.QUERY_PIVOT_LINETYPE));
      log.info("flagPivot - BodyRequest:" + bodyRequest.getflagPivot());

      bodyRequest.setCsIdPub(utils.getSafelySessionVariableItem(datosSession,
          Constantes.SES_CSIDPUB));
      log.info("CsIdPub - BodyRequest:" + bodyRequest.getCsIdPub());

      utils.setBodyRequestSessionId(datosSession, bodyRequest);

      bodyRequest.setMarketActivity(paramComprasyPagos.getMarketActivity());

    } catch (Exception e) {
      log.info("error controlado al preparar request bodyPagarProducto" + e);
    }

    return bodyRequest;
  }

  public BodyRequest bodyRegistrarPago(WebAppAccess webAppAccess,
      BodyRequest bodyRequest, ParamComprasyPagos paramComprasyPagos) {

    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);
    String idProductoDeCompra = paramComprasyPagos.getIdProductoDeCompra() != null ? paramComprasyPagos
        .getIdProductoDeCompra() : "";
    String idCategoriaDeCompra = paramComprasyPagos.getIdCategoriaDeCompra() != null ? paramComprasyPagos
        .getIdCategoriaDeCompra() : "";
    String tipoLinea = paramComprasyPagos.getCodTipoLinea() != null ? paramComprasyPagos
        .getCodTipoLinea() : "";

    bodyRequest.setTipoLinea(tipoLinea);
    bodyRequest
        .setIdAplicacionSolicitante(Constantes.VALOR_ID_APLICACION_SOLICITANTE);
    bodyRequest.setCodCliente(datosSession.findElement(
        Constantes.SES_COD_CLIENTE).getText());
    bodyRequest.setOrigen(datosSession.findElement(Constantes.SES_ORIGEN)
        .getText());

    bodyRequest.setTipoTransaccion(Constantes.VALOR_TIPO_TRANSACCION);

    bodyRequest.setCategoria(Constantes.VALOR_CATEGORIA);
    bodyRequest.setIdDireccion(Constantes.VALOR_VACIO);
    bodyRequest.setIdServicioPrincipalFijo(Constantes.VALOR_VACIO);
    bodyRequest.setImportePago(Double.parseDouble(paramComprasyPagos
        .getImportePago()));
    bodyRequest.setCodigoMoneda(Constantes.VALOR_CODIGO_MONEDA);
    bodyRequest.setIdProductoDeCompra(idProductoDeCompra);
    bodyRequest.setIdCategoriaDeCompra(idCategoriaDeCompra);

    // MOTOR DE PAGOS
    try {
      bodyRequest.setCodigoPortal(VariablesWas.getCodigoPortalMotorPagos());
    } catch (NamingException e) {
      log.error(e);
    }
    // Nuevos campos
    bodyRequest.setTmCode(datosSession.findElement(
        Constantes.SES_COD_PLAN_TARIFARIO).getText());
    bodyRequest.setPrepagoCode(datosSession.findElement(
        Constantes.SES_COD_PLAN_COMERCIAL).getText());
    log.info("flagPivot pagarDocumento: "
        + utils.getSafelySessionVariableItem(datosSession,
            Constantes.QUERY_PIVOT_LINETYPE));
    bodyRequest.setflagPivot(utils.getSafelySessionVariableItem(datosSession,
        Constantes.QUERY_PIVOT_LINETYPE));
    bodyRequest.setCsIdPub(utils.getSafelySessionVariableItem(datosSession,
        Constantes.SES_CSIDPUB));
    bodyRequest.setProductoServicioBeneficiario(datosSession.findElement(
        Constantes.SES_ID_PRODUCTO_SERVICIO).getText());

    bodyRequest.setNombres(datosSession.findElement(Constantes.SES_NOMBRES)
        .getText());
    bodyRequest.setApellidos(datosSession.findElement(Constantes.SES_APELLIDOS)
        .getText());
    bodyRequest.setEmailNotificacion(datosSession.findElement(
        Constantes.SES_EMAIL_NOTIFICACION).getText());
    bodyRequest.setRazonSocial(datosSession.findElement(
        Constantes.SES_RAZON_SOCIAL).getText());
    bodyRequest.setIsPaymentEngine(paramComprasyPagos.getIsPaymentEngine());
    // MOTOR DE PAGOS
    utils.setBodyRequestSessionId(datosSession, bodyRequest);

    return bodyRequest;
  }

  public BodyRequest bodyPagarDocumento(WebAppAccess webAppAccess,
      ParamComprasyPagos paramComprasyPagos) {
    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);
    BodyRequest bodyRequest = new BodyRequest();

    String idProductoDeCompra = Utilitarios
        .getValueOrEmptyString(paramComprasyPagos.getIdProductoDeCompra());
    String idCategoriaDeCompra = Utilitarios
        .getValueOrEmptyString(paramComprasyPagos.getIdCategoriaDeCompra());
    String idMetodoPago = Utilitarios.getValueOrEmptyString(paramComprasyPagos
        .getIdMetodoPago());
    String objeto = Utilitarios.getValueOrEmptyString(paramComprasyPagos
        .getObjeto());
    String numeroOrden = Utilitarios.getValueOrEmptyString(paramComprasyPagos
        .getNumeroOrden());
    String flagFavorito = Utilitarios.getValueOrEmptyString(paramComprasyPagos
        .getFlagFavorito());

    String emailSesion = datosSession.findElement(
        Constantes.SES_EMAIL_NOTIFICACION).getText();

    bodyRequest.setNumeroOrden(numeroOrden);
    bodyRequest.setObjeto(objeto);
    bodyRequest
        .setEmailNotificacion(Utilitarios.isEmailValid(emailSesion) ? emailSesion
            : paramComprasyPagos.getEmailNotificacion());
    bodyRequest.setTmCode(datosSession.findElement(
        Constantes.SES_COD_PLAN_TARIFARIO).getText());
    bodyRequest.setPrepagoCode(datosSession.findElement(
        Constantes.SES_COD_PLAN_COMERCIAL).getText());
    bodyRequest.setCodigoCanal(Constantes.VALOR_ID_APLICACION_SOLICITANTE);
    bodyRequest.setIdProductoDeCompra(idProductoDeCompra);
    bodyRequest.setIdCategoriaDeCompra(idCategoriaDeCompra);
    bodyRequest.setIdMetodoPago(idMetodoPago);

    bodyRequest.setProductoServicioBeneficiario(datosSession.findElement(
        Constantes.SES_ID_PRODUCTO_SERVICIO).getText());
    setLineaOriginal(bodyRequest, datosSession,
        bodyRequest.getProductoServicioBeneficiario());
    bodyRequest.setNombres(datosSession.findElement(Constantes.SES_NOMBRES)
        .getText());
    bodyRequest.setApellidos(datosSession.findElement(Constantes.SES_APELLIDOS)
        .getText());
    bodyRequest.setRazonSocial(datosSession.findElement(
        Constantes.SES_RAZON_SOCIAL).getText());
    bodyRequest.setDireccion(datosSession.findElement(Constantes.SES_DIRECCION)
        .getText());
    bodyRequest.setCiudad(datosSession.findElement(Constantes.SES_CIUDAD)
        .getText());
    bodyRequest.setFlagFavorito(flagFavorito);
    // MOTOR DE PAGOS
    bodyRequest.setIsPaymentEngine(paramComprasyPagos.getIsPaymentEngine());
    // MOTOR DE PAGOS
    log.info("flagPivot pagarDocumento: "
        + utils.getSafelySessionVariableItem(datosSession,
            Constantes.QUERY_PIVOT_LINETYPE));
    bodyRequest.setflagPivot(utils.getSafelySessionVariableItem(datosSession,
        Constantes.QUERY_PIVOT_LINETYPE));
    log.info("flagPivot - pagarDocumento BodyRequest:"
        + bodyRequest.getflagPivot());
    bodyRequest.setCodCliente(datosSession.findElement(
        Constantes.SES_COD_CLIENTE).getText());
    bodyRequest.setCsIdPub(utils.getSafelySessionVariableItem(datosSession,
        Constantes.SES_CSIDPUB));
    log.info("CsIdPub - BodyRequest:" + bodyRequest.getCsIdPub());
    utils.setBodyRequestSessionId(datosSession, bodyRequest);

    bodyRequest.setMarketActivity(paramComprasyPagos.getMarketActivity());

    return bodyRequest;
  }

  public BodyRequest bodyValidarProductoCompra(WebAppAccess webAppAccess,
      BodyRequest bodyRequest, ParamComprasyPagos paramComprasyPagos) {

    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);
    String idProductoDeCompra = paramComprasyPagos.getIdProductoDeCompra() != null ? paramComprasyPagos
        .getIdProductoDeCompra() : "";
    String idCategoriaDeCompra = paramComprasyPagos.getIdCategoriaDeCompra() != null ? paramComprasyPagos
        .getIdCategoriaDeCompra() : "";
    String tipoValidacion = paramComprasyPagos.getTipoValidacion() != null ? paramComprasyPagos
        .getTipoValidacion() : "";
    String vigenciaProducto = paramComprasyPagos.getVigenciaProducto() != null ? paramComprasyPagos
        .getVigenciaProducto() : "";

    bodyRequest.setTipoValidacion(tipoValidacion);
    bodyRequest.setVigenciaProducto(vigenciaProducto);
    bodyRequest.setIdCategoriaDeCompra(idCategoriaDeCompra);
    bodyRequest.setIdProductoDeCompra(idProductoDeCompra);
    bodyRequest.setIdContrato(datosSession.findElement(
        Constantes.SES_CONTRACT_NUMBER).getText());

    log.info("flagPivot ValidarProductoCompra: "
        + utils.getSafelySessionVariableItem(datosSession,
            Constantes.QUERY_PIVOT_LINETYPE));
    bodyRequest.setflagPivot(utils.getSafelySessionVariableItem(datosSession,
        Constantes.QUERY_PIVOT_LINETYPE));
    log.info("flagPivot - ValidarProductoCompra BodyRequest:"
        + bodyRequest.getflagPivot());

    return bodyRequest;
  }

  public BodyRequest bodyEnviarValidarToken(WebAppAccess webAppAccess,
      String requestJson, BodyRequest bodyRequest, int tipoRequest) {
    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);
    ParamValidarUsuario param = new ParamValidarUsuario();

    try {
      param = mapper.readValue(requestJson, ParamValidarUsuario.class);

    } catch (Exception e) {
      log.info("error mapeo par�metros :" + e);
    }

    String tipoDocumento = datosSession.findElement(Constantes.SES_TIPO_DOC)
        .getText();
    String numeroDocumento = datosSession.findElement(
        Constantes.SES_NUM_DOCUMENTO).getText();
    String iporigen = datosSession.findElement(Constantes.SES_WS_IP).getText();
    String mailCelEnvio = param.getMailCelEnvio();

    bodyRequest.setTipoDocumento(tipoDocumento);
    bodyRequest.setNumeroDocumento(numeroDocumento);

    // Sobreescribir el numero enviado por el front
    bodyRequest.setMailCelEnvio(datosSession.findElement(
        Constantes.SES_ID_PRODUCTO_SERVICIO).getText());

    if (tipoRequest == Constantes.TOKEN_SMS_ENVIAR) {
      bodyRequest.setIporigen(iporigen);
    } else {
      String codigoSecreto = param.getCodigoSecreto();
      bodyRequest.setCodigoSecreto(codigoSecreto);
    }

    return bodyRequest;
  }

  public BodyRequest bodyEnviarNotificaciones(WebAppAccess webAppAccess,
      String requestJson) {
    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);
    ParamValidarUsuario param = new ParamValidarUsuario();
    BodyRequest bodyRequest = new BodyRequest();
    try {
      param = mapper.readValue(requestJson, ParamValidarUsuario.class);

    } catch (Exception e) {
      log.info("error mapeo par�metros :" + e);
    }

    String mailNotificacion = param.getEmail();
    String flagEstadoMail = param.getFlagEstadoMail();
    String idTransaccionCompra = param.getIdTransaccionCompra();
    String urlNotificacionImage = param.getNotificacionURLImage() != null ? param
        .getNotificacionURLImage() : "";
    String fechaSorteoCanje = param.getFechaSorteoCanje() != null ? param
        .getFechaSorteoCanje() : "";
    String asuntoCorreoCanje = param.getAsuntoCorreoCanje() != null ? param
        .getAsuntoCorreoCanje() : "";
    String textoNotificacionCorreoCanje = param
        .getTextoNotificacionCorreoCanje() != null ? param
        .getTextoNotificacionCorreoCanje() : "";
    String linkCondicionesSorteo = param.getLinkCondicionesSorteo() != null ? param
        .getLinkCondicionesSorteo() : "";
    String codigoCategoria = param.getCodigoCategoria() != null ? param
        .getCodigoCategoria() : "";

    bodyRequest.setEmail(mailNotificacion);
    bodyRequest.setFlagEstadoMail(flagEstadoMail);
    bodyRequest.setIdTransaccionCompra(idTransaccionCompra);
    bodyRequest.setIdProductoServicio(datosSession.findElement(
        Constantes.SES_ID_PRODUCTO_SERVICIO).getText());
    bodyRequest.setNotificacionURLImage(urlNotificacionImage);
    bodyRequest.setFechaSorteoCanje(fechaSorteoCanje);
    bodyRequest.setAsuntoCorreoCanje(asuntoCorreoCanje);
    bodyRequest.setTextoNotificacionCorreoCanje(textoNotificacionCorreoCanje);
    bodyRequest.setLinkCondicionesSorteo(linkCondicionesSorteo);
    bodyRequest.setCodigoCategoria(codigoCategoria);
    utils.setBodyRequestSessionId(datosSession, bodyRequest);
    return bodyRequest;
  }

  public BodyRequest bodyValidacionesLDAP(WebAppAccess webAppAccess,
      String requestJson, int tipoRequest) {
    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);
    ParamValidarUsuario param = new ParamValidarUsuario();
    BodyRequest bodyRequest = new BodyRequest();
    BodyAuditoria bodyAuditoria = new BodyAuditoria();

    try {
      param = mapper.readValue(requestJson, ParamValidarUsuario.class);

    } catch (Exception e) {
      log.info("error mapeo par�metros :" + e);
    }
    String mail = param.getMail();
    String contrasena = param.getContrasena();

    bodyAuditoria.setIdTransaccional(datosSession.findElement(
        Constantes.SES_ID_TRANSACCION).getText());
    bodyAuditoria
        .setIdAplicacionSolicitante(Constantes.VALOR_ID_APLICACION_SOLICITANTE);
    bodyAuditoria.setUsuarioLogueado(Constantes.VALOR_VACIO);
    bodyAuditoria.setFecha(Constantes.VALOR_VACIO);
    bodyAuditoria.setHora(Constantes.VALOR_VACIO);
    bodyAuditoria.setIpOrigen(Constantes.VALOR_VACIO);
    bodyAuditoria.setNombrePC(Constantes.VALOR_VACIO);
    bodyAuditoria.setUsuarioDueno(Constantes.VALOR_VACIO);
    bodyAuditoria.setUsuarioVinculado(Constantes.VALOR_VACIO);
    bodyAuditoria.setUsuarioLogueado(mail);
    bodyRequest.setBodyAuditoria(bodyAuditoria);
    bodyRequest.setMail(mail);
    if (tipoRequest == 1) {
      bodyRequest.setContrasena(contrasena);
    } else if (tipoRequest == 2) {
      bodyRequest.setFlagValidarCuentaBloqueada(Constantes.VALOR_FALSE);
    }

    return bodyRequest;
  }

  public BodyRequest bodyValidarLineaCompra(WebAppAccess webAppAccess,
      String requestJson) {
    log.info("1 : bodyValidarLineaCompra :" + requestJson);
    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);
    BodyRequest bodyRequest = new BodyRequest();
    BodyAuditoria bodyAuditoria = new BodyAuditoria();
    ParamValidarUsuario param = new ParamValidarUsuario();

    try {
      param = mapper.readValue(requestJson, ParamValidarUsuario.class);

    } catch (Exception e) {
      log.info("error mapeo par�metros :" + e);
    }

    String email = param.getMail() != null ? param.getMail() : "";

    BodyIdentificadorUsuario bodyUsuario = new BodyIdentificadorUsuario();
    bodyUsuario.setEmail(email);
    bodyUsuario.setNumeroDocumento(Constantes.VALOR_VACIO);
    bodyUsuario.setTipoDocumento(Constantes.VALOR_VACIO);

    String idCuenta = datosSession.findElement(Constantes.SES_ID_CUENTA)
        .getText();
    String idRecibo = datosSession.findElement(Constantes.SES_ID_RECIBO)
        .getText();
    String idProductoServicio = datosSession.findElement(
        Constantes.SES_ID_PRODUCTO_SERVICIO).getText();
    String tipoCliente = datosSession.findElement(Constantes.SES_TIPO_CLIENTE)
        .getText();
    String tipoLinea = datosSession.findElement(Constantes.SES_TIPO_LINEA)
        .getText();

    bodyAuditoria.setIdTransaccional(datosSession.findElement(
        Constantes.SES_ID_TRANSACCION).getText());
    bodyAuditoria
        .setIdAplicacionSolicitante(Constantes.VALOR_ID_APLICACION_SOLICITANTE);
    bodyAuditoria.setUsuarioLogueado(Constantes.VALOR_VACIO);
    bodyAuditoria.setFecha(Constantes.VALOR_VACIO);
    bodyAuditoria.setHora(Constantes.VALOR_VACIO);
    bodyAuditoria.setIpOrigen(Constantes.VALOR_VACIO);
    bodyAuditoria.setNombrePC(Constantes.VALOR_VACIO);
    bodyAuditoria.setUsuarioDueno(Constantes.VALOR_VACIO);
    bodyAuditoria.setUsuarioLogueado(Constantes.VALOR_VACIO);
    bodyRequest.setBodyAuditoria(bodyAuditoria);
    bodyRequest.setBodyIdentificadorUsuario(bodyUsuario);
    bodyRequest.setCategoria(Constantes.VALOR_CATEGORIA);
    bodyRequest.setTipoLinea(Constantes.VALOR_TIPO_LINEA_TODOS);
    bodyRequest.setTipoCliente(datosSession.findElement(
        Constantes.SES_TIPO_CLIENTE).getText());
    bodyRequest.setTipoPermiso(Constantes.VALOR_TIPO_PERMISO_TODOS);
    bodyRequest.setTitularidadServicio(Constantes.VALOR_TITULARIDAD);
    bodyRequest.setPagina(Constantes.VALOR_PAGINA);
    bodyRequest.setCantResultadosPagina(Constantes.VALOR_CANTIDAD_PAGINA);
    bodyRequest.setProductoPrincipalXidRecibo(Constantes.VALOR_FALSE);
    bodyRequest.setAfiliadoCorporativo(Constantes.VALOR_FALSE);
    bodyRequest.setIdCuenta(idCuenta);
    bodyRequest.setIdRecibo(idRecibo);
    bodyRequest.setIdProductoServicio(idProductoServicio);
    bodyRequest.setTipoCliente(tipoCliente);
    bodyRequest.setTipoLinea(tipoLinea);
    bodyRequest.setIdDireccion(Constantes.VALOR_VACIO);
    bodyRequest.setNombreProducto(Constantes.VALOR_VACIO);
    bodyRequest.setIdAplicacionSolicitante(Constantes.VALOR_VACIO);
    bodyRequest.setWsIp(Constantes.VALOR_VACIO);

    return bodyRequest;
  }

  public BodyRequest bodyRequestConfirmarAdelanto(WebAppAccess webAppAccess,
      ParamValidaciones confirmarAdelantoRequest) {
    BodyRequest bodyRequest = new BodyRequest();
    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);
    String numLinea = datosSession.findElement(Constantes.SES_NUM_LINEA)
        .getText();

    bodyRequest.setTmCode(datosSession.findElement(
        Constantes.SES_COD_PLAN_TARIFARIO).getText());
    bodyRequest.setPrepagoCode(datosSession.findElement(
        Constantes.SES_COD_PLAN_COMERCIAL).getText());

    setLineaOriginal(
        bodyRequest,
        datosSession,
        (numLinea != Constantes.VALOR_VACIO ? numLinea : Constantes.VALOR_VACIO));

    bodyRequest.setNumeroLinea(numLinea != Constantes.VALOR_VACIO ? numLinea
        : Constantes.VALOR_VACIO);
    bodyRequest.setIdProductoDeCompra(Utilitarios
        .getValueOrDefaultString(confirmarAdelantoRequest.getProductId()));
    bodyRequest.setEmailNotificacion(Utilitarios
        .getValueOrDefaultString(datosSession.findElement(
            Constantes.SES_EMAIL_NOTIFICACION).getText()));
    utils.setBodyRequestSessionId(datosSession, bodyRequest);

    return bodyRequest;
  }

  public String setLineaOriginal(BodyRequest bodyRequest, IXml datosSession,
      String lineaBeneficiaria) {
    try {
      String lineaPagadora = Constantes.VALOR_VACIO;
      String lineaOriginalPrepagoCode = Constantes.VALOR_VACIO;
      String lineaOriginalTMCode = Constantes.VALOR_VACIO;

      if (datosSession.findElement(Constantes.SES_CANAL).getText()
          .equals(Constantes.MICLAROWEB_CANAL)) {
        lineaPagadora = lineaBeneficiaria;
        log.info("Linea pagadora para Portal Compras en MiClaroWeb: "
            + lineaPagadora);
        lineaOriginalPrepagoCode = bodyRequest.getPrepagoCode();
        lineaOriginalTMCode = bodyRequest.getTmCode();
      } else {
        lineaPagadora = datosSession.findElement(Constantes.LINEA_ORIGINAL)
            .getText();
        lineaOriginalPrepagoCode = datosSession.findElement(
            Constantes.LINEA_ORIGINAL_PLAN_PREPAGO).getText();
        lineaOriginalTMCode = datosSession.findElement(
            Constantes.LINEA_ORIGINAL_PLAN_TMCODE).getText();
        log.info("Linea pagadora para Portal Compras Otros Canales (No MiClaroWeb): "
            + lineaPagadora);
        if (lineaPagadora == null
            || lineaPagadora.trim().equals(Constantes.VALOR_VACIO)) {
          lineaPagadora = lineaBeneficiaria;
          lineaOriginalPrepagoCode = bodyRequest.getPrepagoCode();
          lineaOriginalTMCode = bodyRequest.getTmCode();
          log.info("Linea pagadora para Portal Compras Otros Canales (No MiClaroWeb) Backup:  "
              + lineaPagadora);
        }
      }
      bodyRequest.setProductoServicioPagador(lineaPagadora);
      bodyRequest.setPrepagoCodePagador(lineaOriginalPrepagoCode);
      bodyRequest.setTmCodePagador(lineaOriginalTMCode);
      return lineaPagadora;
    } catch (Exception e) {
      bodyRequest.setProductoServicioPagador(lineaBeneficiaria);
      bodyRequest.setPrepagoCodePagador(bodyRequest.getPrepagoCode());
      bodyRequest.setTmCodePagador(bodyRequest.getTmCode());
      return lineaBeneficiaria;
    }
  }

  public BodyRequest bodyRequestFavoritos(WebAppAccess webAppAccess,
      ParamComprasyPagos paramComprasyPagos) {
    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);
    BodyRequest bodyRequest = new BodyRequest();
    String idProductoFavorito = paramComprasyPagos.getIdProducto();
    String accion = paramComprasyPagos.getAccion();
    String idMetodoPago = paramComprasyPagos.getIdMetodoPago();

    String numLinea = datosSession.findElement(Constantes.SES_NUM_LINEA)
        .getText();

    bodyRequest.setNumeroLinea(numLinea != Constantes.VALOR_VACIO ? numLinea
        : Constantes.VALOR_VACIO);
    bodyRequest.setIdProducto(idProductoFavorito);
    bodyRequest.setAccion(accion);
    bodyRequest.setIdMetodoPago(idMetodoPago);

    utils.setBodyRequestSessionId(datosSession, bodyRequest);

    return bodyRequest;
  }

  public BodyRequest bodyRegistrarRecargaTC(WebAppAccess webAppAccess,
      BodyRequest bodyRequest, ParamComprasyPagos paramComprasyPagos) {

    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);
    String idProductoDeCompra = paramComprasyPagos.getIdProductoDeCompra() != null ? paramComprasyPagos
        .getIdProductoDeCompra() : "";
    String idCategoriaDeCompra = paramComprasyPagos.getIdCategoriaDeCompra() != null ? paramComprasyPagos
        .getIdCategoriaDeCompra() : "";
    String codTipoLinea = paramComprasyPagos.getCodTipoLinea() != null ? paramComprasyPagos
        .getCodTipoLinea() : "";
    String idMetodoPago = Utilitarios.getValueOrEmptyString(paramComprasyPagos
        .getIdMetodoPago());
    bodyRequest.setTipoTransaccion(Constantes.VALOR_TIPO_TRANSACCION_RECARGA);
    bodyRequest.setCodCliente(datosSession.findElement(
        Constantes.SES_COD_CLIENTE).getText());
    bodyRequest
        .setIdAplicacionSolicitante(Constantes.VALOR_ID_APLICACION_SOLICITANTE);
    bodyRequest.setOrigen(datosSession.findElement(Constantes.SES_ORIGEN)
        .getText());
    // bodyRequest.setTipoLinea(tipoLinea);
    bodyRequest.setCodTipoLinea(codTipoLinea);
    bodyRequest.setCodigoMoneda(Constantes.VALOR_CODIGO_MONEDA);
    bodyRequest.setIdCategoriaDeCompra(idCategoriaDeCompra);
    bodyRequest.setIdProductoDeCompra(idProductoDeCompra);
    bodyRequest.setIdMetodoPago(idMetodoPago);

    bodyRequest.setCategoria(Constantes.VALOR_CATEGORIA);
    bodyRequest.setIdDireccion(Constantes.VALOR_VACIO);
    bodyRequest.setIdServicioPrincipalFijo(Constantes.VALOR_VACIO);
    bodyRequest.setImportePago(Double.parseDouble(paramComprasyPagos
        .getImportePago()));

    bodyRequest.setNombres(datosSession.findElement(Constantes.SES_NOMBRES)
        .getText());
    bodyRequest.setApellidos(datosSession.findElement(Constantes.SES_APELLIDOS)
        .getText());
    bodyRequest.setEmailNotificacion(datosSession.findElement(
        Constantes.SES_EMAIL_NOTIFICACION).getText());
    bodyRequest.setRazonSocial(datosSession.findElement(
        Constantes.SES_RAZON_SOCIAL).getText());

    // MOTOR DE PAGOS
    try {
      bodyRequest.setCodigoPortal(VariablesWas.getCodigoPortalMotorPagos());
    } catch (NamingException e) {
      log.error(e);
    }

    bodyRequest.setIsPaymentEngine(paramComprasyPagos.getIsPaymentEngine());
    // MOTOR DE PAGOS
    utils.setBodyRequestSessionId(datosSession, bodyRequest);

    return bodyRequest;
  }

  public BodyRequest bodyFinalizarRecargaTC(WebAppAccess webAppAccess,
      ParamComprasyPagos paramComprasyPagos) {
    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);
    BodyRequest bodyRequest = new BodyRequest();

    String idProductoDeCompra = Utilitarios
        .getValueOrEmptyString(paramComprasyPagos.getIdProductoDeCompra());
    String idCategoriaDeCompra = Utilitarios
        .getValueOrEmptyString(paramComprasyPagos.getIdCategoriaDeCompra());
    String idMetodoPago = Utilitarios.getValueOrEmptyString(paramComprasyPagos
        .getIdMetodoPago());
    String objeto = Utilitarios.getValueOrEmptyString(paramComprasyPagos
        .getObjeto());
    String numeroOrden = Utilitarios.getValueOrEmptyString(paramComprasyPagos
        .getNumeroOrden());
    String flagFavorito = Utilitarios.getValueOrEmptyString(paramComprasyPagos
        .getFlagFavorito());

    String emailSesion = datosSession.findElement(
        Constantes.SES_EMAIL_NOTIFICACION).getText();

    bodyRequest.setNumeroOrden(numeroOrden);
    bodyRequest.setObjeto(objeto);
    bodyRequest
        .setEmailNotificacion(Utilitarios.isEmailValid(emailSesion) ? emailSesion
            : paramComprasyPagos.getEmailNotificacion());
    bodyRequest.setTmCode(datosSession.findElement(
        Constantes.SES_COD_PLAN_TARIFARIO).getText());
    bodyRequest.setPrepagoCode(datosSession.findElement(
        Constantes.SES_COD_PLAN_COMERCIAL).getText());
    bodyRequest.setCodigoCanal(Constantes.VALOR_ID_APLICACION_SOLICITANTE);
    bodyRequest.setIdProductoDeCompra(idProductoDeCompra);
    bodyRequest.setIdCategoriaDeCompra(idCategoriaDeCompra);
    bodyRequest.setIdMetodoPago(idMetodoPago);

    bodyRequest.setProductoServicioBeneficiario(datosSession.findElement(
        Constantes.SES_ID_PRODUCTO_SERVICIO).getText());
    setLineaOriginal(bodyRequest, datosSession,
        bodyRequest.getProductoServicioBeneficiario());
    bodyRequest.setNombres(datosSession.findElement(Constantes.SES_NOMBRES)
        .getText());
    bodyRequest.setApellidos(datosSession.findElement(Constantes.SES_APELLIDOS)
        .getText());
    bodyRequest.setRazonSocial(datosSession.findElement(
        Constantes.SES_RAZON_SOCIAL).getText());
    bodyRequest.setDireccion(datosSession.findElement(Constantes.SES_DIRECCION)
        .getText());
    bodyRequest.setCiudad(datosSession.findElement(Constantes.SES_CIUDAD)
        .getText());
    bodyRequest.setFlagFavorito(flagFavorito);
    // MOTOR DE PAGOS
    bodyRequest.setIsPaymentEngine(paramComprasyPagos.getIsPaymentEngine());
    // MOTOR DE PAGOS
    log.info("flagPivot pagarDocumento: "
        + utils.getSafelySessionVariableItem(datosSession,
            Constantes.QUERY_PIVOT_LINETYPE));
    bodyRequest.setflagPivot(utils.getSafelySessionVariableItem(datosSession,
        Constantes.QUERY_PIVOT_LINETYPE));
    log.info("flagPivot - pagarDocumento BodyRequest:"
        + bodyRequest.getflagPivot());
    bodyRequest.setCodCliente(datosSession.findElement(
        Constantes.SES_COD_CLIENTE).getText());
    bodyRequest.setCsIdPub(utils.getSafelySessionVariableItem(datosSession,
        Constantes.SES_CSIDPUB));
    log.info("CsIdPub - BodyRequest:" + bodyRequest.getCsIdPub());
    utils.setBodyRequestSessionId(datosSession, bodyRequest);

    bodyRequest.setMarketActivity(paramComprasyPagos.getMarketActivity());
    return bodyRequest;
  }
}
