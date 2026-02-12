package com.claro.util;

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
import com.claro.services.ComprasyPagos;
import com.fasterxml.jackson.databind.ObjectMapper;

public class AutenticacionMiClaro implements Serializable {

  private static final long serialVersionUID = 1L;
  private static final ObjectMapper mapper = new ObjectMapper();
  private static final Logger log = Logger
      .getLogger(AutenticacionMiClaro.class);

  public IXml terminarAutenticacionMiClaro(WebAppAccess webAppAccess,
      IXml result, String requestJson) throws IOException, NamingException {
    log.info("1 : Inicio metodo terminarAutenticacionMiClaro");

    IXml xmlLDAP = result.findElement(Constantes.RESPONSE_MESSAGE_RESPONSE)
        .findElement(Constantes.RESPONSE_BODY)
        .findElement(Constantes.RESPONSE_AUTENTICACION_USUARIO)
        .findElement(Constantes.RESPONSE_AUDITORIA);

    String codigoRespuesta = xmlLDAP.findElement(
        Constantes.RESPONSE_COD_RESPUESTA).getText();

    log.info("1 : terminarAutenticacionMiClaro -  status  : " + codigoRespuesta);

    if (result != null && Integer.parseInt(codigoRespuesta) == 0) {

      IXml resultBloqueo = validarUsuarioBloqueado(webAppAccess, requestJson);

      IXml xmlBody = resultBloqueo.findElement(
          Constantes.RESPONSE_MESSAGE_RESPONSE).findElement(
          Constantes.RESPONSE_BODY);

      String resultadoBloqueo = xmlBody
          .findElement(Constantes.RESPONSE_BODY_DEFAULT)
          .findElement(Constantes.RESPONSE_ID_RESPUESTA).getText();

      if (resultBloqueo != null && Integer.parseInt(resultadoBloqueo) == 0) {

        String resultadoConsulta = xmlBody.findElement(
            Constantes.RESPONSE_RESULTADO).getText();

        boolean estaBloqueado = Boolean.parseBoolean(resultadoConsulta);

        if (estaBloqueado != true) {
          IXml resultCompra = validarLineaCompra(webAppAccess, requestJson);

          IXml xmlCompra = resultCompra.findElement(
              Constantes.RESPONSE_MESSAGE_RESPONSE).findElement(
              Constantes.RESPONSE_BODY);

          String resultadoCompra = xmlCompra
              .findElement(Constantes.RESPONSE_BODY_DEFAULT)
              .findElement(Constantes.RESPONSE_ID_RESPUESTA).getText();

          if (resultCompra != null && Integer.parseInt(resultadoCompra) == 0) {
            String esLineaClaro = xmlCompra.findElement(
                Constantes.RESPONSE_FLAG_EXISTE).getText();
            boolean existeLinea = Boolean.parseBoolean(esLineaClaro);
            if (existeLinea != false) {
              xmlLDAP.addChildWithText(Constantes.RESPONSE_AUTENTICACION,
                  Constantes.VALOR_AUTENTICACION_OK);
              // String tipoDocumento =
              // datosSession.findElement(Constantes.SES_TIPO_DOC).getText();
            } else {
              xmlLDAP.addChildWithText(Constantes.RESPONSE_AUTENTICACION,
                  Constantes.VALOR_AUTENTICACION_ERROR_LINEA);
            }
          } else {
            xmlLDAP.addChildWithText(Constantes.RESPONSE_AUTENTICACION,
                Constantes.VALOR_AUTENTICACION_ERROR_LINEA);
          }
        } else {
          xmlLDAP.addChildWithText(Constantes.RESPONSE_AUTENTICACION,
              Constantes.VALOR_AUTENTICACION_ERROR_BLOQUEO);
        }

      } else {
        xmlLDAP.addChildWithText(Constantes.RESPONSE_AUTENTICACION,
            Constantes.VALOR_AUTENTICACION_ERROR_BLOQUEO);
        // xmlLDAP.findElement()
      }
    } else {
      xmlLDAP.addChildWithText(Constantes.RESPONSE_AUTENTICACION,
          Constantes.VALOR_AUTENTICACION_ERROR_LDAP);
    }

    return result;
  }

  @SuppressWarnings("static-access")
  public IXml validarUsuarioBloqueado(WebAppAccess webAppAccess,
      String requestJson) throws IOException, NamingException {
    log.info("1 : Inicio metodo validarUsuarioBloqueado");
    String urlValidarUsuarioBloqueado = VariablesWas
        .getURLValidarUsuarioBloqueado();
    URL url = new URL(urlValidarUsuarioBloqueado);
    CrearRequestServicios crearRequestServicios = new CrearRequestServicios();
    ComprasyPagos comprasyPagos = new ComprasyPagos();
    ConnectionRest connRest = new ConnectionRest();
    IXml result = null;
    int tipoRequest = 2;

    MessageRequest messageRequest = new MessageRequest();
    MessageRequestBase messageRequestBase = new MessageRequestBase();
    HeaderRequest headerRequest = new HeaderRequest();
    HeaderRequestBean headerRequestBean = new HeaderRequestBean();

    log.info("2 : RequestJson  : " + requestJson);

    BodyRequest bodyRequest = crearRequestServicios.bodyValidacionesLDAP(
        webAppAccess, requestJson, tipoRequest);

    comprasyPagos.llenarHeaderRequestDataPower(webAppAccess, headerRequestBean,
        Constantes.HEADER_MODULO_COMPRAS_Y_PAGOS,
        Constantes.HEADER_OPERACION_VALIDAR_BLOQUEO);

    headerRequest.setHeaderRequestBean(headerRequestBean);
    messageRequestBase.setHeaderRequest(headerRequest);
    messageRequestBase.setBodyRequest(bodyRequest);
    messageRequest.setMessageRequestBase(messageRequestBase);

    log.info("3 : Convertir objeto json a string json");
    String input = mapper.writeValueAsString(messageRequest);

    log.info("3.1  input de envio  :" + input);

    result = connRest.connectRest(url, input,
        Constantes.HEADER_OPERACION_VALIDAR_BLOQUEO, webAppAccess);

    return result;
  }

  @SuppressWarnings("static-access")
  public IXml validarLineaCompra(WebAppAccess webAppAccess, String requestJson)
      throws IOException, NamingException {
    log.info("1 : Inicio metodo validarLineaCompra");
    String urlValidarLineaCompra = VariablesWas.getURLValidarLineaCompra();
    URL url = new URL(urlValidarLineaCompra);
    CrearRequestServicios crearRequestServicios = new CrearRequestServicios();
    ComprasyPagos comprasyPagos = new ComprasyPagos();
    ConnectionRest connRest = new ConnectionRest();
    IXml result = null;

    MessageRequest messageRequest = new MessageRequest();
    MessageRequestBase messageRequestBase = new MessageRequestBase();
    HeaderRequest headerRequest = new HeaderRequest();
    HeaderRequestBean headerRequestBean = new HeaderRequestBean();

    log.info("2 : RequestJson  : " + requestJson);

    BodyRequest bodyRequest = crearRequestServicios.bodyValidarLineaCompra(
        webAppAccess, requestJson);

    comprasyPagos.llenarHeaderRequestDataPower(webAppAccess, headerRequestBean,
        Constantes.HEADER_MODULO_COMPRAS_Y_PAGOS,
        Constantes.HEADER_OPERACION_VALIDAR_COMPRA);

    headerRequest.setHeaderRequestBean(headerRequestBean);
    messageRequestBase.setHeaderRequest(headerRequest);
    messageRequestBase.setBodyRequest(bodyRequest);
    messageRequest.setMessageRequestBase(messageRequestBase);

    log.info("3 : Convertir objeto json a string json");
    String input = mapper.writeValueAsString(messageRequest);

    log.info("3.1  input de envio  :" + input);

    result = connRest.connectRest(url, input,
        Constantes.HEADER_OPERACION_VALIDAR_COMPRA, webAppAccess);

    return result;
  }
}
