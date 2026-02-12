package com.claro.services;

import java.io.IOException;
import java.io.Serializable;
import java.net.InetAddress;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.naming.NamingException;

import org.apache.log4j.Logger;

import com.bowstreet.util.IXml;
import com.bowstreet.webapp.WebAppAccess;
import com.claro.connect.ConnectionRest;
import com.claro.domain.BodyRequest;
import com.claro.domain.HeaderRequest;
import com.claro.domain.HeaderRequestBean;
import com.claro.domain.MessageRequest;
import com.claro.domain.MessageRequestBase;
import com.claro.domain.ParamValidaciones;
import com.claro.util.Constantes;
import com.claro.util.CrearRequestServicios;
import com.claro.util.Utilitarios;
import com.claro.util.VariablesWas;
import com.claro.util.Verificacion;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Validaciones extends Verificacion implements Serializable {

  private static final long serialVersionUID = 1L;

  private static final Logger log = Logger.getLogger(Validaciones.class);
  private static final ObjectMapper mapper = new ObjectMapper();

  public IXml confirmarAdelanto(WebAppAccess webAppAccess, String requestJson)
      throws IOException, NamingException {
    String mensajeLog = Utilitarios.obtenerMensajeLog(webAppAccess,
        Constantes.HEADER_OPERACION_CONFIRMAR_ADELANTO);
    log.info(mensajeLog + "1 Inicio "
        + Constantes.HEADER_OPERACION_CONFIRMAR_ADELANTO);
    String urlConfirmarAdelanto = VariablesWas.getURLConfirmarAdelanto();
    CrearRequestServicios crearRequestServicios = new CrearRequestServicios();
    MessageRequestBase messageRequestBase = new MessageRequestBase();
    HeaderRequestBean headerRequestBean = new HeaderRequestBean();
    MessageRequest messageRequest = new MessageRequest();
    HeaderRequest headerRequest = new HeaderRequest();
    ConnectionRest connRest = new ConnectionRest();
    URL url = new URL(urlConfirmarAdelanto);
    IXml result = null;
    ParamValidaciones confirmarAdelantoRequest = new ParamValidaciones();

    try {
      confirmarAdelantoRequest = mapper.readValue(requestJson,
          ParamValidaciones.class);

    } catch (Exception e) {
      log.info(mensajeLog + "error mapeo parámetros  " + e);
    }

    try {
      IXml datosSession = webAppAccess.getVariables().getXml(
          Constantes.VAR_DATOS_SESION);
      datosSession.findElement(Constantes.SES_CANAL).setText(
          confirmarAdelantoRequest.getCanalTemporal());
    } catch (Exception e) {
      log.error("excepcion", e);
    }

    log.info(mensajeLog + "2 requestJson :" + requestJson);
    BodyRequest bodyRequest = crearRequestServicios
        .bodyRequestConfirmarAdelanto(webAppAccess, confirmarAdelantoRequest);
    llenarHeaderRequestDataPower(webAppAccess, headerRequestBean,
        Constantes.HEADER_MODULO_VALIDACIONES,
        Constantes.HEADER_OPERACION_CONFIRMAR_ADELANTO);
    headerRequest.setHeaderRequestBean(headerRequestBean);
    messageRequestBase.setHeaderRequest(headerRequest);
    messageRequestBase.setBodyRequest(bodyRequest);
    messageRequest.setMessageRequestBase(messageRequestBase);
    String input = mapper.writeValueAsString(messageRequest);
    log.info(mensajeLog + "3 Antes de la Conexion"
        + Constantes.HEADER_OPERACION_CONFIRMAR_ADELANTO);
    result = connRest.connectRest(url, input,
        Constantes.HEADER_OPERACION_CONFIRMAR_ADELANTO, webAppAccess);
    log.info(mensajeLog + "4 " + Constantes.HEADER_OPERACION_CONFIRMAR_ADELANTO
        + " resultResponse :" + result);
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

}
