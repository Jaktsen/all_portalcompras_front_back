package com.claro.services;

import java.io.IOException;
import java.io.Serializable;
import java.net.InetAddress;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.naming.NamingException;
import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;

import com.bowstreet.util.IXml;
import com.bowstreet.webapp.WebAppAccess;
import com.claro.connect.ConnectionRest;
import com.claro.domain.BodyIdentificadorUsuario;
import com.claro.domain.BodyListaRecibos;
import com.claro.domain.BodyNotificaciones;
import com.claro.domain.BodyRequest;
import com.claro.domain.ConsultarLineaCuentaRequest;
import com.claro.domain.HeaderRequest;
import com.claro.domain.HeaderRequestBean;
import com.claro.domain.MessageRequest;
import com.claro.domain.MessageRequestBase;
import com.claro.domain.ParamComprasyPagos;
import com.claro.domain.ParamObtenerSaldo;
import com.claro.domain.ParamValidarDegradacion;
import com.claro.domain.ParamLogData;
import com.claro.domain.ParamRequest;
import com.claro.util.AutenticacionMiClaro;
import com.claro.util.Constantes;
import com.claro.util.CrearRequestServicios;
import com.claro.util.PincodeKeys;
import com.claro.util.SetearVariablesSession;
import com.claro.util.Utilitarios;
import com.claro.util.Utils;
import com.claro.util.VariablesWas;
import com.claro.util.Verificacion;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ibm.portal.portlet.Constants;

public class ComprasyPagos extends Verificacion implements Serializable {
  private Utils utils = new Utils();

  private static final String PAGE_IP_MAIN = "ip_main";

  /**
   * create for jllopez
   */
  private static final long serialVersionUID = 1L;

  private static final Logger log = Logger.getLogger(ComprasyPagos.class);
  private static final Logger logSP = Logger.getLogger("sp"); // Se agrega
  // llamado para
  // registrar el
  // Log de SP.
  private static final ObjectMapper mapper = new ObjectMapper();

  public void onComprasPagosRequest(WebAppAccess webAppAccess)
      throws IOException, NamingException {

    String idxP = Constantes.VALOR_ID_PRODUCTO;
    String idMp = Constantes.VALOR_ID_METODOPAGO;

    log.info("En onComprasPagosRequest VERSION: " + Constantes.APP_VERSION);

    javax.portlet.PortletRequest portletRequest = (javax.portlet.PortletRequest) webAppAccess
        .getHttpServletRequest().getAttribute(Constants.PORTLET_REQUEST);
    HttpServletRequest req = com.ibm.wps.pb.utils.portlet.PortletUtils
        .getHttpServletRequest((portletRequest));

    log.info("Porlet Request: " + portletRequest);
    log.info("RequestServlet: " + req);

    log.info("Metodo HTTP: " + req.getMethod());
    log.info("Tipo de contenido pedido: "
        + req.getHeader(Constantes.HEADER_ACCEPT));

    try {
      log.info("Request URL: " + req.getRequestURL());
      log.info("Querystring: " + req.getQueryString());
      String token = req.getParameter(Constantes.PARAM_TOKEN_MP);
      if (!Utilitarios.getValueOrDefaultString(token).equals(
          Constantes.VALOR_VACIO)) {
        log.info("Llega redireccion de token motor de pagos: " + token);
      }
    } catch (Exception e) {
      log.error("Error parseando querystring");
    }

    if (req.getMethod() != null
        && req.getMethod().equals(Constantes.METODO_GET)
        && req.getHeader(Constantes.HEADER_ACCEPT) != null
        && req.getHeader(Constantes.HEADER_ACCEPT).contains(
            Constantes.CONTENT_TYPE_TEXT_HTML)) {
      final IXml datosSesion = webAppAccess.getVariables().getXml(
          Constantes.VAR_DATOS_SESION);

      if (req.getQueryString() != null) {
        log.info("Querystring !=null" + req.getQueryString());
        try {
          idxP = req.getParameter(Constantes.PARAM_IDXP);

          log.info("parametro de  idProducto: " + idxP);
          idMp = req.getParameter(Constantes.PARAM_MP);

          log.info("parametro de  MetodoPago: " + idMp);
        } catch (Exception e) {

          log.info("Querystring =null", e);
        }
      }
      datosSesion.findElement(Constantes.SES_ID_PRODUCTO).setText(idxP);

      /* se renicia el valor para el front, tambien es estado de la compra */
      datosSesion.findElement(Constantes.SES_VALIDO).setText(
          Constantes.VALOR_FALSE);

      /* Si es header enrichment */
      String lineaHE = datosSesion.findElement(Constantes.SES_NUM_LINEA_HE)
          .getText();
      if (lineaHE != null && !lineaHE.trim().isEmpty()) {
        datosSesion.findElement(Constantes.SES_VALIDO).setText(
            Constantes.VALOR_TRUE);
      }

      log.info("Header enrichment lineaHE: " + lineaHE);
      log.info("Datos session: " + datosSesion);

      log.info("El canal es: "
          + datosSesion.findElement(Constantes.SES_CANAL).getText());

    }
  }

  public IXml obtenerTipoCliente(WebAppAccess webAppAccess, String requestJson)
      throws IOException, NamingException {

    Utilitarios.limpiarVariableSession(webAppAccess);
    String mensajeLog = Utilitarios.obtenerMensajeLog(webAppAccess,
        Constantes.HEADER_OPERACION_IDENTIFICAR_USUARIO);
    log.info(mensajeLog + "1 Inicio "
        + Constantes.HEADER_OPERACION_IDENTIFICAR_USUARIO);

    String urlIdentificarUsuario = VariablesWas.getURLIdentificarUsuario();
    URL url = new URL(urlIdentificarUsuario);
    ConnectionRest connRest = new ConnectionRest();
    SetearVariablesSession setearVariablesSession = new SetearVariablesSession();
    IXml result = null;
    IXml resultResponse = null;
    IXml xmlDatosLinea = null;
    String idRespuestaDatosLinea = "";

    MessageRequest messageRequest = new MessageRequest();
    MessageRequestBase messageRequestBase = new MessageRequestBase();
    HeaderRequest headerRequest = new HeaderRequest();
    HeaderRequestBean headerRequestBean = new HeaderRequestBean();
    BodyRequest bodyRequest = new BodyRequest();
    ParamRequest param = new ParamRequest();

    log.info(mensajeLog + "2 requestJson :" + requestJson);
    try {
      param = mapper.readValue(requestJson, ParamRequest.class);

    } catch (Exception e) {
      resultResponse = Utilitarios.setearErrorGeneral(webAppAccess,
          Constantes.HEADER_OPERACION_IDENTIFICAR_USUARIO);
      log.error(mensajeLog + "error mapeo parï¿½metros: ", e);
    }
    boolean validaCapcha = Boolean.parseBoolean(VariablesWas
        .getConstanteCapcha());
    String numeroConsulta = param.getMsisdn();
    SetearVariablesSession
        .setearResponseIdentificarUsuario(webAppAccess, param);
    if (validaCapcha == true) {
      if (param.getCodigocaptcha() != null
          && !param.getCodigocaptcha().isEmpty()
          && verificarCaptcha(webAppAccess, param.getCodigocaptcha())) {
      } else {
        resultResponse = Utilitarios.setearErrorGeneral(webAppAccess,
            Constantes.METODO_CAPCHA);
        return resultResponse;
      }
    }

    IXml datosSesion = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);
    (new Utils()).storeOriginalLine(datosSesion, Constantes.VALOR_CODIGO_PAIS
        + numeroConsulta, Constantes.VALOR_VACIO);

    Utilitarios.llenarHeaderRequestDataPowerAPP(webAppAccess,
        headerRequestBean, Constantes.HEADER_MODULO_IDENTIFICAR_USUARIO,
        Constantes.HEADER_OPERACION_IDENTIFICAR_USUARIO);
    bodyRequest.setMsisdn(numeroConsulta);
    headerRequest.setHeaderRequestBean(headerRequestBean);
    messageRequestBase.setHeaderRequest(headerRequest);
    messageRequestBase.setBodyRequest(bodyRequest);
    messageRequest.setMessageRequestBase(messageRequestBase);

    String input = mapper.writeValueAsString(messageRequest);
    log.info(mensajeLog + "3 Antes de la Conexion");
    result = connRest.connectRestCliente(url, input,
        Constantes.HEADER_OPERACION_IDENTIFICAR_USUARIO, webAppAccess);

    String statusHeader = Utilitarios.obtenerHeaderResponseStatus(webAppAccess,
        result);
    String statusBody = Utilitarios.obtenerResponseStatus(webAppAccess, result);

    log.info(mensajeLog + "4 statusHeader :" + statusHeader + " statusBody :"
        + statusBody);

    if (result != null && Integer.parseInt(statusHeader) == 0) {
      if (Integer.parseInt(statusBody) == 0) {
        // this.queryPivot(webAppAccess, numeroConsulta);
        xmlDatosLinea = setearVariablesSession.setearResponseDatosLinea(
            webAppAccess, result, numeroConsulta);
        idRespuestaDatosLinea = Utilitarios.obtenerBodyResponseDefaultID(
            webAppAccess, xmlDatosLinea);
        log.info(mensajeLog + "5 idRespuestaDatosLinea :"
            + idRespuestaDatosLinea);
        if (Integer.parseInt(idRespuestaDatosLinea) == 0) {
          resultResponse = Utilitarios.setearResponseObtenerTipoCliente(
              webAppAccess, result, idRespuestaDatosLinea, utils);
        } else {
          resultResponse = xmlDatosLinea;
        }
      } else {
        resultResponse = Utilitarios.setearErrorControladoIdentificarUsuario(
            webAppAccess, result);
      }
    } else {
      resultResponse = Utilitarios.setearErrorGeneral(webAppAccess,
          Constantes.HEADER_OPERACION_IDENTIFICAR_USUARIO);
    }
    log.info(mensajeLog + "6 resultResponse :" + resultResponse);

    return resultResponse;

  }

  public IXml obtenerTipoClienteNoAutenticado(WebAppAccess webAppAccess,
      String requestJson) throws NamingException, IOException {

    Utilitarios.limpiarVariableSession(webAppAccess);

    String mensajeLog = Utilitarios.obtenerMensajeLog(webAppAccess,
        Constantes.HEADER_OPERACION_OBTENER_CLIENTE_NO_AUTENTICADO);
    log.info(mensajeLog + "1 Inicio "
        + Constantes.HEADER_OPERACION_OBTENER_CLIENTE_NO_AUTENTICADO);

    String urlIdentificarUsuario = VariablesWas.getURLIdentificarUsuario();
    URL url = new URL(urlIdentificarUsuario);
    ConnectionRest connRest = new ConnectionRest();
    SetearVariablesSession setearVariablesSession = new SetearVariablesSession();
    IXml result = null;
    IXml resultResponse = null;
    IXml xmlDatosLinea = null;
    String idRespuestaDatosLinea = "";

    MessageRequest messageRequest = new MessageRequest();
    MessageRequestBase messageRequestBase = new MessageRequestBase();
    HeaderRequest headerRequest = new HeaderRequest();
    HeaderRequestBean headerRequestBean = new HeaderRequestBean();
    BodyRequest bodyRequest = new BodyRequest();
    ParamRequest param = new ParamRequest();
    log.info(mensajeLog + "2 requestJson :" + requestJson);
    try {
      param = mapper.readValue(requestJson, ParamRequest.class);

      final IXml datosSesion = webAppAccess.getVariables().getXml(
          Constantes.VAR_DATOS_SESION);
      if (param.isAutenticado()) {
        /* Se elimina el root para validar que realmente vino por header */
        datosSesion.findElement(Constantes.SES_ROOT).setText("");
        log.info(mensajeLog
            + "Se elimina el valor de ROOT para validar si vino por header");
        log.info(mensajeLog + "HEADER: "
            + datosSesion.findElement(Constantes.SES_NUM_LINEA_HE).getText());
      } else {
        /* Se elimina el header ya que a partir de ahora no es autenticado */
        datosSesion.findElement(Constantes.SES_NUM_LINEA_HE).setText("");
        /*
         * Se setea el flag de root denuevo ya que si paso por el root
         * inicialmente
         */
        datosSesion.findElement(Constantes.SES_ROOT).setText(
            String.valueOf(Constantes.VALOR_FLAG_ROOT));
        log.info(mensajeLog
            + "Se agrega el valor de ROOT ya que el usuario se logea como no autenticado");
        log.info(mensajeLog + "ROOT: "
            + datosSesion.findElement(Constantes.SES_ROOT).getText());
      }
    } catch (Exception e) {
      log.error(mensajeLog + "error mapeo parï¿½metros: ", e);
      resultResponse = Utilitarios.setearErrorGeneral(webAppAccess,
          Constantes.HEADER_OPERACION_OBTENER_CLIENTE_NO_AUTENTICADO);
    }
    String numeroConsulta = param.getMsisdn();
    SetearVariablesSession
        .setearResponseIdentificarUsuario(webAppAccess, param);
    Utilitarios.llenarHeaderRequestDataPowerAPP(webAppAccess,
        headerRequestBean, Constantes.HEADER_MODULO_IDENTIFICAR_USUARIO,
        Constantes.HEADER_OPERACION_OBTENER_CLIENTE_NO_AUTENTICADO);
    bodyRequest.setMsisdn(numeroConsulta);
    headerRequest.setHeaderRequestBean(headerRequestBean);
    messageRequestBase.setHeaderRequest(headerRequest);
    messageRequestBase.setBodyRequest(bodyRequest);
    messageRequest.setMessageRequestBase(messageRequestBase);
    String input = mapper.writeValueAsString(messageRequest);
    log.info(mensajeLog + "3 Antes de la Conexion");
    result = connRest.connectRestCliente(url, input,
        Constantes.HEADER_OPERACION_OBTENER_CLIENTE_NO_AUTENTICADO,
        webAppAccess);
    String statusHeader = Utilitarios.obtenerHeaderResponseStatus(webAppAccess,
        result);
    String statusBody = Utilitarios.obtenerResponseStatus(webAppAccess, result);
    log.info(mensajeLog + "4 statusHeader :" + statusHeader + " statusBody :"
        + statusBody);
    if (result != null && Integer.parseInt(statusHeader) == 0) {
      if (Integer.parseInt(statusBody) == 0) {
        // this.queryPivot(webAppAccess, numeroConsulta);
        xmlDatosLinea = setearVariablesSession.setearResponseDatosLinea(
            webAppAccess, result, numeroConsulta);
        idRespuestaDatosLinea = Utilitarios.obtenerBodyResponseDefaultID(
            webAppAccess, xmlDatosLinea);
        log.info(mensajeLog + "5 idRespuestaDatosLinea :"
            + idRespuestaDatosLinea);
        if (Integer.parseInt(idRespuestaDatosLinea) == 0) {
          resultResponse = Utilitarios.setearResponseObtenerTipoCliente(
              webAppAccess, result, idRespuestaDatosLinea, utils);
        } else {
          resultResponse = xmlDatosLinea;
        }
      } else {
        resultResponse = Utilitarios.setearErrorControladoIdentificarUsuario(
            webAppAccess, result);
      }
    } else {
      resultResponse = Utilitarios.setearErrorGeneral(webAppAccess,
          Constantes.HEADER_OPERACION_IDENTIFICAR_USUARIO);
    }
    log.info(mensajeLog + "6 resultResponse :" + resultResponse);
    return resultResponse;
  }

  public IXml obtenerDatosLinea(WebAppAccess webAppAccess,
      String lineaAconsultar) throws IOException, NamingException {
    String mensajeLog = Utilitarios.obtenerMensajeLog(webAppAccess,
        Constantes.HEADER_OPERACION_OBTENER_DATOS_LINEA);
    log.info(mensajeLog + "1 Inicio "
        + Constantes.HEADER_OPERACION_OBTENER_DATOS_LINEA);
    String urlObtenerDatosLinea = VariablesWas.getURLObtenerDatosLinea();
    URL url = new URL(urlObtenerDatosLinea);
    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);
    MessageRequestBase messageRequestBase = new MessageRequestBase();
    HeaderRequestBean headerRequestBean = new HeaderRequestBean();
    MessageRequest messageRequest = new MessageRequest();
    HeaderRequest headerRequest = new HeaderRequest();
    ConnectionRest connRest = new ConnectionRest();
    BodyRequest bodyRequest = new BodyRequest();
    IXml result = null;
    log.info(mensajeLog + "2 lineaAconsultar :" + lineaAconsultar);

    String numeroConsulta = Constantes.VALOR_CODIGO_PAIS + lineaAconsultar;
    datosSession.findElement(Constantes.SES_ID_PRODUCTO_SERVICIO).setText(
        numeroConsulta);
    llenarHeaderRequestDataPower(webAppAccess, headerRequestBean,
        Constantes.HEADER_MODULO_IDENTIFICAR_USUARIO,
        Constantes.HEADER_OPERACION_OBTENER_DATOS_LINEA);
    bodyRequest.setNumeroLinea(numeroConsulta);
    // LEA-Cambio de nombre
    // bodyRequest.setLineaOne(utils.getSafelySessionVariableItem(datosSession,
    // Constantes.QUERY_PIVOT_LINETYPE));
    bodyRequest.setflagPivot(utils.getSafelySessionVariableItem(datosSession,
        Constantes.QUERY_PIVOT_LINETYPE));
    // LEA-Add TIPO CLIENTE request
    log.info("2.1 TipoCliente a Consultar :"
        + utils.getSafelySessionVariableItem(datosSession,
            Constantes.SES_NOMBRE_TIPO_CLIENTE));
    bodyRequest.setTipoCliente(utils.getSafelySessionVariableItem(datosSession,
        Constantes.SES_NOMBRE_TIPO_CLIENTE));

    utils.setBodyRequestSessionId(datosSession, bodyRequest);

    headerRequest.setHeaderRequestBean(headerRequestBean);
    messageRequestBase.setHeaderRequest(headerRequest);
    messageRequestBase.setBodyRequest(bodyRequest);
    messageRequest.setMessageRequestBase(messageRequestBase);
    String input = mapper.writeValueAsString(messageRequest);
    log.info(mensajeLog + "3 Antes de la Conexion");
    result = connRest.connectRest(url, input,
        Constantes.HEADER_OPERACION_OBTENER_DATOS_LINEA, webAppAccess);
    log.info(mensajeLog + "4 resultResponse :" + result);
    return result;
  }

  public IXml obtenerCreditoSaldoProducto(WebAppAccess webAppAccess,
      String requestJson) throws IOException, NamingException {
    String mensajeLog = Utilitarios.obtenerMensajeLog(webAppAccess,
        Constantes.HEADER_OPERACION_CREDITO_SALDO);
    log.info(mensajeLog + "1 Inicio "
        + Constantes.HEADER_OPERACION_CREDITO_SALDO);
    String urlObtenerCreditoSaldo = VariablesWas.getURLObtenerCreditoSaldo();
    URL url = new URL(urlObtenerCreditoSaldo);
    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);
    CrearRequestServicios crearRequestServicios = new CrearRequestServicios();
    MessageRequestBase messageRequestBase = new MessageRequestBase();
    HeaderRequestBean headerRequestBean = new HeaderRequestBean();
    MessageRequest messageRequest = new MessageRequest();
    ConnectionRest connRest = new ConnectionRest();
    HeaderRequest headerRequest = new HeaderRequest();
    IXml result = null;
    log.info(mensajeLog + "2 requestJson :" + requestJson);
    BodyIdentificadorUsuario bodyUsuario = crearRequestServicios
        .requestIdentificadorUsuario(webAppAccess);
    BodyRequest bodyRequest = crearRequestServicios
        .bodyRequestBase(webAppAccess);
    bodyRequest.setOrigen(datosSession.findElement(Constantes.SES_ORIGEN)
        .getText());
    bodyRequest
        .setIdAplicacionSolicitante(Constantes.VALOR_ID_APLICACION_SOLICITANTE);
    llenarHeaderRequestDataPower(webAppAccess, headerRequestBean,
        Constantes.HEADER_MODULO_COMPRAS_Y_PAGOS,
        Constantes.HEADER_OPERACION_CREDITO_SALDO);

    bodyRequest.setBodyIdentificadorUsuario(bodyUsuario);
    // codIdPub - One
    bodyRequest.setCoIdPub(this.utils.getSafelySessionVariableItem(
        datosSession, Constantes.SES_CONTRACT_NUMBER));
    log.info("Seteando Valores para ONE ContractNumber"
        + bodyRequest.getCoIdPub());

    // One
    bodyRequest.setflagPivot(utils.getSafelySessionVariableItem(datosSession,
        Constantes.QUERY_PIVOT_LINETYPE));
    log.info("Seteando Valores para ONE SaldoProducto"
        + bodyRequest.getflagPivot());
    headerRequest.setHeaderRequestBean(headerRequestBean);
    messageRequestBase.setHeaderRequest(headerRequest);
    messageRequestBase.setBodyRequest(bodyRequest);
    messageRequest.setMessageRequestBase(messageRequestBase);
    String input = mapper.writeValueAsString(messageRequest);
    log.info(mensajeLog + "3 Antes de la Conexion");
    result = connRest.connectRest(url, input,
        Constantes.HEADER_OPERACION_CREDITO_SALDO, webAppAccess);
    log.info(mensajeLog + "4 resultResponse :" + result);
    return result;
  }

  // degradacion

  public IXml validarDegradacion(WebAppAccess webAppAccess, String requestJson)
      throws IOException, NamingException {
    String mensajeLog = Utilitarios.obtenerMensajeLog(webAppAccess,
        Constantes.HEADER_OPERACION_VALIDAR_DEGRADACION);
    log.info(mensajeLog + "1 Inicio "
        + Constantes.HEADER_OPERACION_VALIDAR_DEGRADACION);
    String urlValidarDegradacion = VariablesWas.getURLValidarDegradacion();
    MessageRequestBase messageRequestBase = new MessageRequestBase();
    HeaderRequestBean headerRequestBean = new HeaderRequestBean();
    MessageRequest messageRequest = new MessageRequest();
    HeaderRequest headerRequest = new HeaderRequest();
    ConnectionRest connRest = new ConnectionRest();
    URL url = new URL(urlValidarDegradacion);
    ParamValidarDegradacion paramValidarDegradacion = new ParamValidarDegradacion();
    IXml result = null;

    log.info(mensajeLog + "2 requestJson :" + requestJson);

    BodyRequest bodyRequest = new BodyRequest();
    paramValidarDegradacion = mapper.readValue(requestJson,
        ParamValidarDegradacion.class);

    bodyRequest.setTipoLinea(paramValidarDegradacion.getTipoLinea());
    bodyRequest.setCodTipoLinea(paramValidarDegradacion.getCodTipoLinea());
    bodyRequest.setIdProductoServicio(paramValidarDegradacion
        .getIdProductoServicio());
    bodyRequest.setIdCategoria(paramValidarDegradacion.getIdCategoria());
    bodyRequest.setTmcode(paramValidarDegradacion.getTmcode());
    bodyRequest.setflagPivot(paramValidarDegradacion.getFlagPivot());
    bodyRequest.setAdmin(paramValidarDegradacion.getAdmin());

    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);
    // String idTransaccion =
    // datosSession.findElement(Constantes.SES_ID_TRANSACCION).getText();
    String idSesion = datosSession.findElement(
        Constantes.SES_ID_TRANSACCION_UNICO).getText();

    bodyRequest.setIdSesion(idSesion);
    // bodyRequest.setIdTransaccion(idTransaccion);
    log.info(mensajeLog + "2.1 bodyRequestDegradacion :");
    log.info(bodyRequest);
    llenarHeaderRequestDataPower(webAppAccess, headerRequestBean,
        Constantes.HEADER_MODULO_COMPRAS_Y_PAGOS,
        Constantes.HEADER_OPERACION_VALIDAR_DEGRADACION);
    headerRequest.setHeaderRequestBean(headerRequestBean);
    messageRequestBase.setHeaderRequest(headerRequest);
    messageRequestBase.setBodyRequest(bodyRequest);
    messageRequest.setMessageRequestBase(messageRequestBase);
    String input = mapper.writeValueAsString(messageRequest);
    log.info(mensajeLog + "3 Antes de la Conexion");
    result = connRest.connectRest(url, input,
        Constantes.HEADER_OPERACION_VALIDAR_DEGRADACION, webAppAccess);
    log.info(mensajeLog + "4 resultResponse :" + result);
    return result;
  }

  // fin degradacion

  // saldo

  public IXml obtenerSaldo(WebAppAccess webAppAccess, String requestJson)
      throws IOException, NamingException {
    String mensajeLog = Utilitarios.obtenerMensajeLog(webAppAccess,
        Constantes.HEADER_OPERACION_OBTENER_SALDO);
    log.info(mensajeLog + "1 Inicio "
        + Constantes.HEADER_OPERACION_OBTENER_SALDO);
    String urlObtenerSaldo = VariablesWas.getURLObtenerSaldo();
    MessageRequestBase messageRequestBase = new MessageRequestBase();
    HeaderRequestBean headerRequestBean = new HeaderRequestBean();
    MessageRequest messageRequest = new MessageRequest();
    HeaderRequest headerRequest = new HeaderRequest();
    ConnectionRest connRest = new ConnectionRest();
    URL url = new URL(urlObtenerSaldo);
    ParamObtenerSaldo paramObtenerSaldo = new ParamObtenerSaldo();
    IXml result = null;
    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);

    log.info(mensajeLog + "2 requestJson :" + requestJson);
    BodyRequest bodyRequest = new BodyRequest();
    paramObtenerSaldo = mapper.readValue(requestJson, ParamObtenerSaldo.class);

    bodyRequest.setTipoLinea(paramObtenerSaldo.getTipoLinea());
    bodyRequest.setNumLinea(paramObtenerSaldo.getNumLinea());
    bodyRequest.setflagPivot(utils.getSafelySessionVariableItem(datosSession,
        Constantes.QUERY_PIVOT_LINETYPE));

    String idTransaccion = datosSession.findElement(
        Constantes.SES_ID_TRANSACCION).getText();
    String idSesion = datosSession.findElement(
        Constantes.SES_ID_TRANSACCION_UNICO).getText();

    bodyRequest.setIdSesion(idSesion);
    bodyRequest.setIdTransaccion(idTransaccion);
    log.info(mensajeLog + "2.1 bodyRequestObtenerSaldo :");
    log.info(bodyRequest);
    llenarHeaderRequestDataPower(webAppAccess, headerRequestBean,
        Constantes.HEADER_MODULO_COMPRAS_Y_PAGOS,
        Constantes.HEADER_OPERACION_OBTENER_SALDO);
    headerRequest.setHeaderRequestBean(headerRequestBean);
    messageRequestBase.setHeaderRequest(headerRequest);
    messageRequestBase.setBodyRequest(bodyRequest);
    messageRequest.setMessageRequestBase(messageRequestBase);
    String input = mapper.writeValueAsString(messageRequest);
    log.info(mensajeLog + "3 Antes de la Conexion");
    result = connRest.connectRest(url, input,
        Constantes.HEADER_OPERACION_OBTENER_SALDO, webAppAccess);
    log.info(mensajeLog + "4 resultResponse :" + result);
    return result;
  }

  // fin saldo

  public IXml obtenerCategoria(WebAppAccess webAppAccess, String requestJson)
      throws IOException, NamingException {
    String mensajeLog = Utilitarios.obtenerMensajeLog(webAppAccess,
        Constantes.HEADER_OPERACION_OBTENER_CATEGORIA);
    log.info(mensajeLog + "1 Inicio "
        + Constantes.HEADER_OPERACION_OBTENER_CATEGORIA);
    String urlObtenerDatosLinea = VariablesWas.getURLObtenerCategorias();
    CrearRequestServicios crearRequestServicios = new CrearRequestServicios();
    MessageRequestBase messageRequestBase = new MessageRequestBase();
    HeaderRequestBean headerRequestBean = new HeaderRequestBean();
    MessageRequest messageRequest = new MessageRequest();
    HeaderRequest headerRequest = new HeaderRequest();
    ConnectionRest connRest = new ConnectionRest();
    URL url = new URL(urlObtenerDatosLinea);
    IXml result = null;

    log.info(mensajeLog + "2 requestJson :" + requestJson);
    BodyRequest bodyRequest = crearRequestServicios
        .bodyRequestCategoria(webAppAccess);
    llenarHeaderRequestDataPower(webAppAccess, headerRequestBean,
        Constantes.HEADER_MODULO_COMPRAS_Y_PAGOS,
        Constantes.HEADER_OPERACION_OBTENER_CATEGORIA);
    headerRequest.setHeaderRequestBean(headerRequestBean);
    messageRequestBase.setHeaderRequest(headerRequest);
    messageRequestBase.setBodyRequest(bodyRequest);
    messageRequest.setMessageRequestBase(messageRequestBase);
    String input = mapper.writeValueAsString(messageRequest);
    log.info(mensajeLog + "3 Antes de la Conexion");
    result = connRest.connectRest(url, input,
        Constantes.HEADER_OPERACION_OBTENER_CATEGORIA, webAppAccess);
    log.info(mensajeLog + "4 resultResponse :" + result);
    return result;
  }

  public IXml obtenerCategoriasXproducto(WebAppAccess webAppAccess,
      String requestJson) throws IOException, NamingException {
    String mensajeLog = Utilitarios.obtenerMensajeLog(webAppAccess,
        Constantes.HEADER_OPERACION_OBTENER_CATEGORIAS_X_PRODUCTO);
    log.info(mensajeLog + "1 Iniciando Obtenercategoriaxprod "
        + Constantes.HEADER_OPERACION_OBTENER_CATEGORIAS_X_PRODUCTO);
    String urlObtenerCategoriaxProd = VariablesWas
        .getURLObtenerCategoriasXproducto();
    CrearRequestServicios crearRequestServicios = new CrearRequestServicios();
    MessageRequestBase messageRequestBase = new MessageRequestBase();
    HeaderRequestBean headerRequestBean = new HeaderRequestBean();
    MessageRequest messageRequest = new MessageRequest();
    HeaderRequest headerRequest = new HeaderRequest();
    ConnectionRest connRest = new ConnectionRest();
    URL url = new URL(urlObtenerCategoriaxProd);
    IXml result = null;
    log.info(mensajeLog + "2...2 requestJson Obtenercategoriaxprod :"
        + requestJson);
    BodyRequest bodyRequest = crearRequestServicios
        .bodyRequestCategoriasXproducto(webAppAccess, requestJson);
    log.info(mensajeLog + "2.1 requestJson Obtenercategoriaxprod :");
    llenarHeaderRequestDataPower(webAppAccess, headerRequestBean,
        Constantes.HEADER_MODULO_COMPRAS_Y_PAGOS,
        Constantes.HEADER_OPERACION_OBTENER_CATEGORIAS_X_PRODUCTO);
    headerRequest.setHeaderRequestBean(headerRequestBean);
    messageRequestBase.setHeaderRequest(headerRequest);
    messageRequestBase.setBodyRequest(bodyRequest);
    messageRequest.setMessageRequestBase(messageRequestBase);
    log.info(mensajeLog + "2.6 requestJson Obtenercategoriaxprod :");
    String input = mapper.writeValueAsString(messageRequest);
    log.info(mensajeLog + "2.7 requestJson Obtenercategoriaxprod :");
    log.info(mensajeLog + "3 Antes de la Conexion Obtenercategoriaxprod");
    result = connRest
        .connectRest(url, input,
            Constantes.HEADER_OPERACION_OBTENER_CATEGORIAS_X_PRODUCTO,
            webAppAccess);
    log.info(mensajeLog + "4 resultResponse  Obtenercategoriaxprod:" + result);
    return result;

  }

  public IXml obtenerOfertasxCategoria(WebAppAccess webAppAccess,
      String requestJson) throws IOException, NamingException {
    String mensajeLog = Utilitarios.obtenerMensajeLog(webAppAccess,
        Constantes.HEADER_OPERACION_OBTENER_OFERTA_X_CATEGORIA);
    log.info(mensajeLog + "1 Inicio "
        + Constantes.HEADER_OPERACION_OBTENER_OFERTA_X_CATEGORIA);
    String urlObtenerProductos = VariablesWas
        .getURLObtenerProductosxCategoria();
    CrearRequestServicios crearRequestServicios = new CrearRequestServicios();
    MessageRequestBase messageRequestBase = new MessageRequestBase();
    ParamComprasyPagos paramComprasyPagos = new ParamComprasyPagos();
    HeaderRequestBean headerRequestBean = new HeaderRequestBean();
    MessageRequest messageRequest = new MessageRequest();
    HeaderRequest headerRequest = new HeaderRequest();
    URL url = new URL(urlObtenerProductos);
    ConnectionRest connRest = new ConnectionRest();
    IXml result = null;
    log.info(mensajeLog + "2 requestJson :" + requestJson);
    try {
      paramComprasyPagos = mapper.readValue(requestJson,
          ParamComprasyPagos.class);

    } catch (Exception e) {
      log.error(mensajeLog + "error mapeo parï¿½metros: ", e);
    }
    BodyRequest bodyRequest = crearRequestServicios.bodyRequestProductos(
        webAppAccess, paramComprasyPagos);
    llenarHeaderRequestDataPower(webAppAccess, headerRequestBean,
        Constantes.HEADER_MODULO_COMPRAS_Y_PAGOS,
        Constantes.HEADER_OPERACION_OBTENER_OFERTA_X_CATEGORIA);
    headerRequest.setHeaderRequestBean(headerRequestBean);
    messageRequestBase.setHeaderRequest(headerRequest);
    messageRequestBase.setBodyRequest(bodyRequest);
    messageRequest.setMessageRequestBase(messageRequestBase);
    String input = mapper.writeValueAsString(messageRequest);
    log.info(mensajeLog + "3 Antes de la Conexion");
    result = connRest.connectRest(url, input,
        Constantes.HEADER_OPERACION_OBTENER_OFERTA_X_CATEGORIA, webAppAccess);
    log.info(mensajeLog + "4 resultResponse :" + result);
    return result;
  }

  public IXml obtenerMetodosdePago(WebAppAccess webAppAccess, String requestJson)
      throws IOException, NamingException {
    String mensajeLog = Utilitarios.obtenerMensajeLog(webAppAccess,
        Constantes.HEADER_OPERACION_OBTENER_METODO_PAGO);
    log.info(mensajeLog + "1 Inicio "
        + Constantes.HEADER_OPERACION_OBTENER_METODO_PAGO);
    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);
    String urlObtenerMetodosPago = VariablesWas.getURLObtenerMediosPago();
    CrearRequestServicios crearRequestServicios = new CrearRequestServicios();
    MessageRequestBase messageRequestBase = new MessageRequestBase();
    ParamComprasyPagos paramComprasyPagos = new ParamComprasyPagos();
    HeaderRequestBean headerRequestBean = new HeaderRequestBean();
    HeaderRequest headerRequest = new HeaderRequest();
    MessageRequest messageRequest = new MessageRequest();
    ConnectionRest connRest = new ConnectionRest();
    URL url = new URL(urlObtenerMetodosPago);
    IXml result = null;
    log.info(mensajeLog + "2 requestJson :" + requestJson);
    try {
      paramComprasyPagos = mapper.readValue(requestJson,
          ParamComprasyPagos.class);

    } catch (Exception e) {
      log.error(mensajeLog + "error mapeo parï¿½metros: ", e);
    }
    BodyRequest bodyRequest = crearRequestServicios.bodyRequestMetodosPago(
        webAppAccess, paramComprasyPagos);
    llenarHeaderRequestDataPower(webAppAccess, headerRequestBean,
        Constantes.HEADER_MODULO_COMPRAS_Y_PAGOS,
        Constantes.HEADER_OPERACION_OBTENER_METODO_PAGO);
    headerRequest.setHeaderRequestBean(headerRequestBean);
    messageRequestBase.setHeaderRequest(headerRequest);

    log.info("LEA 2.1 - Valores de Session: "
        + utils.getSafelySessionVariableItem(datosSession,
            Constantes.QUERY_PIVOT_LINETYPE));
    bodyRequest.setflagPivot(utils.getSafelySessionVariableItem(datosSession,
        Constantes.QUERY_PIVOT_LINETYPE));
    log.info("LEA 2.2 - BodyRequest:" + bodyRequest);

    messageRequestBase.setBodyRequest(bodyRequest);
    messageRequest.setMessageRequestBase(messageRequestBase);
    String input = mapper.writeValueAsString(messageRequest);

    log.info(mensajeLog + "3 Antes de la Conexion");
    log.info("Valores de Input FBJ: " + input);
    result = connRest.connectRest(url, input,
        Constantes.HEADER_OPERACION_OBTENER_METODO_PAGO, webAppAccess);
    log.info(mensajeLog + "4 resultResponse :" + result);
    return result;
  }

  public IXml pagarProductoCompra(WebAppAccess webAppAccess, String requestJson)
      throws IOException, NamingException {
    String mensajeLog = Utilitarios.obtenerMensajeLog(webAppAccess,
        Constantes.HEADER_OPERACION_PAGAR_COMPRA);
    log.info(mensajeLog + "1 Inicio "
        + Constantes.HEADER_OPERACION_PAGAR_COMPRA);
    String urlPagarProducto = VariablesWas.getURLPagarProductoCompra();
    CrearRequestServicios crearRequestServicios = new CrearRequestServicios();
    MessageRequestBase messageRequestBase = new MessageRequestBase();
    ParamComprasyPagos paraComprasyPagos = new ParamComprasyPagos();
    HeaderRequestBean headerRequestBean = new HeaderRequestBean();
    MessageRequest messageRequest = new MessageRequest();
    HeaderRequest headerRequest = new HeaderRequest();
    ConnectionRest connRest = new ConnectionRest();
    URL url = new URL(urlPagarProducto);
    IXml result = null;
    log.info(mensajeLog + "2 requestJson :" + requestJson);
    try {
      paraComprasyPagos = mapper.readValue(requestJson,
          ParamComprasyPagos.class);

    } catch (Exception e) {
      log.error(mensajeLog + "error mapeo parï¿½metros: ", e);
    }

    try {
      IXml datosSession = webAppAccess.getVariables().getXml(
          Constantes.VAR_DATOS_SESION);
      datosSession.findElement(Constantes.SES_CANAL).setText(
          paraComprasyPagos.getCanalTemporal());
    } catch (Exception e) {
      log.error("excepcion", e);
    }

    BodyIdentificadorUsuario bodyUsuario = crearRequestServicios
        .requestIdentificadorUsuario(webAppAccess);
    BodyRequest bodyRequest1 = crearRequestServicios
        .bodyRequestBaseAlterno(webAppAccess);
    BodyRequest bodyRequest = crearRequestServicios.bodyPagarProducto(
        webAppAccess, bodyRequest1, paraComprasyPagos);
    llenarHeaderRequestDataPower(webAppAccess, headerRequestBean,
        Constantes.HEADER_MODULO_COMPRAS_Y_PAGOS,
        Constantes.HEADER_OPERACION_PAGAR_COMPRA);
    bodyRequest.setBodyIdentificadorUsuario(bodyUsuario);
    headerRequest.setHeaderRequestBean(headerRequestBean);
    messageRequestBase.setHeaderRequest(headerRequest);
    messageRequestBase.setBodyRequest(bodyRequest);
    messageRequest.setMessageRequestBase(messageRequestBase);
    log.info(mensajeLog + "3 Antes de la Conexion");
    String input = mapper.writeValueAsString(messageRequest);
    result = connRest.connectRest(url, input,
        Constantes.HEADER_OPERACION_PAGAR_COMPRA, webAppAccess);
    log.info(mensajeLog + "4 resultResponse :" + result);

    decryptPincode(mensajeLog, result, paraComprasyPagos.getCodigoCategoria(),
        webAppAccess);

    return result;
  }

  public IXml regInicioTransaccionPagoTC(WebAppAccess webAppAccess,
      String requestJson) throws IOException, NamingException {
    String mensajeLog = Utilitarios.obtenerMensajeLog(webAppAccess,
        Constantes.HEADER_OPERACION_REG_INICIO_TRANSACCION);
    log.info(mensajeLog + "1 Inicio "
        + Constantes.HEADER_OPERACION_REG_INICIO_TRANSACCION);
    String urlInicioTransaccion = VariablesWas.getURLInicioTransaccionTCTD();
    CrearRequestServicios crearRequestServicios = new CrearRequestServicios();
    ParamComprasyPagos paramComprasyPagos = new ParamComprasyPagos();
    MessageRequestBase messageRequestBase = new MessageRequestBase();
    HeaderRequestBean headerRequestBean = new HeaderRequestBean();
    BodyListaRecibos bodyRecibos = new BodyListaRecibos();
    MessageRequest messageRequest = new MessageRequest();
    HeaderRequest headerRequest = new HeaderRequest();
    ConnectionRest connRest = new ConnectionRest();
    URL url = new URL(urlInicioTransaccion);
    IXml result = null;
    log.info(mensajeLog + "2 requestJson :" + requestJson);
    try {
      paramComprasyPagos = mapper.readValue(requestJson,
          ParamComprasyPagos.class);
    } catch (Exception e) {
      log.error(mensajeLog + "error mapeo parï¿½metros: ", e);
    }

    try {
      BodyIdentificadorUsuario bodyUsuario = crearRequestServicios
          .requestIdentificadorUsuario(webAppAccess);
      BodyRequest bodyRequest1 = crearRequestServicios
          .bodyRequestBaseAlterno(webAppAccess);
      BodyRequest bodyRequest = crearRequestServicios.bodyRegistrarPago(
          webAppAccess, bodyRequest1, paramComprasyPagos);
      llenarHeaderRequestDataPower(webAppAccess, headerRequestBean,
          Constantes.HEADER_MODULO_COMPRAS_Y_PAGOS,
          Constantes.HEADER_OPERACION_REG_INICIO_TRANSACCION);
      bodyRequest.setBodyIdentificadorUsuario(bodyUsuario);
      bodyRequest.setBodyListaRecibos(bodyRecibos);
      headerRequest.setHeaderRequestBean(headerRequestBean);
      messageRequestBase.setHeaderRequest(headerRequest);
      messageRequestBase.setBodyRequest(bodyRequest);
      messageRequest.setMessageRequestBase(messageRequestBase);
    } catch (Exception e) {
      log.error(mensajeLog + "Error al setear parametros: ", e);
    }
    String input = mapper.writeValueAsString(messageRequest);
    log.info(mensajeLog + "3 Antes de la Conexion");
    result = connRest.connectRest(url, input,
        Constantes.HEADER_OPERACION_REG_INICIO_TRANSACCION, webAppAccess);
    log.info(mensajeLog + "4 resultResponse :" + result);
    try {
      final String bodyXPathExp = String.format("%s/%s",
          Constantes.MESSAGE_RESPONSE, Constantes.MESSAGE_BODY);
      final IXml resultBody = result.findElement(bodyXPathExp);
      log.info(mensajeLog + " 5 result body: " + resultBody);
      final String idRespuesta = resultBody.findElement(
          String.format("%s/%s", Constantes.RESPONSE_BODY_DEFAULT,
              Constantes.RESPONSE_ID_RESPUESTA)).getText();
      log.info("id respuesta registrar pago: " + idRespuesta);

    } catch (Exception e) {
      log.error("Error datos sesion registrar pago -> ", e);
    }
    return result;
  }

  public IXml regFinTransaccionPagoTC(WebAppAccess webAppAccess,
      String requestJson) throws IOException, NamingException {
    String mensajeLog = Utilitarios.obtenerMensajeLog(webAppAccess,
        Constantes.HEADER_OPERACION_REG_FIN_TRANSACCION);
    log.info(mensajeLog + "1 Inicio "
        + Constantes.HEADER_OPERACION_REG_FIN_TRANSACCION);
    String urlFinTransaccion = VariablesWas.getURLFinTransaccionTCTD();
    CrearRequestServicios crearRequestServicios = new CrearRequestServicios();
    MessageRequestBase messageRequestBase = new MessageRequestBase();
    ParamComprasyPagos paramComprasyPagos = new ParamComprasyPagos();
    HeaderRequestBean headerRequestBean = new HeaderRequestBean();
    MessageRequest messageRequest = new MessageRequest();
    HeaderRequest headerRequest = new HeaderRequest();
    ConnectionRest connRest = new ConnectionRest();
    URL url = new URL(urlFinTransaccion);
    IXml result = null;
    log.info(mensajeLog + "2 requestJson :" + requestJson);
    try {
      paramComprasyPagos = mapper.readValue(requestJson,
          ParamComprasyPagos.class);

    } catch (Exception e) {
      log.error("error mapeo parï¿½metros: ", e);
    }

    try {
      IXml datosSession = webAppAccess.getVariables().getXml(
          Constantes.VAR_DATOS_SESION);
      datosSession.findElement(Constantes.SES_CANAL).setText(
          paramComprasyPagos.getCanalTemporal());
    } catch (Exception e) {
      log.error("excepcion", e);
    }

    BodyIdentificadorUsuario bodyUsuario = crearRequestServicios
        .requestIdentificadorUsuario(webAppAccess);
    BodyNotificaciones bodyNotificaciones = crearRequestServicios
        .requestNotificaciones(paramComprasyPagos);
    BodyRequest bodyRequest = crearRequestServicios.bodyPagarDocumento(
        webAppAccess, paramComprasyPagos);
    llenarHeaderRequestDataPower(webAppAccess, headerRequestBean,
        Constantes.HEADER_MODULO_COMPRAS_Y_PAGOS,
        Constantes.HEADER_OPERACION_REG_FIN_TRANSACCION);
    bodyRequest.setBodyNotificaciones(bodyNotificaciones);
    bodyRequest.setBodyIdentificadorUsuario(bodyUsuario);
    headerRequest.setHeaderRequestBean(headerRequestBean);
    messageRequestBase.setHeaderRequest(headerRequest);
    messageRequestBase.setBodyRequest(bodyRequest);
    messageRequest.setMessageRequestBase(messageRequestBase);
    String input = mapper.writeValueAsString(messageRequest);
    log.info(mensajeLog + "3 Antes de la Conexion");
    result = connRest.connectRest(url, input,
        Constantes.HEADER_OPERACION_REG_FIN_TRANSACCION, webAppAccess);

    log.info(mensajeLog + "4 resultResponse :" + result);

    decryptPincode(mensajeLog, result, paramComprasyPagos.getCodigoCategoria(),
        webAppAccess);
    return result;
  }

  public IXml registrarRecargaTC(WebAppAccess webAppAccess, String requestJson)
      throws IOException, NamingException {
    String mensajeLog = Utilitarios.obtenerMensajeLog(webAppAccess,
        Constantes.HEADER_OPERACION_REG_RECARGA_TC);
    log.info(mensajeLog + "1 Inicio "
        + Constantes.HEADER_OPERACION_REG_RECARGA_TC);
    String urlInicioTransaccion = VariablesWas.getURLRegistraRecargaTC();
    CrearRequestServicios crearRequestServicios = new CrearRequestServicios();
    ParamComprasyPagos paramComprasyPagos = new ParamComprasyPagos();
    MessageRequestBase messageRequestBase = new MessageRequestBase();
    HeaderRequestBean headerRequestBean = new HeaderRequestBean();
    BodyListaRecibos bodyRecibos = new BodyListaRecibos();
    MessageRequest messageRequest = new MessageRequest();
    HeaderRequest headerRequest = new HeaderRequest();
    ConnectionRest connRest = new ConnectionRest();
    URL url = new URL(urlInicioTransaccion);
    IXml result = null;
    log.info(mensajeLog + "2 requestJson :" + requestJson);
    try {
      paramComprasyPagos = mapper.readValue(requestJson,
          ParamComprasyPagos.class);
    } catch (Exception e) {
      log.error(mensajeLog + "error mapeo parï¿½metros: ", e);
    }

    try {
      BodyIdentificadorUsuario bodyUsuario = crearRequestServicios
          .requestIdentificadorUsuario(webAppAccess);
      BodyRequest bodyRequest1 = crearRequestServicios
          .bodyRequestBaseAlterno(webAppAccess);
      BodyRequest bodyRequest = crearRequestServicios.bodyRegistrarRecargaTC(
          webAppAccess, bodyRequest1, paramComprasyPagos);
      llenarHeaderRequestDataPower(webAppAccess, headerRequestBean,
          Constantes.HEADER_MODULO_COMPRAS_Y_PAGOS,
          Constantes.HEADER_OPERACION_REG_RECARGA_TC);
      bodyRequest.setBodyIdentificadorUsuario(bodyUsuario);
      bodyRequest.setBodyListaRecibos(bodyRecibos);
      headerRequest.setHeaderRequestBean(headerRequestBean);
      messageRequestBase.setHeaderRequest(headerRequest);
      messageRequestBase.setBodyRequest(bodyRequest);
      messageRequest.setMessageRequestBase(messageRequestBase);
    } catch (Exception e) {
      log.error(mensajeLog + "Error al setear parametros: ", e);
    }
    String input = mapper.writeValueAsString(messageRequest);
    log.info(mensajeLog + "3 Antes de la Conexion");
    result = connRest.connectRest(url, input,
        Constantes.HEADER_OPERACION_REG_RECARGA_TC, webAppAccess);
    log.info(mensajeLog + "4 resultResponse :" + result);
    try {
      final String bodyXPathExp = String.format("%s/%s",
          Constantes.MESSAGE_RESPONSE, Constantes.MESSAGE_BODY);
      final IXml resultBody = result.findElement(bodyXPathExp);
      log.info(mensajeLog + " 5 result body: " + resultBody);
      final String idRespuesta = resultBody.findElement(
          String.format("%s/%s", Constantes.RESPONSE_BODY_DEFAULT,
              Constantes.RESPONSE_ID_RESPUESTA)).getText();
      log.info("id respuesta registrar pago: " + idRespuesta);

    } catch (Exception e) {
      log.error("Error datos sesion registrar pago -> ", e);
    }
    return result;
  }

  public IXml finalizarRecargaTC(WebAppAccess webAppAccess, String requestJson)
      throws IOException, NamingException {
    String mensajeLog = Utilitarios.obtenerMensajeLog(webAppAccess,
        Constantes.HEADER_OPERACION_FIN_RECARGA_TC);
    log.info(mensajeLog + "1 Inicio "
        + Constantes.HEADER_OPERACION_FIN_RECARGA_TC);
    String urlFinTransaccion = VariablesWas.getURLfinalizarRecargaTC();
    CrearRequestServicios crearRequestServicios = new CrearRequestServicios();
    MessageRequestBase messageRequestBase = new MessageRequestBase();
    ParamComprasyPagos paramComprasyPagos = new ParamComprasyPagos();
    HeaderRequestBean headerRequestBean = new HeaderRequestBean();
    MessageRequest messageRequest = new MessageRequest();
    HeaderRequest headerRequest = new HeaderRequest();
    ConnectionRest connRest = new ConnectionRest();
    URL url = new URL(urlFinTransaccion);
    IXml result = null;
    log.info(mensajeLog + "2 requestJson :" + requestJson);
    try {
      paramComprasyPagos = mapper.readValue(requestJson,
          ParamComprasyPagos.class);

    } catch (Exception e) {
      log.error("error mapeo parï¿½metros: ", e);
    }

    try {
      IXml datosSession = webAppAccess.getVariables().getXml(
          Constantes.VAR_DATOS_SESION);
      datosSession.findElement(Constantes.SES_CANAL).setText(
          paramComprasyPagos.getCanalTemporal());
    } catch (Exception e) {
      log.error("excepcion", e);
    }

    BodyIdentificadorUsuario bodyUsuario = crearRequestServicios
        .requestIdentificadorUsuario(webAppAccess);
    BodyNotificaciones bodyNotificaciones = crearRequestServicios
        .requestNotificaciones(paramComprasyPagos);
    BodyRequest bodyRequest = crearRequestServicios.bodyFinalizarRecargaTC(
        webAppAccess, paramComprasyPagos);
    llenarHeaderRequestDataPower(webAppAccess, headerRequestBean,
        Constantes.HEADER_MODULO_COMPRAS_Y_PAGOS,
        Constantes.HEADER_OPERACION_FIN_RECARGA_TC);
    bodyRequest.setBodyNotificaciones(bodyNotificaciones);
    bodyRequest.setBodyIdentificadorUsuario(bodyUsuario);
    headerRequest.setHeaderRequestBean(headerRequestBean);
    messageRequestBase.setHeaderRequest(headerRequest);
    messageRequestBase.setBodyRequest(bodyRequest);
    messageRequest.setMessageRequestBase(messageRequestBase);
    String input = mapper.writeValueAsString(messageRequest);
    log.info(mensajeLog + "3 Antes de la Conexion");
    result = connRest.connectRest(url, input,
        Constantes.HEADER_OPERACION_FIN_RECARGA_TC, webAppAccess);

    log.info(mensajeLog + "4 resultResponse :" + result);

    decryptPincode(mensajeLog, result, paramComprasyPagos.getCodigoCategoria(),
        webAppAccess);
    return result;
  }

  public String decryptPincode(String mensajeLog, IXml result,
      String codigoCategoria, WebAppAccess webAppAccess) {
    String decrypted = Constantes.VALOR_VACIO;
    String prefixLog = Utilitarios.obtenerMensajeLogKeepIdTx(webAppAccess,
        Constantes.DECRYPT_PINCODE_OPERATION);
    try {
      if (codigoCategoria != null
          && !codigoCategoria.equals(Constantes.VALOR_VACIO)) {
        log.info(prefixLog + " Desencriptando pincode");
        IXml token = result.findElement(Constantes.MESSAGE_RESPONSE)
            .findElement(Constantes.MESSAGE_BODY)
            .findElement(Constantes.MESSAGE_PINCODE_ENCRIPTADO);
        if (token != null && !token.getText().equals(Constantes.VALOR_VACIO)) {
          PincodeKeys pincodeKeys = utils.getPincodeKeys(codigoCategoria,
              prefixLog);
          if (pincodeKeys != null) {
            log.info(prefixLog + " Desencriptacion de pincode AES");
            decrypted = Utilitarios.desencriptarAES128(token.getText(),
                pincodeKeys, prefixLog);
          } else {
            log.info(prefixLog
                + " Categoria "
                + codigoCategoria
                + " no tiene keys para desencriptar pincode.  No se intentará desencriptar");
          }
          if (decrypted != Constantes.VALOR_VACIO) {
            result
                .findElement(Constantes.MESSAGE_RESPONSE)
                .findElement(Constantes.MESSAGE_BODY)
                .addChildWithText(Constantes.MESSAGE_PINCODE_DESENCRIPTADO,
                    decrypted);
          }
        } else {
          log.info(prefixLog + " No hay pincode encriptado en response");
        }
        log.info(prefixLog + " Fin desencriptando pincode");

      } else {
        log.info(prefixLog
            + " Fin desencriptando cuando no hay codigoCategoria");
      }
      return decrypted;

    } catch (Exception e) {
      log.info(prefixLog + " Ocurrio error controlado desencriptando pin");
      log.error(e);
      return null;
    }
  }

  private String obtenerDesencriptado(IXml token, IXml keyToken) {
    String respuesta = token.getText();

    if (keyToken != null && !keyToken.getText().trim().isEmpty()) {
      String parsedLlave = keyToken.getText();
      String[] strings = parsedLlave
          .replace(Constantes.INICIO_ARRAY_STRING, Constantes.VALOR_VACIO)
          .replace(Constantes.FIN_ARRAY_STRING, Constantes.VALOR_VACIO)
          .split(Constantes.SEPARADOR_ARRAY_STRING);
      byte parsedLlaveByteArray[] = new byte[strings.length];
      for (int i = 0; i < parsedLlaveByteArray.length; i++) {
        parsedLlaveByteArray[i] = Byte.parseByte(strings[i]);
      }
      respuesta = Utilitarios.desencriptar(token.getText(),
          parsedLlaveByteArray);
    }
    return respuesta;
  }

  public IXml validarProductoCompra(WebAppAccess webAppAccess,
      String requestJson) throws IOException, NamingException {
    String mensajeLog = Utilitarios.obtenerMensajeLog(webAppAccess,
        Constantes.HEADER_OPERACION_VALIDAR_COMPRA);
    log.info(mensajeLog + "1 Inicio "
        + Constantes.HEADER_OPERACION_VALIDAR_COMPRA);
    String urlValidarCompra = VariablesWas.getURLValidarCompraRoaming();
    CrearRequestServicios crearRequestServicios = new CrearRequestServicios();
    ParamComprasyPagos paramComprasyPagos = new ParamComprasyPagos();
    MessageRequestBase messageRequestBase = new MessageRequestBase();
    HeaderRequestBean headerRequestBean = new HeaderRequestBean();
    MessageRequest messageRequest = new MessageRequest();
    HeaderRequest headerRequest = new HeaderRequest();
    ConnectionRest connRest = new ConnectionRest();
    URL url = new URL(urlValidarCompra);
    IXml result = null;

    log.info(mensajeLog + "2 requestJson :" + requestJson);
    try {
      paramComprasyPagos = mapper.readValue(requestJson,
          ParamComprasyPagos.class);

    } catch (Exception e) {
      log.error(mensajeLog + "error mapeo parametros: ", e);
    }
    BodyIdentificadorUsuario bodyUsuario = crearRequestServicios
        .requestIdentificadorUsuario(webAppAccess);
    BodyRequest bodyRequest1 = crearRequestServicios
        .bodyRequestBase(webAppAccess);
    BodyRequest bodyRequest = crearRequestServicios.bodyValidarProductoCompra(
        webAppAccess, bodyRequest1, paramComprasyPagos);
    llenarHeaderRequestDataPower(webAppAccess, headerRequestBean,
        Constantes.HEADER_MODULO_COMPRAS_Y_PAGOS,
        Constantes.HEADER_OPERACION_VALIDAR_COMPRA);
    bodyRequest.setBodyIdentificadorUsuario(bodyUsuario);
    headerRequest.setHeaderRequestBean(headerRequestBean);
    messageRequestBase.setHeaderRequest(headerRequest);
    messageRequestBase.setBodyRequest(bodyRequest);
    messageRequest.setMessageRequestBase(messageRequestBase);
    log.info(mensajeLog + "3 Antes de la Conexion");
    String input = mapper.writeValueAsString(messageRequest);
    result = connRest.connectRest(url, input,
        Constantes.HEADER_OPERACION_VALIDAR_COMPRA, webAppAccess);
    log.info(mensajeLog + "4 resultResponse :" + result);
    return result;
  }

  public static void llenarHeaderRequestDataPower(WebAppAccess webAppAccess,
      HeaderRequestBean headerRequestBean, String metodo, String operacion)
      throws IOException {
    InetAddress ip;
    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);
    String fechaActual = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ")
        .format(new Date());
    String idTransaccion = datosSession.findElement(
        Constantes.SES_ID_TRANSACCION).getText();
    log.info("1 idTransaccion :" + idTransaccion);
    headerRequestBean.setPid(idTransaccion);
    ip = InetAddress.getLocalHost();
    headerRequestBean.setCountry(Constantes.VALOR_COUNTRY);
    headerRequestBean.setLanguage(Constantes.VALOR_LANGUAGE);
    headerRequestBean.setConsumer("");
    headerRequestBean.setSystem(Constantes.VALOR_SYSTEM);
    headerRequestBean.setModulo(metodo);
    headerRequestBean.setUserId(Constantes.VALOR_USR);
    headerRequestBean.setDispositivo(Constantes.VALOR_DISPOSITIVO);
    headerRequestBean.setWsIp(ip.getHostAddress().toString());
    datosSession.findElement(Constantes.SES_WS_IP).setText(
        Constantes.VALOR_WSIP);
    headerRequestBean.setOperation(operacion);
    headerRequestBean.setTimestamp(fechaActual);
    headerRequestBean.setMsgType(Constantes.VALOR_MSG_REQUEST);
    headerRequestBean.setCanal(datosSession.findElement(Constantes.SES_CANAL)
        .getText());
  }

  public IXml enviarTokenxSMS(WebAppAccess webAppAccess, String requestJson)
      throws IOException, NamingException {
    String mensajeLog = Utilitarios.obtenerMensajeLog(webAppAccess,
        Constantes.HEADER_OPERACION_ENVIAR_TOKEN);
    log.info(mensajeLog + "1 Inicio "
        + Constantes.HEADER_OPERACION_ENVIAR_TOKEN);
    String urlEnviarToken = VariablesWas.getURLEnviarToken();
    CrearRequestServicios crearRequestServicios = new CrearRequestServicios();
    MessageRequestBase messageRequestBase = new MessageRequestBase();
    HeaderRequestBean headerRequestBean = new HeaderRequestBean();
    MessageRequest messageRequest = new MessageRequest();
    HeaderRequest headerRequest = new HeaderRequest();
    ConnectionRest connRest = new ConnectionRest();
    BodyRequest bodyRequest = new BodyRequest();
    URL url = new URL(urlEnviarToken);
    IXml result = null;

    log.info(mensajeLog + "2 : RequestJson  : " + requestJson);
    bodyRequest = crearRequestServicios.bodyEnviarValidarToken(webAppAccess,
        requestJson, bodyRequest, Constantes.TOKEN_SMS_ENVIAR);
    llenarHeaderRequestDataPower(webAppAccess, headerRequestBean,
        Constantes.HEADER_MODULO_COMPRAS_Y_PAGOS,
        Constantes.HEADER_OPERACION_ENVIAR_TOKEN);
    headerRequest.setHeaderRequestBean(headerRequestBean);
    messageRequestBase.setHeaderRequest(headerRequest);
    messageRequestBase.setBodyRequest(bodyRequest);
    messageRequest.setMessageRequestBase(messageRequestBase);
    String input = mapper.writeValueAsString(messageRequest);
    log.info(mensajeLog + "3 Antes de la Conexion");
    result = connRest.connectRest(url, input,
        Constantes.HEADER_OPERACION_ENVIAR_TOKEN, webAppAccess);
    log.info(mensajeLog + "4 resultResponse :" + result);
    return result;
  }

  public IXml validarTokenIngresado(WebAppAccess webAppAccess,
      String requestJson) throws IOException, NamingException {
    String mensajeLog = Utilitarios.obtenerMensajeLog(webAppAccess,
        Constantes.HEADER_OPERACION_VALIDAR_TOKEN);
    log.info(mensajeLog + "1 Inicio "
        + Constantes.HEADER_OPERACION_VALIDAR_TOKEN);
    String urlValidarToken = VariablesWas.getURLValidarToken();
    CrearRequestServicios crearRequestServicios = new CrearRequestServicios();
    MessageRequestBase messageRequestBase = new MessageRequestBase();
    HeaderRequestBean headerRequestBean = new HeaderRequestBean();
    MessageRequest messageRequest = new MessageRequest();
    HeaderRequest headerRequest = new HeaderRequest();
    ConnectionRest connRest = new ConnectionRest();
    BodyRequest bodyRequest = new BodyRequest();
    URL url = new URL(urlValidarToken);
    IXml result = null;

    log.info(mensajeLog + "2 : RequestJson  : " + requestJson);
    bodyRequest = crearRequestServicios.bodyEnviarValidarToken(webAppAccess,
        requestJson, bodyRequest, Constantes.TOKEN_SMS_VALIDAR);
    llenarHeaderRequestDataPower(webAppAccess, headerRequestBean,
        Constantes.HEADER_MODULO_COMPRAS_Y_PAGOS,
        Constantes.HEADER_OPERACION_VALIDAR_TOKEN);
    headerRequest.setHeaderRequestBean(headerRequestBean);
    messageRequestBase.setHeaderRequest(headerRequest);
    messageRequestBase.setBodyRequest(bodyRequest);
    messageRequest.setMessageRequestBase(messageRequestBase);
    String input = mapper.writeValueAsString(messageRequest);
    log.info(mensajeLog + "3 Antes de la Conexion");
    result = connRest.connectRest(url, input,
        Constantes.HEADER_OPERACION_VALIDAR_TOKEN, webAppAccess);
    log.info(mensajeLog + "4 resultResponse :" + result);
    return result;
  }

  public IXml validarUsuarioLDAP(WebAppAccess webAppAccess, String requestJson)
      throws IOException, NamingException {
    log.info("1 : Inicio metodo validarUsuarioLDAP");
    String urlValidarLDAP = VariablesWas.getURLValidarLDAP();
    URL url = new URL(urlValidarLDAP);
    CrearRequestServicios crearRequestServicios = new CrearRequestServicios();
    AutenticacionMiClaro autenticacionMiClaro = new AutenticacionMiClaro();
    ConnectionRest connRest = new ConnectionRest();
    IXml result = null;
    int tipoRequest = 1;

    MessageRequest messageRequest = new MessageRequest();
    MessageRequestBase messageRequestBase = new MessageRequestBase();
    HeaderRequest headerRequest = new HeaderRequest();
    HeaderRequestBean headerRequestBean = new HeaderRequestBean();

    log.info("2 : RequestJson  : " + requestJson);

    BodyRequest bodyRequest = crearRequestServicios.bodyValidacionesLDAP(
        webAppAccess, requestJson, tipoRequest);

    llenarHeaderRequestDataPower(webAppAccess, headerRequestBean,
        Constantes.HEADER_MODULO_COMPRAS_Y_PAGOS,
        Constantes.HEADER_OPERACION_VALIDAR_LDAP);

    headerRequest.setHeaderRequestBean(headerRequestBean);
    messageRequestBase.setHeaderRequest(headerRequest);
    messageRequestBase.setBodyRequest(bodyRequest);
    messageRequest.setMessageRequestBase(messageRequestBase);

    log.info("3 : Convertir objeto json a string json");
    String input = mapper.writeValueAsString(messageRequest);

    // log.info("3.1  input de envio  :" + input);

    result = connRest.connectRest(url, input,
        Constantes.HEADER_OPERACION_VALIDAR_LDAP, webAppAccess);

    autenticacionMiClaro.terminarAutenticacionMiClaro(webAppAccess, result,
        requestJson);

    return result;
  }

  public IXml mantenimientoFavoritos(WebAppAccess webAppAccess,
      String requestJson) throws IOException, NamingException {
    String mensajeLog = Utilitarios.obtenerMensajeLog(webAppAccess,
        Constantes.HEADER_OPERACION_MANTENIMIENTO_FAVORITOS);
    log.info(mensajeLog + "1 Inicio "
        + Constantes.HEADER_OPERACION_MANTENIMIENTO_FAVORITOS);
    // String urlObtenerProductos =
    // VariablesWas.getURLObtenerProductosxCategoria();
    String urlMantenimientoFavorito = VariablesWas
        .getURLMantenimientoFavoritos();
    CrearRequestServicios crearRequestServicios = new CrearRequestServicios();
    MessageRequestBase messageRequestBase = new MessageRequestBase();
    ParamComprasyPagos paramComprasyPagos = new ParamComprasyPagos();
    HeaderRequestBean headerRequestBean = new HeaderRequestBean();
    MessageRequest messageRequest = new MessageRequest();
    HeaderRequest headerRequest = new HeaderRequest();
    URL url = new URL(urlMantenimientoFavorito);
    ConnectionRest connRest = new ConnectionRest();
    IXml result = null;
    log.info(mensajeLog + "2 requestJson :" + requestJson);
    try {
      paramComprasyPagos = mapper.readValue(requestJson,
          ParamComprasyPagos.class);

    } catch (Exception e) {
      log.error(mensajeLog + "error mapeo parï¿½metros: ", e);
    }
    BodyRequest bodyRequest = crearRequestServicios.bodyRequestFavoritos(
        webAppAccess, paramComprasyPagos);
    llenarHeaderRequestDataPower(webAppAccess, headerRequestBean,
        Constantes.HEADER_MODULO_COMPRAS_Y_PAGOS,
        Constantes.HEADER_OPERACION_MANTENIMIENTO_FAVORITOS);
    headerRequest.setHeaderRequestBean(headerRequestBean);
    messageRequestBase.setHeaderRequest(headerRequest);
    messageRequestBase.setBodyRequest(bodyRequest);
    messageRequest.setMessageRequestBase(messageRequestBase);
    String input = mapper.writeValueAsString(messageRequest);
    log.info(mensajeLog + "3 Antes de la Conexion");
    result = connRest.connectRest(url, input,
        Constantes.HEADER_OPERACION_MANTENIMIENTO_FAVORITOS, webAppAccess);
    log.info(mensajeLog + "4 resultResponse :" + result);
    return result;
  }

  public IXml registrarLogSP(WebAppAccess webAppAccess, String requestJson)
      throws JsonParseException, JsonMappingException, IOException {

    ParamLogData logData = mapper.readValue(requestJson, ParamLogData.class);
    logSP.info("Entro  a : " + logData.getComentario());
    logSP.info("JSON Content: " + logData.getData());
    IXml result = null;

    return result;
  }

  public String queryPivot(WebAppAccess webAppAccess, String lineaSin51)
      throws IOException, NamingException {
    try {

      String tipoConsulta = VariablesWas.getCBIOTipoConsulta();
      String mensajeLog = Utilitarios.obtenerMensajeLog(webAppAccess,
          Constantes.HEADER_OPERACION_QUERY_PIVOT);
      log.info(mensajeLog + "1 Inicio "
          + Constantes.HEADER_OPERACION_QUERY_PIVOT);
      URL url = new URL(VariablesWas.getConstanteQueryPivotURL());
      MessageRequestBase messageRequestBase = new MessageRequestBase();
      HeaderRequestBean headerRequestBean = new HeaderRequestBean();
      MessageRequest messageRequest = new MessageRequest();
      HeaderRequest headerRequest = new HeaderRequest();

      BodyRequest bodyRequest = new BodyRequest();
      IXml result = null;
      log.info(mensajeLog + "2 linea:" + lineaSin51);
      log.info(mensajeLog + "2 tipo de consulta:" + tipoConsulta);
      Utilitarios.llenarHeaderRequestDataPowerAPP(webAppAccess,
          headerRequestBean, Constantes.HEADER_MODULO_PIVOT,
          Constantes.HEADER_OPERACION_QUERY_PIVOT_VALUE);
      ConsultarLineaCuentaRequest consultarLineaCuentaRequest = new ConsultarLineaCuentaRequest();
      // TODO add validation of parameters eg 51
      consultarLineaCuentaRequest.setTipoConsulta(tipoConsulta);
      consultarLineaCuentaRequest.setValorConsulta(lineaSin51);
      bodyRequest.setConsultarLineaCuentaRequest(consultarLineaCuentaRequest);

      headerRequest.setHeaderRequestBean(headerRequestBean);
      messageRequestBase.setHeaderRequest(headerRequest);
      messageRequestBase.setBodyRequest(bodyRequest);
      messageRequest.setMessageRequestBase(messageRequestBase);
      String input = mapper.writeValueAsString(messageRequest);
      log.info(mensajeLog + "3 Antes de la Conexion");

      result = utils.connectRest(url, input,
          Constantes.HEADER_OPERACION_QUERY_PIVOT, webAppAccess);
      log.info(mensajeLog + "4 resultResponse :" + result);
      String rptaConsulta = Constantes.VALOR_VACIO;
      try {
        rptaConsulta = result.findElement(Constantes.RESPONSE_MESSAGE_RESPONSE)
            .findElement(Constantes.RESPONSE_BODY)
            .findElement(Constantes.RESPONSE_CONSULTARLINEACUENTARESPONSE)
            .findElement(Constantes.RESPONSE_RPTACONSULTA).getText();
      } catch (Exception e) {
        log.error("Excepcion parseando response", e);
      }
      IXml datosSession = webAppAccess.getVariables().getXml(
          Constantes.VAR_DATOS_SESION);
      utils.setSafelySessionVariableItem(datosSession,
          Constantes.QUERY_PIVOT_LINETYPE, rptaConsulta);
      return rptaConsulta;
    } catch (Exception e) {
      log.error("Error general", e);
      return null;
    }
  }
}
