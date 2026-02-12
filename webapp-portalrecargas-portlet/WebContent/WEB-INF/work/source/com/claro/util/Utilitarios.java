package com.claro.util;

import java.io.IOException;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

import javax.crypto.spec.DESedeKeySpec;

import org.apache.log4j.Logger;

import com.bowstreet.appserver.utils.Base64;
import com.bowstreet.util.IXml;
import com.bowstreet.util.JSONUtil;
import com.bowstreet.webapp.WebAppAccess;
import com.claro.domain.BodyDefaultResponse;
import com.claro.domain.BodyResponse;
import com.claro.domain.BodyValueResponse;
import com.claro.domain.CryptRequestBean;
import com.claro.domain.HeaderDefaultResponse;
import com.claro.domain.HeaderRequestBean;
import com.claro.domain.HeaderStatusDefault;
import com.claro.domain.HeaderValueResponse;
import com.claro.domain.MessageResponse;
import com.claro.domain.VarArg;
import com.claro.services.ConsultasCompras;
import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Utilitarios implements Serializable {
  private static Utils utils = new Utils();

  /**
   * create for jllopez
   */
  private static final long serialVersionUID = 1L;
  private static final Logger log = Logger.getLogger(ConsultasCompras.class);
  private static final ObjectMapper mapper = new ObjectMapper();

  public static void llenarHeaderRequestDataPowerAPP(WebAppAccess webAppAccess,
      HeaderRequestBean headerRequestBean, String metodo, String operacion)
      throws IOException {

    VarArg varArg = new VarArg();
    String transactionID = "";
    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);
    String fechaActual = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ")
        .format(new Date());
    transactionID = UUID.randomUUID().toString();
    datosSession.findElement(Constantes.SES_ID_TRANSACCION).setText(
        transactionID);
    log.info("1 transactionID :" + transactionID);
    headerRequestBean.setPid(transactionID);
    headerRequestBean.setIdTransaccion(transactionID);
    headerRequestBean.setCountry(Constantes.VALOR_COUNTRY);
    headerRequestBean.setLanguage(Constantes.VALOR_LANGUAGE);
    headerRequestBean.setConsumer("");
    headerRequestBean.setSystem(Constantes.VALOR_SYSTEM);
    headerRequestBean.setModulo(metodo);
    headerRequestBean.setUserId(Constantes.VALOR_USR);
    headerRequestBean.setDispositivo(Constantes.VALOR_DISPOSITIVO);

    // LEA - Pivot One
    if (operacion.equals(Constantes.HEADER_OPERACION_QUERY_PIVOT_VALUE)) {
      headerRequestBean.setWsIp(Constantes.VALOR_WSIP_PIVOT);
    } else {
      headerRequestBean.setWsIp(Constantes.VALOR_WSIP);
    }

    datosSession.findElement(Constantes.SES_WS_IP).setText(
        Constantes.VALOR_WSIP);
    headerRequestBean.setOperation(operacion);
    headerRequestBean.setTimestamp(fechaActual);
    headerRequestBean.setMsgType(Constantes.VALOR_MSG_REQUEST);
    headerRequestBean.setCanal(datosSession.findElement(Constantes.SES_CANAL)
        .getText());
    // LEA - Pivot One
    if (operacion.equals(Constantes.HEADER_OPERACION_QUERY_PIVOT_VALUE)) {
      headerRequestBean.setVarArg(varArg);
    }
  }

  public static IXml setearResponseObtenerTipoCliente(
      WebAppAccess webAppAccess, IXml result, String idRespuestaDatosLinea,
      Utils utilitario) {
    log.info("1 inicio setearResponseObtenerTipoCliente");
    IXml resultResponse = null;
    MessageResponse messageResponse = new MessageResponse();
    BodyResponse bodyResponse = new BodyResponse();
    BodyDefaultResponse bodyDefaultResponse = new BodyDefaultResponse();
    BodyValueResponse bodyValueResponse = new BodyValueResponse();
    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);

    try {
      IXml xmlMsisdn = Utilitarios.obtenerBodyResponseIdentificarUsuario(
          webAppAccess, result);
      String msisdn = xmlMsisdn.findElement("msisdn").getText();
      String tipoCliente = utilitario.getSafelySessionVariableItem(
          datosSession, Constantes.SES_TIPO_CLIENTE);
      String tipoLinea = utilitario.getSafelySessionVariableItem(datosSession,
          Constantes.SES_TIPO_LINEA);
      String correoClaro = utilitario.getSafelySessionVariableItem(
          datosSession, Constantes.SES_EMAIL_CLARO);
      String plan = utilitario.getSafelySessionVariableItem(datosSession,
          Constantes.SES_PLAN);
      String codigoPlanComercial = utilitario.getSafelySessionVariableItem(
          datosSession, Constantes.SES_COD_PLAN_COMERCIAL);
      String codigoPlanTarifario = utilitario.getSafelySessionVariableItem(
          datosSession, Constantes.SES_COD_PLAN_TARIFARIO);

      if (isValid(correoClaro)) {
        bodyValueResponse.setEmailClaro(true);
      } else {
        bodyValueResponse.setEmailClaro(false);
      }

      bodyValueResponse.setCodigoTipoLinea(utilitario
          .getSafelySessionVariableItem(datosSession,
              Constantes.SES_CODIGO_TIPO_LINEA));
      log.info("CodigoTipoLinea - bodyValueResponse: "
          + bodyValueResponse.getCodigoTipoLinea());
      bodyValueResponse.setCodigoTipoPlan(utilitario
          .getSafelySessionVariableItem(datosSession,
              Constantes.SES_CODIGO_TIPO_PLAN));
      log.info("CodigoTipoPlan - bodyValueResponse: "
          + bodyValueResponse.getCodigoTipoPlan());

      bodyValueResponse.setMsisdn(msisdn);
      bodyValueResponse.setPlanRoaming(plan);
      bodyValueResponse.setTipoCliente(tipoCliente);
      bodyValueResponse.setTipoLinea(tipoLinea);
      bodyValueResponse.setIdRespuesta(Integer.parseInt(idRespuestaDatosLinea));
      bodyValueResponse.setCodigoPlanComercial(codigoPlanComercial);
      bodyValueResponse.setCodigoPlanTarifario(codigoPlanTarifario);
      bodyValueResponse.setCodigoBloqueo(utilitario
          .getSafelySessionVariableItem(datosSession,
              Constantes.SES_CODIGO_BLOQUEO));

      bodyValueResponse.setCsIdPub(utilitario.getSafelySessionVariableItem(
          datosSession, Constantes.SES_CSIDPUB));
      log.info("CsIdPub - bodyValueResponse: " + bodyValueResponse.getCsIdPub());

      bodyValueResponse.setMensaje(Constantes.VALOR_MENSAJE_EXITO);

      bodyValueResponse.setPivot(utilitario.getSafelySessionVariableItem(
          datosSession, Constantes.QUERY_PIVOT_LINETYPE));

      bodyDefaultResponse.setBodyValueResponse(bodyValueResponse);
      bodyResponse.setBodyDefaultResponse(bodyDefaultResponse);
      messageResponse.setBodyResponse(bodyResponse);

      String input = "";
      input = mapper.writeValueAsString(messageResponse);
      resultResponse = utilitario.convertJson2Xml(input);

    } catch (JsonGenerationException e) {
      e.printStackTrace();
    } catch (JsonMappingException e) {
      e.printStackTrace();
    } catch (IOException e) {
      e.printStackTrace();
    }
    return resultResponse;
  }

  public static IXml setearErrorGeneral(WebAppAccess webAppAccess,
      String operacion) {
    IXml result = null;
    String mensajeLog = Utilitarios.obtenerMensajeLog(webAppAccess, operacion);
    log.info(mensajeLog + "1 inicio setearErrorGeneral");
    MessageResponse messageResponse = new MessageResponse();
    BodyResponse bodyResponse = new BodyResponse();
    BodyDefaultResponse bodyDefaultResponse = new BodyDefaultResponse();
    BodyValueResponse bodyValueResponse = new BodyValueResponse();
    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);

    try {
      if (operacion.equalsIgnoreCase(Constantes.METODO_CAPCHA)) {
        bodyValueResponse.setIdRespuesta(Constantes.VALOR_ERROR_CAPCHA);
      } else {
        bodyValueResponse.setIdRespuesta(Constantes.VALOR_ERROR_GENERAL);
      }
      bodyValueResponse.setMensaje(operacion);
      bodyValueResponse.setIdTransaccional(datosSession.findElement(
          Constantes.SES_ID_TRANSACCION).getText());

      bodyDefaultResponse.setBodyValueResponse(bodyValueResponse);
      bodyResponse.setBodyDefaultResponse(bodyDefaultResponse);
      messageResponse.setBodyResponse(bodyResponse);

      String input = "";
      input = mapper.writeValueAsString(messageResponse);
      result = JSONUtil.json2Xml(input);
    } catch (JsonGenerationException e) {
      log.error("Error al generar JSON ", e);
    } catch (JsonMappingException e) {
      log.error("Error al generar JSON ", e);
    } catch (IOException e) {
      log.error("Error al generar error general ", e);
    }

    return result;
  }

  public static IXml setearErrorControladoIdentificarUsuario(
      WebAppAccess webAppAccess, IXml result) {
    log.info("1 inicio setearErrorControladoIdentificarUsuario");
    IXml xmlResult = null;
    MessageResponse messageResponse = new MessageResponse();
    BodyResponse bodyResponse = new BodyResponse();
    BodyDefaultResponse bodyDefaultResponse = new BodyDefaultResponse();
    BodyValueResponse bodyValueResponse = new BodyValueResponse();
    try {
      IXml xmlStatus = Utilitarios.obtenerBodyResponseStatus(webAppAccess,
          result);
      Integer idRespuesta = Integer.parseInt(xmlStatus.findElement(
          Constantes.RESPONSE_BODY_CODIGO_RESPUESTA).getText());
      String mensaje = xmlStatus.findElement("descripcionRespuesta").getText();
      bodyValueResponse.setMensaje(mensaje);
      bodyValueResponse.setIdRespuesta(idRespuesta);
      bodyDefaultResponse.setBodyValueResponse(bodyValueResponse);
      bodyResponse.setBodyDefaultResponse(bodyDefaultResponse);
      messageResponse.setBodyResponse(bodyResponse);
      String input = "";
      input = mapper.writeValueAsString(messageResponse);
      xmlResult = JSONUtil.json2Xml(input);
    } catch (JsonGenerationException e) {
      e.printStackTrace();
    } catch (JsonMappingException e) {
      e.printStackTrace();
    } catch (IOException e) {
      e.printStackTrace();
    }

    return xmlResult;
  }

  public static IXml setearErrorControladoOtrosMetodos(
      WebAppAccess webAppAccess, IXml result) {

    log.info("1 inicio setearErrorControladoOtrosMetodos");
    IXml xmlResult = null;
    MessageResponse messageResponse = new MessageResponse();
    BodyResponse bodyResponse = new BodyResponse();
    BodyDefaultResponse bodyDefaultResponse = new BodyDefaultResponse();
    BodyValueResponse bodyValueResponse = new BodyValueResponse();
    try {
      IXml xmlStatus = Utilitarios.obtenerBodyResponseDefault(webAppAccess,
          result);
      Integer idRespuesta = Integer.parseInt(xmlStatus.findElement(
          Constantes.RESPONSE_ID_RESPUESTA).getText());
      String mensaje = xmlStatus.findElement(Constantes.RESPONSE_MENSAJE)
          .getText();
      bodyValueResponse.setMensaje(mensaje);
      bodyValueResponse.setIdRespuesta(idRespuesta);
      bodyDefaultResponse.setBodyValueResponse(bodyValueResponse);
      bodyResponse.setBodyDefaultResponse(bodyDefaultResponse);
      messageResponse.setBodyResponse(bodyResponse);
      String input = "";
      input = mapper.writeValueAsString(messageResponse);
      xmlResult = JSONUtil.json2Xml(input);

    } catch (JsonGenerationException e) {
      e.printStackTrace();
    } catch (JsonMappingException e) {
      e.printStackTrace();
    } catch (IOException e) {
      e.printStackTrace();
    }

    return xmlResult;
  }

  public static IXml setearErrorControladoValidarUsuario(
      WebAppAccess webAppAccess, String idRespuesta, String mensajeRespuesta) {
    final String nombreMetodo = "setearErrorControladoValidarUsuario";
    log.info("1 inicio " + nombreMetodo);
    IXml xmlResult = null;
    MessageResponse messageResponse = new MessageResponse();
    BodyResponse bodyResponse = new BodyResponse();
    HeaderDefaultResponse headerDefaultResponse = new HeaderDefaultResponse();
    HeaderValueResponse headerValueResponse = new HeaderValueResponse();
    HeaderStatusDefault headerStatus = new HeaderStatusDefault();
    BodyDefaultResponse bodyDefaultResponse = new BodyDefaultResponse();
    BodyValueResponse bodyValueResponse = new BodyValueResponse();
    try {
      headerStatus.setType("0");
      headerValueResponse.setStatus(headerStatus);
      headerDefaultResponse.setHeaderValueResponse(headerValueResponse);
      bodyValueResponse.setMensaje(mensajeRespuesta);
      bodyValueResponse.setIdRespuesta(Integer.valueOf(idRespuesta));
      bodyDefaultResponse.setBodyValueResponse(bodyValueResponse);
      bodyResponse.setHeaderDefaultResponse(headerDefaultResponse);
      bodyResponse.setBodyDefaultResponse(bodyDefaultResponse);
      messageResponse.setBodyResponse(bodyResponse);
      String input = "";
      input = mapper.writeValueAsString(messageResponse);
      xmlResult = JSONUtil.json2Xml(input);

    } catch (JsonGenerationException e) {
      log.error("Error al generar JSON", e);
    } catch (JsonMappingException e) {
      log.error("Error al generar JSON", e);
    } catch (IOException e) {
      log.error("Error al generar JSON", e);
    }
    log.info("1 fin " + nombreMetodo);
    return xmlResult;
  }

  public static String obtenerMensajeLog(WebAppAccess webAppAccess,
      String operacion) {
    if (webAppAccess != null) {
      String mensajeLog = "";
      String idOperacion = "";
      String transactionID = "";
      String newIdSesion = "";
      IXml datosSession = webAppAccess.getVariables().getXml(
          Constantes.VAR_DATOS_SESION);
      String idTransaccion = datosSession.findElement(
          Constantes.SES_ID_TRANSACCION).getText();
      log.info("idTransaccion :" + idTransaccion);

      transactionID = UUID.randomUUID().toString();
      datosSession.findElement(Constantes.SES_ID_TRANSACCION).setText(
          transactionID);
      idOperacion = transactionID;

      String idSesion = utils.getSafelySessionVariableItem(datosSession,
          Constantes.SES_ID_TRANSACCION_UNICO);
      // idSesion=idSesion.equals(Constantes.VALOR_VACIO)?Constantes.FALTA_DEFINIR:idSesion;

      if (idSesion.equals(Constantes.VALOR_VACIO)) {
        log.info("idSesion Vacio - Autogenerar newIdSesion");
        newIdSesion = utils.startAndSaveSessionID(datosSession);
        if (newIdSesion.equals(Constantes.VALOR_VACIO)) {
          idSesion = Constantes.FALTA_DEFINIR;
        } else {
          idSesion = newIdSesion;
        }
      }

      String idSesionFragment = String.format("[idSesion: %s] ", idSesion);

      mensajeLog = "[" + operacion + " - " + idOperacion + "]";
      mensajeLog += idSesionFragment;
      return mensajeLog;
    } else {
      return Constantes.VALOR_VACIO;
    }
  }

  public static String obtenerMensajeLogKeepIdTx(WebAppAccess webAppAccess,
      String operacion) {
    try {
      if (webAppAccess != null) {
        String mensajeLog = "";
        String idOperacion = "";
        IXml datosSession = webAppAccess.getVariables().getXml(
            Constantes.VAR_DATOS_SESION);
        idOperacion = datosSession.findElement(Constantes.SES_ID_TRANSACCION)
            .getText();
        String idSesion = utils.getSafelySessionVariableItem(datosSession,
            Constantes.SES_ID_TRANSACCION_UNICO);
        idSesion = idSesion.equals(Constantes.VALOR_VACIO) ? Constantes.FALTA_DEFINIR
            : idSesion;
        String idSesionFragment = String.format("[idSesion: %s] ", idSesion);
        mensajeLog = "[" + operacion + " - " + idOperacion + "]";
        mensajeLog += idSesionFragment;
        return mensajeLog;
      } else {
        return Constantes.VALOR_VACIO;
      }
    } catch (Exception e) {
      log.error("Ocurrio error controlado obtenerMensajeLogKeepIdTx", e);
      return Constantes.VALOR_VACIO;
    }
  }

  public static Boolean llegoLimiteConsulta(WebAppAccess webAppAccess) {
    log.info("1 inicio obtenerIdSession");
    Boolean puedeConsultar = true;
    IXml datosContador = webAppAccess.getVariables().getXml(
        Constantes.VAR_CONTADOR_REQUEST);
    String idSessionTemp = datosContador.findElement(Constantes.SES_ID_SESSION)
        .getText();
    String idSession = webAppAccess.getHttpServletRequest().getSession()
        .getId();
    // webAppAccess.getHttpServletRequest().getSession().getId();
    log.info("22 idSessionTemp :" + idSessionTemp);
    log.info("2222 idSession :" + idSession);
    Integer contadorWas = 1;
    Integer contador = 0;

    if (!idSessionTemp.equalsIgnoreCase("") && !idSessionTemp.isEmpty()
        && idSessionTemp != null) {
      log.info("2 entra if  session != null");
      contador = Integer.parseInt(datosContador.findElement(
          Constantes.SES_NRO_INTENTOS).getText());
      log.info("2 contador :" + contador);
      String idContador = "";
      if (idSessionTemp.equalsIgnoreCase(idSession)) {
        log.info("2 entra if  id == id");
        if (contador <= contadorWas) {
          log.info("3 entra if  contador < contadorWas");
          contador = contador + 1;
          idContador = contador.toString();
          datosContador.findElement(Constantes.SES_NRO_INTENTOS).setText(
              idContador);
          datosContador.findElement(Constantes.SES_ID_SESSION).setText(
              idSession);
        } else {
          log.info("2 entra if  contador > contadorWas");
          puedeConsultar = false;
          webAppAccess.getHttpServletRequest().getSession().invalidate();
        }

      } else {
        log.info("2 entra if  id != id");
        puedeConsultar = false;
      }
    } else {
      String idContador = "";
      log.info("2 entra else  session == null");
      contador = contador + 1;
      idContador = contador.toString();
      datosContador.findElement(Constantes.SES_NRO_INTENTOS)
          .setText(idContador);
      datosContador.findElement(Constantes.SES_ID_SESSION).setText(idSession);
    }

    return puedeConsultar;
  }

  public static IXml obtenerBodyUltimaRecarga(WebAppAccess webAppAccess,
      IXml result) {
    IXml xmlRecarga = result.findElement(Constantes.RESPONSE_MESSAGE_RESPONSE)
        .findElement(Constantes.RESPONSE_BODY)
        .findElement(Constantes.RESPONSE_BODY_RECARGA_CURSOR).cloneElement();

    return xmlRecarga;
  }

  public static IXml obtenerBodyResponse(WebAppAccess webAppAccess, IXml result) {
    IXml resultBody = result.findElement(Constantes.RESPONSE_MESSAGE_RESPONSE)
        .findElement(Constantes.RESPONSE_BODY).cloneElement();
    return resultBody;
  }

  public static IXml obtenerBodyResponseDefault(WebAppAccess webAppAccess,
      IXml result) {

    IXml resultBody = result.findElement(Constantes.RESPONSE_MESSAGE_RESPONSE)
        .findElement(Constantes.RESPONSE_BODY)
        .findElement(Constantes.RESPONSE_BODY_DEFAULT).cloneElement();

    return resultBody;
  }

  public static String obtenerBodyResponseDefaultID(WebAppAccess webAppAccess,
      IXml result) {

    String resultBody = result
        .findElement(Constantes.RESPONSE_MESSAGE_RESPONSE)
        .findElement(Constantes.RESPONSE_BODY)
        .findElement(Constantes.RESPONSE_BODY_DEFAULT)
        .findElement(Constantes.RESPONSE_ID_RESPUESTA).getText();

    return resultBody;
  }

  public static IXml obtenerBodyResponse(IXml datosLinea) {
    return datosLinea.findElement(Constantes.RESPONSE_MESSAGE_RESPONSE)
        .findElement(Constantes.RESPONSE_BODY)
        .findElement(Constantes.RESPONSE_BODY_OBJET);
  }

  public static IXml obtenerBodyResponseIdentificarUsuario(
      WebAppAccess webAppAccess, IXml result) {

    IXml resultBody = result.findElement(Constantes.RESPONSE_MESSAGE_RESPONSE)
        .findElement(Constantes.RESPONSE_BODY)
        .findElement(Constantes.RESPONSE_OBTENER_TIPO_CLIENTE).cloneElement();

    return resultBody;
  }

  public static IXml obtenerBodyResponseStatus(WebAppAccess webAppAccess,
      IXml result) {

    IXml resultBody = result.findElement(Constantes.RESPONSE_MESSAGE_RESPONSE)
        .findElement(Constantes.RESPONSE_BODY)
        .findElement(Constantes.RESPONSE_RESPONSE_STATUS).cloneElement();

    return resultBody;
  }

  public static String obtenerResponseStatus(WebAppAccess webAppAccess,
      IXml result) {
    String resultStatus = "";

    resultStatus = result.findElement(Constantes.RESPONSE_MESSAGE_RESPONSE)
        .findElement(Constantes.RESPONSE_BODY)
        .findElement(Constantes.RESPONSE_RESPONSE_STATUS)
        .findElement(Constantes.RESPONSE_BODY_CODIGO_RESPUESTA).getText();

    return resultStatus;
  }

  public static String obtenerHeaderResponseStatus(WebAppAccess webAppAccess,
      IXml result) {
    String resultStatus = "";

    resultStatus = result.findElement(Constantes.RESPONSE_MESSAGE_RESPONSE)
        .findElement(Constantes.RESPONSE_HEADER)
        .findElement(Constantes.RESPONSE_HEADER_RESPONSE)
        .findElement(Constantes.RESPONSE_HEADER_STATUS)
        .findElement(Constantes.RESPONSE_TYPE).getText();

    return resultStatus;
  }

  // TODO: usar el metodo setXml para limpiar la sesion ya que el actual no
  // funciona
  public static void limpiarVariableSession(WebAppAccess webAppAccess) {
    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);
    IXml datosSessionTemp = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION_TEMP);
    datosSession = datosSessionTemp.cloneElement();
    log.info("Datos Session" + datosSession);
    // log.info(webAppAccess.getVariables().getXml(
    // Constantes.VAR_DATOS_SESION));
  }

  public static IXml obtenerBodyDatosDeLinea(WebAppAccess webAppAccess,
      IXml datosDeLinea) {
    IXml resultDatosDeLinea = null;
    resultDatosDeLinea = datosDeLinea
        .findElement(Constantes.RESPONSE_MESSAGE_RESPONSE)
        .findElement(Constantes.RESPONSE_BODY)
        .findElement(Constantes.RESPONSE_DATOS_LINEA).cloneElement();

    return resultDatosDeLinea;
  }

  public static String desencriptar(String codigoEncriptado,
      byte[] llaveDescencriptar) {
    log.info("[---------------- Inicio de desencriptamiento   ----------------]");
    String codigoDesencriptado = null;
    try {
      // codigoEncriptado=URLDecoder.decode(codigoEncriptado,"UTF-8");
      // log.info("urldecoded: "+codigoEncriptado);
      DESedeKeySpec keySpe = new DESedeKeySpec(llaveDescencriptar);
      codigoDesencriptado = TripleDESEncryption.decrypt(codigoEncriptado,
          keySpe);
      log.info("Codigo encriptado: " + codigoDesencriptado);

    } catch (Exception e) {
      log.info("No se pudo desencriptar ", e);
    }
    log.info("LLAVE DE DESENCRIPTACION................." + llaveDescencriptar
        + "...................\n");
    log.info("CODIGO A  DESENCRIPTAR .................." + codigoEncriptado
        + ".........\n");
    log.info("CODIGO DESENCRIPTADO....................." + codigoDesencriptado
        + "......\n");
    log.info("[---------------- Fin de desencriptamiento   ----------------]");

    return codigoDesencriptado;

  }

  public static String desencriptarEncode(String codigoEncriptado,
      byte[] llaveDescencriptar) {
    log.info("Inicio desencriptarEncode " + codigoEncriptado);
    try {
      codigoEncriptado = URLDecoder.decode(codigoEncriptado, Constantes.UTF_8);
    } catch (UnsupportedEncodingException e) {
      log.error("Error applying urldecode: ", e);
      return null;
    } catch (Exception e) {
      log.error("Error general urldecode: ", e);
      return null;
    }
    log.info("fin desencriptarEncode " + codigoEncriptado);
    return desencriptar(codigoEncriptado, llaveDescencriptar);
  }

  public static String encriptar(String codigoEncriptar,
      byte[] llaveDescencriptar) {
    String codigoEncriptado = null;
    try {

      DESedeKeySpec keySpe = new DESedeKeySpec(llaveDescencriptar);
      codigoEncriptado = TripleDESEncryption.encrypt(codigoEncriptar, keySpe);
      codigoEncriptado = URLEncoder.encode(codigoEncriptado, Constantes.UTF_8);
      log.info("Codigo encriptado: " + codigoEncriptado);
    } catch (Exception e) {
      log.info("No se pudo encriptar" + e);
      throw new RuntimeException("No se pudo encriptar", e);
    }
    log.info("LLAVE DE ENCRIPTACION................." + llaveDescencriptar
        + "...................\n");
    log.info("CODIGO ENCRIPTADO........................" + codigoEncriptado
        + ".........\n");
    log.info("[---------------- Fin de encriptamiento   ----------------]");

    return codigoEncriptado;
  }

  public static String leerBase64(String textoOscuro) {
    String textoClaro = Constantes.VALOR_VACIO;
    try {
      textoClaro = Base64.decode(textoOscuro);
    } catch (Exception e) {
      log.error("Error convirtiendo base64: " + textoOscuro, e);
    }
    return textoClaro;

  }

  public static String decrypt(CryptRequestBean cryptRequest) {
    return desencriptar(cryptRequest.getTextoOscuro(), cryptRequest.getKey()
        .getBytes());
  }

  public static String getValueOrDefaultString(String value) {
    return (value != null && !value.isEmpty()) ? value : Constantes.VALOR_VACIO;
  }

  public static String getValueOrEmptyString(String value) {
    return value != null ? value : Constantes.VALOR_VACIO;
  }

  public static IXml setearErrorControladoEstadoLineaMigrada(
      WebAppAccess webAppAccess) {
    log.info("1 inicio setearErrorControladoEstadoLineaMigrada");
    IXml xmlResult = null;
    MessageResponse messageResponse = new MessageResponse();
    BodyResponse bodyResponse = new BodyResponse();
    BodyDefaultResponse bodyDefaultResponse = new BodyDefaultResponse();
    BodyValueResponse bodyValueResponse = new BodyValueResponse();
    try {
      Integer idRespuesta = Integer
          .parseInt(Constantes.CODIGO_RESPUESTA_ESTADO_MIGRANDO);
      String mensaje = Constantes.MENSAJE_RESPUESTA_ESTADO_MIGRANDO;
      bodyValueResponse.setMensaje(mensaje);
      bodyValueResponse.setIdRespuesta(idRespuesta);
      bodyDefaultResponse.setBodyValueResponse(bodyValueResponse);
      bodyResponse.setBodyDefaultResponse(bodyDefaultResponse);
      messageResponse.setBodyResponse(bodyResponse);
      String input = "";
      input = mapper.writeValueAsString(messageResponse);
      xmlResult = JSONUtil.json2Xml(input);
    } catch (JsonGenerationException e) {
      e.printStackTrace();
    } catch (JsonMappingException e) {
      e.printStackTrace();
    } catch (IOException e) {
      e.printStackTrace();
    }

    return xmlResult;
  }

  public static String desencriptarAES128(String encryptTostr,
      PincodeKeys keys, String logPrefix) {
    log.info(logPrefix
        + "[---------------- Inicio de desencriptamiento   ----------------]");
    String secretKey = keys.getKey();
    String secretSalt = keys.getSalt();
    String valueDesencrypt = "";
    String saltValue = "";
    try {
      saltValue = stringToHex(secretSalt);
      valueDesencrypt = AES128
          .decryptAES128(encryptTostr, secretKey, saltValue);
      log.info(logPrefix + " Texto desencriptado: ***************");

    } catch (Exception e) {
      log.info(logPrefix + " No se pudo desencriptar " + e);
    }

    return valueDesencrypt;
  }

  public static String encriptarAES128(String strToEncrypt, PincodeKeys keys,
      String logPrefix) {
    log.info(logPrefix
        + "[---------------- Inicio del encriptamiento   ----------------]");
    String secretKey = keys.getKey();
    String secretSalt = keys.getSalt();
    String valueEncrypt = "";
    String saltValue = "";
    try {

      saltValue = stringToHex(secretSalt);
      valueEncrypt = AES128.encryptAES128(strToEncrypt, secretKey, saltValue);
      log.info(logPrefix + "Texto encriptado: " + valueEncrypt);
    } catch (Exception e) {
      log.info(logPrefix + "No se pudo encriptar" + e);
      throw new RuntimeException("No se pudo encriptar", e);
    }

    return valueEncrypt;
  }

  public static String stringToHex(String cadena) {
    char[] chars = cadena.toCharArray();
    StringBuilder strBuffer = new StringBuilder();
    for (int i = 0; i < chars.length; i++) {
      strBuffer.append(Integer.toHexString((int) chars[i]));
    }
    return strBuffer.toString();
  }

  public static boolean isEmailValid(String email) {
    return email != null && !email.trim().isEmpty()
        && email.matches(Constantes.REGEX_EMAIL);
  }

  public static boolean isValid(String value) {
    return value != null && !value.equalsIgnoreCase("") && !value.isEmpty();
  }
}
