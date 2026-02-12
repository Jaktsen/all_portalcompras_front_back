package com.claro.util;

import java.net.URL;
import java.util.UUID;

import javax.naming.NamingException;

import org.apache.log4j.Logger;

import com.bowstreet.util.IXml;
import com.bowstreet.util.JSONUtil;
import com.bowstreet.webapp.WebAppAccess;
import com.claro.connect.ConnectionRest;
import com.claro.domain.BodyRequest;
import com.claro.services.ConsultasCompras;

public class Utils {

  private static final Logger LOGGER = Logger.getLogger(Utils.class);

  public boolean isRechargeFeatureEnabled(IXml datosSession) {
    String flagRecarga = getSafelySessionVariableItem(datosSession,
        Constantes.FLAG_RECARGA);
    LOGGER.info("flagRecarga de datosSesion: " + flagRecarga);
    if (Constantes.FLAG_RECARGA_ACTIVO.equals(flagRecarga)) {
      return true;
    } else {
      return false;
    }
  }

  public String parseRechargeQueryString(String raw) {

    try {
      if (raw.trim().equals(Constantes.FLAG_RECARGA_ACTIVO)) {
        return Constantes.FLAG_RECARGA_ACTIVO;
      } else {
        return Constantes.FLAG_RECARGA_INACTIVO;
      }
    } catch (Exception e) {
      LOGGER.error("Error parseando flag de recarga: " + e.getMessage());
      return Constantes.FLAG_RECARGA_INACTIVO;
    }
  }

  public String setSafelySessionVariableItem(IXml datosSession,
      String itemLabel, String itemValue) {
    try {
      datosSession.findElement(itemLabel).setText(itemValue);
      return datosSession.findElement(itemLabel).getText();
    } catch (Exception e) {
      LOGGER.error(String.format(
          "Error controlado guardando variable de sesion %s", itemLabel), e);
      return Constantes.VALOR_VACIO;
    }
  }

  public String getSafelySessionVariableItem(IXml datosSession, String itemLabel) {
    try {
      return datosSession.findElement(itemLabel).getText();
    } catch (Exception e) {
      LOGGER.error(String.format(
          "Error controlado leyendo variable de sesion %s", itemLabel), e);
      return Constantes.VALOR_VACIO;
    }
  }

  public String startAndSaveSessionID(IXml datosSession) {
    String idTransaccionUnico = UUID.randomUUID().toString();
    LOGGER.info("Se creo idSesion: [" + idTransaccionUnico + "]");
    return setSafelySessionVariableItem(datosSession,
        Constantes.SES_ID_TRANSACCION_UNICO, idTransaccionUnico);
  }

  public String setBodyRequestSessionId(IXml datosSession,
      BodyRequest bodyRequest) {
    bodyRequest.setIdSesion(getSafelySessionVariableItem(datosSession,
        Constantes.SES_ID_TRANSACCION_UNICO));
    return bodyRequest.getIdSesion();
  }

  /***
   * 
   * @param datosSesion
   * @param msisdnHeader
   *          debe incluir el codigo de pais 51 seguido de 9 digitos
   * @param msisdnHeader2
   *          debe incluir el codigo de pais 51 seguido de 9 digitos
   * @return
   */
  public String storeOriginalLine(IXml datosSesion, String msisdnHeader,
      String msisdnHeader2) {
    try {
      String lineaOriginal = Constantes.VALOR_VACIO;
      LOGGER.info(String.format(
          " storeOriginalLine [msisdnHeader: %s, msisdnHeader2: %s]",
          msisdnHeader, msisdnHeader2));
      String logResult = Constantes.VALOR_VACIO;
      if (null != msisdnHeader && !msisdnHeader.isEmpty()
          && msisdnHeader.length() == 11) {
        lineaOriginal = msisdnHeader;
      } else if (null != msisdnHeader2 && !msisdnHeader2.isEmpty()
          && msisdnHeader2.length() == 11) {
        lineaOriginal = msisdnHeader2;
      }
      datosSesion.findElement(Constantes.LINEA_ORIGINAL).setText(lineaOriginal);
      if (!lineaOriginal.equalsIgnoreCase(Constantes.VALOR_VACIO)) {
        logResult = "Se registró linea original en comprasRoot: ";
      } else {
        logResult = "No se registra linea original en comprasRoot: ";
      }
      LOGGER.info(logResult
          + datosSesion.findElement(Constantes.LINEA_ORIGINAL).getText());
      return lineaOriginal;
    } catch (Exception e) {
      return Constantes.VALOR_VACIO;
    }
  }

  public PincodeKeys getPincodeKeys(String codigoCategoria, String logPrefix) {
    try {
      PincodeKeys keys = null;
      String key = VariablesWas.getKeyPincode(codigoCategoria, logPrefix);
      String salt = VariablesWas.getSaltPincode(codigoCategoria, logPrefix);
      if (key != null && salt != null) {
        keys = new PincodeKeys();
        keys.setKey(key);
        keys.setSalt(salt);
        LOGGER.info(logPrefix + "keys ok");
        return keys;
      } else {
        return null;
      }
    } catch (Exception e) {
      return null;
    }
  }

  public IXml connectRest(URL url, String input, String metodo,
      WebAppAccess webAppAccess) {
    ConnectionRest connRest = new ConnectionRest();
    return connRest.connectRest(url, input, metodo, webAppAccess);
  }

  public IXml convertJson2Xml(String input) {
    return JSONUtil.json2Xml(input);
  }

}
