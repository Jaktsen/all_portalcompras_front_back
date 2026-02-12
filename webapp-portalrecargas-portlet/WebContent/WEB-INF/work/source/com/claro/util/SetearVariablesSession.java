package com.claro.util;

import java.io.IOException;
import java.io.Serializable;

import javax.naming.NamingException;

import org.apache.log4j.Logger;
import com.bowstreet.util.IXml;
import com.bowstreet.webapp.WebAppAccess;
import com.claro.domain.ParamRequest;
import com.claro.services.ComprasyPagos;

public class SetearVariablesSession implements Serializable {

  private static final long serialVersionUID = 1L;
  private static Utils utils = new Utils();

  private static final Logger log = Logger
      .getLogger(SetearVariablesSession.class);

  public void setearDatosLineaSession(WebAppAccess webAppAccess,
      IXml xmlDatosLinea) {
    log.info("Inicio setearDatosLineaSession");
    try {
      IXml datosSession = webAppAccess.getVariables().getXml(
          Constantes.VAR_DATOS_SESION);
      IXml datosdeLinea = xmlDatosLinea
          .findElement(Constantes.RESPONSE_MESSAGE_RESPONSE)
          .findElement(Constantes.RESPONSE_BODY)
          .findElement(Constantes.RESPONSE_DATOS_LINEA);

      saveOriginLineAdditionalData(datosSession, datosdeLinea);

      setSessionVariableDatosLineaToDatosSesionSafely(datosSession,
          datosdeLinea, Constantes.SES_COD_PLAN_TARIFARIO);

      setSessionVariableDatosLineaToDatosSesionSafely(datosSession,
          datosdeLinea, Constantes.SES_DESC_PLAN_TARIFARIO);

      String idCuenta = datosdeLinea.findElement(Constantes.SES_ID_CUENTA)
          .getText();
      datosSession.findElement(Constantes.SES_ID_CUENTA).setText(idCuenta);
      String idRecibo = datosdeLinea.findElement(Constantes.SES_ID_RECIBO)
          .getText();
      datosSession.findElement(Constantes.SES_ID_RECIBO).setText(idRecibo);
      String codcliente = datosdeLinea.findElement(Constantes.SES_COD_CLIENTE)
          .getText();
      datosSession.findElement(Constantes.SES_COD_CLIENTE).setText(codcliente);
      String contractNumber = datosdeLinea.findElement(
          Constantes.SES_CONTRACT_NUMBER).getText();
      datosSession.findElement(Constantes.SES_CONTRACT_NUMBER).setText(
          contractNumber);

      String custCode = datosdeLinea.findElement(Constantes.SES_CUST_CODE)
          .getText();
      log.info("custCode  : " + custCode);
      datosSession.findElement(Constantes.SES_CUST_CODE).setText(custCode);

      try {
        String emailNotificacion = datosdeLinea.findElement(
            Constantes.SES_EMAIL_NOTIFICACION).getText();
        datosSession.findElement(Constantes.SES_EMAIL_NOTIFICACION).setText(
            emailNotificacion);
      } catch (Exception e) {
        log.error("Error seteando emailNotificacion");
      }

      String customerStatus = datosdeLinea.findElement(
          Constantes.SES_CUSTOMER_STATUS).getText();
      datosSession.findElement(Constantes.SES_CUSTOMER_STATUS).setText(
          customerStatus);
      String descTipoDoc = datosdeLinea.findElement(
          Constantes.SES_DESC_TIPO_DOC).getText();
      datosSession.findElement(Constantes.SES_DESC_TIPO_DOC).setText(
          descTipoDoc);
      String emailAnonimo = datosdeLinea.findElement(
          Constantes.SES_EMAIL_ANONIMO).getText();
      datosSession.findElement(Constantes.SES_EMAIL_ANONIMO).setText(
          emailAnonimo);
      String emailClaro = datosdeLinea.findElement(Constantes.SES_EMAIL_CLARO)
          .getText();
      datosSession.findElement(Constantes.SES_EMAIL_CLARO).setText(emailClaro);
      String idCustomer = datosdeLinea.findElement(Constantes.SES_ID_CUSTOMER)
          .getText();
      datosSession.findElement(Constantes.SES_ID_CUSTOMER).setText(idCustomer);
      String idUsuClaro = datosdeLinea.findElement(
          Constantes.SES_ID_USUARIO_CLARO).getText();
      datosSession.findElement(Constantes.SES_ID_USUARIO_CLARO).setText(
          idUsuClaro);
      String numDocUsuarioClaro = datosdeLinea.findElement(
          Constantes.SES_NUM_DOC_USUARIO_CLARO).getText();
      datosSession.findElement(Constantes.SES_NUM_DOC_USUARIO_CLARO).setText(
          numDocUsuarioClaro);
      String numLinea = datosdeLinea.findElement(Constantes.SES_NUM_LINEA)
          .getText();
      datosSession.findElement(Constantes.SES_NUM_LINEA).setText(numLinea);
      String origen = datosdeLinea.findElement(Constantes.SES_ORIGEN).getText();
      datosSession.findElement(Constantes.SES_ORIGEN).setText(origen);
      String numDoc = datosdeLinea.findElement(Constantes.SES_NUM_DOCUMENTO)
          .getText();
      datosSession.findElement(Constantes.SES_NUM_DOCUMENTO).setText(numDoc);
      String tipoDoc = datosdeLinea.findElement(Constantes.SES_TIPO_DOC)
          .getText();
      datosSession.findElement(Constantes.SES_TIPO_DOC).setText(tipoDoc);
      String tipoUsuaior = datosdeLinea.findElement(
          Constantes.SES_TIPO_USUARIO_CLARO).getText();

      setSessionVariableDatosLineaToDatosSesionSafely(datosSession,
          datosdeLinea, Constantes.SES_CODIGO_TIPO_LINEA);
      setSessionVariableDatosLineaToDatosSesionSafely(datosSession,
          datosdeLinea, Constantes.SES_CODIGO_TIPO_PLAN);

      datosSession.findElement(Constantes.SES_TIPO_USUARIO_CLARO).setText(
          tipoUsuaior);

      setSessionVariableDatosLineaToDatosSesionSafely(datosSession,
          datosdeLinea, Constantes.SES_COD_PLAN_COMERCIAL);

      setSessionVariableDatosLineaToDatosSesionSafely(datosSession,
          datosdeLinea, Constantes.SES_PLAN);

      String nombres = datosdeLinea.findElement(Constantes.SES_NOMBRES)
          .getText();
      datosSession.findElement(Constantes.SES_NOMBRES).setText(nombres);

      String apellidos = datosdeLinea.findElement(Constantes.SES_APELLIDOS)
          .getText();
      datosSession.findElement(Constantes.SES_APELLIDOS).setText(apellidos);

      String razonSocial = datosdeLinea
          .findElement(Constantes.SES_RAZON_SOCIAL).getText();
      datosSession.findElement(Constantes.SES_RAZON_SOCIAL)
          .setText(razonSocial);

      String direccion = datosdeLinea.findElement(Constantes.SES_DIRECCION)
          .getText();
      datosSession.findElement(Constantes.SES_DIRECCION).setText(direccion);

      setSessionVariableDatosLineaToDatosSesionSafely(datosSession,
          datosdeLinea, Constantes.SES_CIUDAD);
      setSessionVariableDatosLineaToDatosSesionSafely(datosSession,
          datosdeLinea, Constantes.SES_CODIGO_BLOQUEO);

    } catch (Exception e) {
      // TODO: handle exception
      log.info("Error al setearDatosLineaSession:" + e);
    }

  }

  public String setSessionVariableDatosLineaToDatosSesionSafely(
      IXml datosSession, IXml datosdeLinea, String variableLabel) {
    try {
      IXml element = datosdeLinea.findElement(variableLabel);
      String variableItemValue = (element != null) ? element.getText()
          : Constantes.VALOR_VACIO;
      datosSession.findElement(variableLabel).setText(variableItemValue);
      return variableItemValue;
    } catch (Exception e) {
      log.error("Ocurrio excepcion al setear variable " + variableLabel
          + " controlada: " + e);
      datosSession.findElement(variableLabel).setText(Constantes.VALOR_VACIO);
      return Constantes.VALOR_VACIO;
    }
  }

  public String saveOriginLineAdditionalData(IXml datosSession,
      IXml datosdeLinea) {
    try {
      IXml lineaOriginalDatosSessionElement = datosSession
          .findElement(Constantes.LINEA_ORIGINAL);
      String lineaOrigen = (lineaOriginalDatosSessionElement == null) ? Constantes.VALOR_VACIO
          : lineaOriginalDatosSessionElement.getText();
      IXml lineaActualDatosSessionElement = datosSession
          .findElement(Constantes.SES_ID_PRODUCTO_SERVICIO);
      String lineaActual = (lineaActualDatosSessionElement == null) ? Constantes.VALOR_VACIO
          : lineaActualDatosSessionElement.getText();
      log.info("saveOriginLineAdditionalData");
      log.info("Guardando datos adicionales > linea de origen: " + lineaOrigen);
      log.info("Guardando datos adicionales > linea actual: " + lineaActual);

      if (!lineaOrigen.equals(Constantes.VALOR_VACIO)
          && !lineaActual.equals(Constantes.VALOR_VACIO)
          && lineaOrigen.trim().equals(lineaActual.trim())) {
        IXml planPrepagoDatosLineaElement = datosdeLinea
            .findElement(Constantes.SES_COD_PLAN_COMERCIAL);
        String planPrepago = planPrepagoDatosLineaElement == null ? Constantes.VALOR_VACIO
            : planPrepagoDatosLineaElement.getText();
        datosSession.findElement(Constantes.LINEA_ORIGINAL_PLAN_PREPAGO)
            .setText(planPrepago);

        IXml planTMCodeDatosLineaElement = datosdeLinea
            .findElement(Constantes.SES_COD_PLAN_TARIFARIO);
        String planTMCode = planTMCodeDatosLineaElement == null ? Constantes.VALOR_VACIO
            : planTMCodeDatosLineaElement.getText();
        datosSession.findElement(Constantes.LINEA_ORIGINAL_PLAN_TMCODE)
            .setText(planTMCode);

        String result = planPrepago + Constantes.SEPARADOR_COMMA + planTMCode;
        log.info("saveOriginLineAdditionalData result: [" + result + "]");
        return result;
      } else {
        log.info("saveOriginLineAdditionalData, linea actual no es la original. result: ["
            + Constantes.VALOR_VACIO + "]");
        return Constantes.VALOR_VACIO;
      }
    } catch (Exception e) {
      log.error(
          "Ocurrio excepcion guardando datos originales de linea original (plan prepago code y/o plan tmcode)",
          e);
      log.error("saveOriginLineAdditionalData result: ["
          + Constantes.VALOR_VACIO + "]");
      return Constantes.VALOR_VACIO;
    }
  }

  public static void setearResponseIdentificarUsuario(
      WebAppAccess webAppAccess, ParamRequest param) {
    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);

    String numeroConsulta = param.getMsisdn();
    String fuenteIngreso = param.getFuenteIngreso();
    boolean autenticado = param.isAutenticado();
    log.info("numeroConsulta  : " + numeroConsulta);
    log.info("fuenteIngreso  : " + fuenteIngreso);
    log.info("autenticado  : " + autenticado);
    datosSession.findElement(Constantes.SES_FUENTE_INGRESO).setText(
        fuenteIngreso);
    if (autenticado == true) {
      datosSession.findElement(Constantes.SES_AUTENTICADO).setText(
          Constantes.VALOR_TRUE);
    } else {
      datosSession.findElement(Constantes.SES_AUTENTICADO).setText(
          Constantes.VALOR_FALSE);
    }

  }

  public IXml setearResponseDatosLinea(WebAppAccess webAppAccess,
      IXml datosLinea, String numeroConsulta) throws IOException,
      NamingException {
    log.info("5.1 : Inicio setearResponseDatosLinea");
    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);

    ComprasyPagos comprasyPagos = new ComprasyPagos();
    IXml resultadoDatosLinea = null;
    IXml resultDatosLinea = null;

    IXml xmlBody = Utilitarios.obtenerBodyResponseIdentificarUsuario(
        webAppAccess, datosLinea);

    String tipoClienteResp = xmlBody.findElement(
        Constantes.RESPONSE_TIPO_CLIENTE).getText();
    datosSession.findElement(Constantes.SES_TIPO_PERMISO).setText(
        Constantes.VALOR_TIPO_PERMISO);
    log.info("LEA-522 xmlBody:" + xmlBody);
    log.info("LEA-522 tipoClienteResp:" + tipoClienteResp);
    log.info("LEA-522 datosLinea:" + datosLinea);
    log.info("LEA-522 numeroConsulta:" + numeroConsulta);

    if (tipoClienteResp.equalsIgnoreCase(Constantes.VALOR_CLIENTE_MASIVO)) {
      log.info("5.2 : Es cliente Masivo");
      datosSession.findElement(Constantes.SES_TIPO_CLIENTE).setText(
          Constantes.VALOR_TIPO_CLIENTE_MASIVO);
      datosSession.findElement(Constantes.SES_TIPO_LINEA).setText(
          Constantes.VALOR_TIPO_LINEA_POSTPAGO);

    } else if (tipoClienteResp
        .equalsIgnoreCase(Constantes.VALOR_CLIENTE_CORPORATIVO)) {
      log.info("5.3 : Es cliente corporativo");
      datosSession.findElement(Constantes.SES_TIPO_CLIENTE).setText(
          Constantes.VALOR_TIPO_CLIENTE_CORPORATIVO);
      datosSession.findElement(Constantes.SES_TIPO_LINEA).setText(
          Constantes.VALOR_TIPO_LINEA_POSTPAGO);
    } else {
      log.info("5.4 : Es cliente prepago");
      datosSession.findElement(Constantes.SES_TIPO_CLIENTE).setText(
          Constantes.VALOR_TIPO_CLIENTE_MASIVO);
      datosSession.findElement(Constantes.SES_TIPO_LINEA).setText(
          Constantes.VALOR_TIPO_LINEA_PREPAGO);

    }
    datosSession.findElement(Constantes.SES_NOMBRE_TIPO_CLIENTE).setText(
        tipoClienteResp);
    String campoFlagMigrado = xmlBody
        .findElement(Constantes.CAMPO_OBJETOOPCIONAL)
        .findElement(Constantes.CAMPO_FLAGMIGRADO).getText();
    String valorFlagMigrado = xmlBody
        .findElement(Constantes.CAMPO_OBJETOOPCIONAL)
        .findElement(Constantes.VALOR_FLAGMIGRADO).getText();
    String newFlagPivot = "0";
    log.info("5.4.1 campoFlagMigrado: " + campoFlagMigrado
        + " valorFlagMigrado: " + valorFlagMigrado);

    if (campoFlagMigrado != null
        && campoFlagMigrado.equals(Constantes.PARAM_FLAGMIGRADO)) {
      if (valorFlagMigrado != null
          && valorFlagMigrado.equals(Constantes.VALOR_TRUE)) {
        newFlagPivot = "1";
      }
    }
    log.info("5.4.2 newFlagPivot: " + newFlagPivot);

    utils.setSafelySessionVariableItem(datosSession,
        Constantes.QUERY_PIVOT_LINETYPE, newFlagPivot);

    resultDatosLinea = comprasyPagos.obtenerDatosLinea(webAppAccess,
        numeroConsulta);
    String statusHeader = Utilitarios.obtenerHeaderResponseStatus(webAppAccess,
        resultDatosLinea);
    String statusLinea = Utilitarios.obtenerBodyResponseDefaultID(webAppAccess,
        resultDatosLinea);

    log.info("5.5 : statusLinea :" + statusLinea + " statusHeader :"
        + statusHeader);

    if (resultDatosLinea != null && Integer.parseInt(statusHeader) == 0) {
      if (Integer.parseInt(statusLinea) == 0) {
        setearDatosLineaSession(webAppAccess, resultDatosLinea);
        resultadoDatosLinea = Utilitarios.setearErrorControladoOtrosMetodos(
            webAppAccess, resultDatosLinea);
      } else {
        resultadoDatosLinea = Utilitarios.setearErrorControladoOtrosMetodos(
            webAppAccess, resultDatosLinea);
      }
    } else {
      log.info("5.5.1 :resultDatosLinea :" + resultDatosLinea);
      resultadoDatosLinea = Utilitarios.setearErrorGeneral(webAppAccess,
          Constantes.HEADER_OPERACION_OBTENER_DATOS_CLIENTE);
    }
    log.info("5.6 : resultadoDatosLinea :" + resultadoDatosLinea);
    return resultadoDatosLinea;
  }

  public IXml setearValoresAlResponse(WebAppAccess webAppAccess,
      IXml resultado, String respuestaDatosLinea) {
    log.info("1 : setearValoresAlResponse :");

    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);
    String tipoCliente = datosSession.findElement(Constantes.SES_TIPO_CLIENTE)
        .getText();
    String tipoLinea = datosSession.findElement(Constantes.SES_TIPO_LINEA)
        .getText();
    String correoClaro = datosSession.findElement(Constantes.SES_EMAIL_CLARO)
        .getText();
    String plan = datosSession.findElement(Constantes.SES_PLAN).getText();
    boolean esClaro = false;

    if (correoClaro != null && !correoClaro.equalsIgnoreCase("")
        && !correoClaro.isEmpty()) {
      esClaro = true;
    }

    resultado.findElement(Constantes.RESPONSE_MESSAGE_RESPONSE)
        .findElement(Constantes.RESPONSE_BODY)
        .findElement(Constantes.RESPONSE_OBTENER_TIPO_CLIENTE)
        .addChildWithText(Constantes.RESPONSE_TIPOCLIENTE_SES, tipoCliente);

    resultado
        .findElement(Constantes.RESPONSE_MESSAGE_RESPONSE)
        .findElement(Constantes.RESPONSE_BODY)
        .findElement(Constantes.RESPONSE_OBTENER_TIPO_CLIENTE)
        .addChildWithText(Constantes.RESPONSE_ES_MICLARO,
            String.valueOf(esClaro));

    resultado.findElement(Constantes.RESPONSE_MESSAGE_RESPONSE)
        .findElement(Constantes.RESPONSE_BODY)
        .findElement(Constantes.RESPONSE_OBTENER_TIPO_CLIENTE)
        .addChildWithText(Constantes.RESPONSE_TIPO_LINEA, tipoLinea);

    resultado.findElement(Constantes.RESPONSE_MESSAGE_RESPONSE)
        .findElement(Constantes.RESPONSE_BODY)
        .findElement(Constantes.RESPONSE_OBTENER_TIPO_CLIENTE)
        .addChildWithText(Constantes.RESPONSE_PLAN_ROAMING, plan);

    resultado
        .findElement(Constantes.RESPONSE_MESSAGE_RESPONSE)
        .findElement(Constantes.RESPONSE_BODY)
        .findElement(Constantes.RESPONSE_RESPONSE_STATUS)
        .addChildWithText(
            Constantes.RESPONSE_BODY_CODIGO_RESPUESTA_DATOS_LINEA,
            respuestaDatosLinea);

    return resultado;
  }
}
