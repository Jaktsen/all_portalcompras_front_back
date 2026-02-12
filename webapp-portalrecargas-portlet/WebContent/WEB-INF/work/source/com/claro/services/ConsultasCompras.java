package com.claro.services;

import java.io.IOException;
import java.io.Serializable;
import java.net.URL;
import java.util.List;

import javax.naming.NamingException;

import org.apache.log4j.Logger;

import com.bowstreet.util.IXml;
import com.bowstreet.webapp.WebAppAccess;
import com.claro.connect.ConnectionRest;
import com.claro.domain.BodyIdentificadorUsuario;
import com.claro.domain.BodyRequest;
import com.claro.domain.HeaderRequest;
import com.claro.domain.HeaderRequestBean;
import com.claro.domain.MessageRequest;
import com.claro.domain.MessageRequestBase;
import com.claro.domain.ParamComprasyPagos;
import com.claro.domain.ParamRequest;
import com.claro.util.Constantes;
import com.claro.util.CrearRequestServicios;
import com.claro.util.Utilitarios;
import com.claro.util.Utils;
import com.claro.util.VariablesWas;
import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class ConsultasCompras implements Serializable {

  /**
   * create for jllopez
   */
  private static final long serialVersionUID = 1L;
  private static final Logger log = Logger.getLogger(ConsultasCompras.class);
  private static final ObjectMapper mapper = new ObjectMapper();
  private Utils utils = new Utils();

  public IXml validarRomingActivo(WebAppAccess webAppAccess, String requestJson)
      throws IOException, NamingException {
    String mensajeLog = Utilitarios.obtenerMensajeLog(webAppAccess,
        Constantes.HEADER_OPERACION_VALIDAR_ROAMING);
    log.info(mensajeLog + "1 Inicio "
        + Constantes.HEADER_OPERACION_VALIDAR_ROAMING);
    String urlValidarRoaming = VariablesWas.getURLValidarRoamingActivo();
    CrearRequestServicios crearRequestServicios = new CrearRequestServicios();
    MessageRequestBase messageRequestBase = new MessageRequestBase();
    HeaderRequestBean headerRequestBean = new HeaderRequestBean();
    MessageRequest messageRequest = new MessageRequest();
    HeaderRequest headerRequest = new HeaderRequest();
    ConnectionRest connRest = new ConnectionRest();
    URL url = new URL(urlValidarRoaming);
    IXml result = null;
    log.info(mensajeLog + "2 requestJson :" + requestJson);
    BodyIdentificadorUsuario bodyUsuario = crearRequestServicios
        .requestIdentificadorUsuario(webAppAccess);
    BodyRequest bodyRequest = crearRequestServicios
        .bodyRequestRoaming(webAppAccess);
    ComprasyPagos.llenarHeaderRequestDataPower(webAppAccess, headerRequestBean,
        Constantes.HEADER_MODULO_COMPRAS_Y_PAGOS,
        Constantes.HEADER_OPERACION_VALIDAR_ROAMING);
    bodyRequest.setBodyIdentificadorUsuario(bodyUsuario);
    headerRequest.setHeaderRequestBean(headerRequestBean);
    messageRequestBase.setHeaderRequest(headerRequest);
    messageRequestBase.setBodyRequest(bodyRequest);
    messageRequest.setMessageRequestBase(messageRequestBase);
    String input = mapper.writeValueAsString(messageRequest);
    log.info(mensajeLog + "3 Antes de la Conexion");
    result = connRest.connectRest(url, input,
        Constantes.HEADER_OPERACION_VALIDAR_ROAMING, webAppAccess);
    log.info(mensajeLog + "4 resultResponse :" + result);
    return result;
  }

  @SuppressWarnings("static-access")
  public IXml obtenerUltimaRecarga(WebAppAccess webAppAccess, String requestJson)
      throws IOException, NamingException {
    String mensajeLog = Utilitarios.obtenerMensajeLog(webAppAccess,
        Constantes.HEADER_OPERACION_OBTENER_ULTIMA_RECARGA);
    log.info(mensajeLog + "1 Inicio "
        + Constantes.HEADER_OPERACION_OBTENER_ULTIMA_RECARGA);
    String urlObtenerUltimaRecarga = VariablesWas.getURLObtenerUltimaRecarga();
    MessageRequestBase messageRequestBase = new MessageRequestBase();
    HeaderRequestBean headerRequestBean = new HeaderRequestBean();
    MessageRequest messageRequest = new MessageRequest();
    HeaderRequest headerRequest = new HeaderRequest();
    URL url = new URL(urlObtenerUltimaRecarga);
    ComprasyPagos comprasyPagos = new ComprasyPagos();
    BodyRequest bodyRequest = new BodyRequest();
    ConnectionRest connRest = new ConnectionRest();
    ParamRequest param = new ParamRequest();
    IXml result = null;
    log.info(mensajeLog + "2 requestJson :" + requestJson);
    try {
      param = mapper.readValue(requestJson, ParamRequest.class);
    } catch (Exception e) {
      result = Utilitarios.setearErrorGeneral(webAppAccess,
          Constantes.HEADER_OPERACION_OBTENER_ULTIMA_RECARGA);
      log.info("error mapeo parámetros :" + e);
    }
    comprasyPagos.llenarHeaderRequestDataPower(webAppAccess, headerRequestBean,
        Constantes.HEADER_MODULO_CONSULTAS,
        Constantes.HEADER_OPERACION_OBTENER_ULTIMA_RECARGA);
    bodyRequest.setNumeroLinea(param.getMsisdn());
    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);
    utils.setBodyRequestSessionId(datosSession, bodyRequest);
    headerRequest.setHeaderRequestBean(headerRequestBean);
    messageRequestBase.setHeaderRequest(headerRequest);
    messageRequestBase.setBodyRequest(bodyRequest);
    messageRequest.setMessageRequestBase(messageRequestBase);
    String input = mapper.writeValueAsString(messageRequest);
    log.info(mensajeLog + "3 Antes de la Conexion");
    result = connRest.connectRest(url, input,
        Constantes.HEADER_OPERACION_OBTENER_ULTIMA_RECARGA, webAppAccess);
    log.info(mensajeLog + "4 resultResponse :" + result);
    return result;

  }

  public IXml obtenerPaquetesSugeridos(WebAppAccess webAppAccess,
      String requestJson) throws IOException, NamingException {
    String mensajeLog = Utilitarios.obtenerMensajeLog(webAppAccess,
        Constantes.HEADER_OPERACION_OBTENER_RECOMENDADOS);
    log.info(mensajeLog + "1 Inicio "
        + Constantes.HEADER_OPERACION_OBTENER_RECOMENDADOS);
    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);
    String tipoLinea = datosSession.findElement(Constantes.SES_TIPO_LINEA)
        .getText();
    IXml resultResponse = null;
    IXml cursorRecarga = null;
    Double triplica1 = new Double(Constantes.TRIPLICA_3);
    log.info(mensajeLog + "2 tipoLinea :" + tipoLinea);

    String isPontisEnabled = getPontisEnabledStatus(requestJson, mensajeLog);
    log.info(mensajeLog + " Pontis enabled flag :" + isPontisEnabled);

    if (tipoLinea == Constantes.VALOR_TIPO_LINEA_PREPAGO) {
      IXml xmlUltimaRecarga = obtenerUltimaRecarga(webAppAccess, requestJson);
      String statusHeader = Utilitarios.obtenerHeaderResponseStatus(
          webAppAccess, xmlUltimaRecarga);
      String statusBody = Utilitarios.obtenerBodyResponseDefaultID(
          webAppAccess, xmlUltimaRecarga);
      log.info(mensajeLog + "3: statusHeader:" + statusHeader + " statusBody"
          + statusBody);
      if (xmlUltimaRecarga != null && Integer.parseInt(statusHeader) == 0) {
        cursorRecarga = Utilitarios.obtenerBodyUltimaRecarga(webAppAccess,
            xmlUltimaRecarga);
        String estadoCompra = cursorRecarga.findElement(
            Constantes.RESPONSE_BODY_RECARGA_CURSOR_ESTADO).getText();
        String monto = cursorRecarga.findElement(
            Constantes.RESPONSE_BODY_RECARGA_CURSOR_MONTO).getText();
        String ultimoSaldo = cursorRecarga.findElement(
            Constantes.RESPONSE_BODY_RECARGA_CURSOR_SALDO).getText();
        log.info(mensajeLog + "4: estadoCompra:" + estadoCompra + " monto"
            + monto + " ultimoSaldo:" + ultimoSaldo);
        if (Integer.parseInt(statusBody) == 0) {
          if (Integer.parseInt(estadoCompra) == 0) {
            if (Double.parseDouble(monto) >= triplica1
                && Double.parseDouble(ultimoSaldo) >= triplica1) {
              resultResponse = obtenerProductosRecomendados(webAppAccess,
                  Constantes.VALOR_BUSQUEDA_TRIPLICA, cursorRecarga,
                  isPontisEnabled);
            } else {
              resultResponse = obtenerProductosRecomendados(webAppAccess,
                  Constantes.VALOR_BUSQUEDA_SOLO_OFERTAS, cursorRecarga,
                  isPontisEnabled);
            }
          } else {
            resultResponse = obtenerProductosRecomendados(webAppAccess,
                Constantes.VALOR_BUSQUEDA_SOLO_OFERTAS, cursorRecarga,
                isPontisEnabled);
          }
        } else {
          resultResponse = Utilitarios.setearErrorControladoOtrosMetodos(
              webAppAccess, xmlUltimaRecarga);
        }
      } else {
        resultResponse = Utilitarios.setearErrorGeneral(webAppAccess,
            Constantes.HEADER_OPERACION_ULTIMA_RECARGA);
      }
    } else {
      resultResponse = obtenerProductosRecomendados(webAppAccess,
          Constantes.VALOR_BUSQUEDA_SOLO_OFERTAS, cursorRecarga,
          isPontisEnabled);
    }
    return resultResponse;
  }

  public String getPontisEnabledStatus(String requestJson, String mensajeLog) {
    try {
      log.info(mensajeLog + "Validando pontis habilitacion - requestJson :"
          + requestJson);
      ParamRequest request = new ParamRequest();
      request = mapper.readValue(requestJson, ParamRequest.class);
      if (request.getIsPontisEnabled() != null
          && request.getIsPontisEnabled().trim()
              .equals(Constantes.PONTIS_ENABLED_FLAG)) {
        log.info(mensajeLog + " Linea habilitada para Pontis");
        return Constantes.PONTIS_ENABLED_FLAG;
      } else {
        log.info(mensajeLog + " Linea no habilitada para Pontis");
        return Constantes.PONTIS_DISABLED_FLAG;
      }
    } catch (Exception e) {
      log.error(mensajeLog
          + "error mapeo parámetros Error al obtener flag isPontisEnabled: ", e);
      return Constantes.PONTIS_DISABLED_FLAG;
    }
  }

  @SuppressWarnings("unchecked")
  public IXml obtenerProductosRecomendados(WebAppAccess webAppAccess,
      Integer tipoBusqueda, IXml cursorRecarga, String isPontisEnabled) {
    String mensajeLog = Utilitarios.obtenerMensajeLog(webAppAccess,
        Constantes.HEADER_OPERACION_OBTENER_RECOMENDADOS);
    log.info(mensajeLog + " Obtener prouductosRecomendados "
        + Constantes.HEADER_OPERACION_OBTENER_RECOMENDADOS);
    ParamComprasyPagos paramComprasyPagos = new ParamComprasyPagos();
    ComprasyPagos comprasyPagos = new ComprasyPagos();
    Double triplica3 = new Double(Constantes.TRIPLICA_3);
    Double triplica5 = new Double(Constantes.TRIPLICA_5);
    Double triplica10 = new Double(Constantes.TRIPLICA_10);
    Double triplica15 = new Double(Constantes.TRIPLICA_15);
    Double triplica30 = new Double(Constantes.TRIPLICA_30);
    String input = null;
    IXml xmlOfertas = null;
    IXml result = null;
    log.info("3.1  tipoBusqueda  :" + tipoBusqueda);
    try {
      if (tipoBusqueda == Constantes.VALOR_BUSQUEDA_TRIPLICA) {
        fillRecomendadosRequestParams(isPontisEnabled, paramComprasyPagos,
            Constantes.VALOR_BUSQUEDA_TRIPLICA);
      } else {
        fillRecomendadosRequestParams(isPontisEnabled, paramComprasyPagos,
            Constantes.VALOR_BUSQUEDA_SOLO_OFERTAS);
      }
      input = mapper.writeValueAsString(paramComprasyPagos);

      xmlOfertas = comprasyPagos.obtenerOfertasxCategoria(webAppAccess, input);
      String statusHeader = Utilitarios.obtenerHeaderResponseStatus(
          webAppAccess, xmlOfertas);
      String statusBody = Utilitarios.obtenerBodyResponseDefaultID(
          webAppAccess, xmlOfertas);
      log.info("3.1.1  statusHeader  :" + statusHeader + " statusBody: "
          + statusBody);
      if (tipoBusqueda == Constantes.VALOR_BUSQUEDA_TRIPLICA) {
        Double recarga = null, ultimoSaldo = null;
        if (null != cursorRecarga) {
          recarga = Double.parseDouble(cursorRecarga.findElement(
              Constantes.RESPONSE_BODY_RECARGA_CURSOR_MONTO).getText());
          ultimoSaldo = Double.parseDouble(cursorRecarga.findElement(
              Constantes.RESPONSE_BODY_RECARGA_CURSOR_SALDO).getText());
          log.info("3.1.1.1  recarga  :" + recarga);
          log.info("3.1.1.2  ultimoSaldo  :" + ultimoSaldo);
        }
        if (xmlOfertas != null && Integer.parseInt(statusHeader) == 0) {
          if (Integer.parseInt(statusBody) == 0) {
            List<IXml> lista = xmlOfertas
                .findElement(Constantes.RESPONSE_MESSAGE_RESPONSE)
                .findElement(Constantes.RESPONSE_BODY)
                .getChildren("listaProductosDeCompra");

            log.info(mensajeLog + " Data de entrada: "
                + xmlOfertas.cloneElement().toString());

            for (IXml row2 : lista) {
              if (Integer.parseInt(row2.findElement("catvCodCategoria")
                  .getText()) == 99) {
                log.info("eliminando " + row2);
                xmlOfertas.findElement(Constantes.RESPONSE_MESSAGE_RESPONSE)
                    .findElement(Constantes.RESPONSE_BODY)
                    .removeChildElement(row2);
              }
            }

            if (lista != null && !lista.isEmpty()) {
              for (IXml row : lista) {
                Double precio = Double.parseDouble(row.findElement("precio")
                    .getText());
                Integer idCategoria = Integer.parseInt(row.findElement(
                    "catvCodCategoria").getText());
                Integer idMetodoPago = Integer.parseInt(row.findElement(
                    "idMetodoPago").getText());

                if (recarga >= triplica3 && recarga < triplica5
                    && ultimoSaldo >= triplica3 && idCategoria == 99
                    && precio < triplica5) {
                  xmlOfertas.findElement(Constantes.RESPONSE_MESSAGE_RESPONSE)
                      .findElement(Constantes.RESPONSE_BODY)
                      .addChildElement(row);
                  printTriplica(webAppAccess, "Triplica3");
                } else if (recarga >= triplica5 && recarga < triplica10
                    && idCategoria == 99 && ultimoSaldo >= triplica5
                    && precio >= triplica5 && precio < triplica10) {
                  xmlOfertas.findElement(Constantes.RESPONSE_MESSAGE_RESPONSE)
                      .findElement(Constantes.RESPONSE_BODY)
                      .addChildElement(row);
                  printTriplica(webAppAccess, "Triplica5");
                } else if (recarga >= triplica10 && recarga < triplica15
                    && idCategoria == 99 && ultimoSaldo >= triplica10
                    && precio >= triplica10 && precio < triplica15) {
                  xmlOfertas.findElement(Constantes.RESPONSE_MESSAGE_RESPONSE)
                      .findElement(Constantes.RESPONSE_BODY)
                      .addChildElement(row);
                  printTriplica(webAppAccess, "Triplica10");
                } else if (recarga >= triplica15 && recarga < triplica30
                    && idCategoria == 99 && ultimoSaldo >= triplica15
                    && precio >= triplica15 && precio < triplica30) {
                  xmlOfertas.findElement(Constantes.RESPONSE_MESSAGE_RESPONSE)
                      .findElement(Constantes.RESPONSE_BODY)
                      .addChildElement(row);
                  printTriplica(webAppAccess, "Triplica15");
                } else if (recarga >= triplica30 && idCategoria == 99
                    && ultimoSaldo >= triplica30 && precio >= triplica30) {
                  xmlOfertas.findElement(Constantes.RESPONSE_MESSAGE_RESPONSE)
                      .findElement(Constantes.RESPONSE_BODY)
                      .addChildElement(row);
                } else if (recarga >= triplica5 && recarga < triplica10
                    && idCategoria != 99) {
                  if (idMetodoPago == 1 && precio < 107) {
                    xmlOfertas
                        .findElement(Constantes.RESPONSE_MESSAGE_RESPONSE)
                        .findElement(Constantes.RESPONSE_BODY)
                        .addChildElement(row);
                  } else if (idMetodoPago != 1 && precio <= ultimoSaldo) {
                    xmlOfertas
                        .findElement(Constantes.RESPONSE_MESSAGE_RESPONSE)
                        .findElement(Constantes.RESPONSE_BODY)
                        .addChildElement(row);
                  }
                } else if (recarga >= triplica10 && idCategoria != 99) {
                  if (idMetodoPago == 1 && precio < 107) {
                    xmlOfertas
                        .findElement(Constantes.RESPONSE_MESSAGE_RESPONSE)
                        .findElement(Constantes.RESPONSE_BODY)
                        .addChildElement(row);
                  } else if (idMetodoPago != 1 && precio <= ultimoSaldo) {
                    xmlOfertas
                        .findElement(Constantes.RESPONSE_MESSAGE_RESPONSE)
                        .findElement(Constantes.RESPONSE_BODY)
                        .addChildElement(row);
                  }
                }
              }
              result = xmlOfertas;
            }
          } else {
            result = Utilitarios.setearErrorControladoOtrosMetodos(
                webAppAccess, xmlOfertas);
          }
        } else {
          result = Utilitarios.setearErrorGeneral(webAppAccess,
              Constantes.HEADER_OPERACION_OBTENER_OFERTA_X_CATEGORIA);
        }

      } else {
        result = xmlOfertas;
      }
    } catch (JsonGenerationException e) {
      e.printStackTrace();
    } catch (JsonMappingException e) {
      e.printStackTrace();
    } catch (IOException e) {
      e.printStackTrace();
    } catch (NamingException e) {
      e.printStackTrace();
    }
    try {
      log.info(mensajeLog + " Data de salida: "
          + result.cloneElement().toString());
    } catch (Exception e) {
      log.error("Ocurrio excepcion imprimiendo result recomendados");
      log.error(e);
    }
    return result;
  }

  public String printTriplica(WebAppAccess webAppAccess, String triplica) {
    String result;
    try {
      IXml datosSession = webAppAccess.getVariables().getXml(
          Constantes.VAR_DATOS_SESION);
      IXml lineaActualDatosSessionElement = datosSession
          .findElement(Constantes.SES_ID_PRODUCTO_SERVICIO);
      String lineaActual = (lineaActualDatosSessionElement == null) ? Constantes.VALOR_VACIO
          : lineaActualDatosSessionElement.getText();
      result = String.format("tiene triplica: linea %s tiene %s", lineaActual,
          triplica);
      log.info(result);
    } catch (Exception e) {
      result = Constantes.VALOR_VACIO;
      log.error("Excepcion al imprimir tipo de triplica");
    }
    return result;
  }

  public void fillRecomendadosRequestParams(String isPontisEnabled,
      ParamComprasyPagos paramComprasyPagos, int searchType) {
    if (isPontisEnabled != null
        && isPontisEnabled.equals(Constantes.PONTIS_ENABLED_FLAG)) {
      paramComprasyPagos.setIdCategoria(String
          .valueOf(Constantes.VALOR_BUSQUEDA_PONTIS));
      paramComprasyPagos.setCodigoCategoria(String.valueOf(searchType));
    } else {
      paramComprasyPagos.setIdCategoria(String.valueOf(searchType));
      paramComprasyPagos.setCodigoCategoria(String.valueOf(searchType));
    }
  }
}
