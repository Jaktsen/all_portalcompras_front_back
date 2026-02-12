package com.claro.services;

import java.io.IOException;
import java.io.Serializable;
import java.net.URL;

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
import com.claro.util.Constantes;
import com.claro.util.CrearRequestServicios;
import com.claro.util.Utilitarios;
import com.claro.util.Utils;
import com.claro.util.VariablesWas;
import com.fasterxml.jackson.databind.ObjectMapper;

public class NotificacionesCompras implements Serializable {
  /**
   * create for jllopez
   */
  private static final long serialVersionUID = 1L;

  private static final Logger log = Logger
      .getLogger(NotificacionesCompras.class);
  private static final ObjectMapper mapper = new ObjectMapper();

  @SuppressWarnings("static-access")
  public IXml enviarNotificacion(WebAppAccess webAppAccess, String requestJson)
      throws IOException, NamingException {
    String mensajeLog = Utilitarios.obtenerMensajeLog(webAppAccess,
        Constantes.HEADER_OPERACION_ENVIAR_NOTIFICACION);
    log.info(mensajeLog + "1 Inicio"
        + Constantes.HEADER_OPERACION_ENVIAR_NOTIFICACION);
    String urlEnviarNotificaciones = VariablesWas.getURLEnviarNotificaciones();
    CrearRequestServicios crearRequestServicios = new CrearRequestServicios();
    MessageRequestBase messageRequestBase = new MessageRequestBase();
    HeaderRequestBean headerRequestBean = new HeaderRequestBean();
    ComprasyPagos comprasyPagos = new ComprasyPagos();
    MessageRequest messageRequest = new MessageRequest();
    HeaderRequest headerRequest = new HeaderRequest();
    URL url = new URL(urlEnviarNotificaciones);
    BodyRequest bodyRequest = new BodyRequest();
    ConnectionRest connRest = new ConnectionRest();
    IXml result = null;
    log.info(mensajeLog + "2 requestJson :" + requestJson);
    bodyRequest = crearRequestServicios.bodyEnviarNotificaciones(webAppAccess,
        requestJson);
    comprasyPagos.llenarHeaderRequestDataPower(webAppAccess, headerRequestBean,
        Constantes.HEADER_MODULO_NOTIFICACIONES,
        Constantes.HEADER_OPERACION_ENVIAR_NOTIFICACION);
    headerRequest.setHeaderRequestBean(headerRequestBean);
    messageRequestBase.setHeaderRequest(headerRequest);
    messageRequestBase.setBodyRequest(bodyRequest);
    messageRequest.setMessageRequestBase(messageRequestBase);
    String input = mapper.writeValueAsString(messageRequest);
    log.info(mensajeLog + "3 Antes de la Conexion");
    result = connRest.connectRest(url, input,
        Constantes.HEADER_OPERACION_ENVIAR_NOTIFICACION, webAppAccess);
    log.info(mensajeLog + "4 resultResponse :" + result);
    return result;

  }
}
