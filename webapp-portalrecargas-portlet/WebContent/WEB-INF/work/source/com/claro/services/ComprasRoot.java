package com.claro.services;

import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import javax.naming.NamingException;
import javax.portlet.RenderRequest;
import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;

import com.bowstreet.util.IXml;
import com.bowstreet.webapp.WebAppAccess;
import com.claro.domain.CryptMethods;
import com.claro.domain.CryptRequestBean;
import com.claro.domain.MiClaroAppDataBean;
import com.claro.domain.MiClaroAppLineTypes;
import com.claro.util.Constantes;
import com.claro.util.Utilitarios;
import com.claro.util.Utils;
import com.claro.util.VariablesWas;
import com.ibm.portal.portlet.Constants;

public class ComprasRoot implements Serializable {

  /**
	 * 
	 */
  private static final long serialVersionUID = 1L;

  private static final String CALLING_LINE_HEADER = "x-up-calling-line-id";
  private static final String CALLING_LINE_HEADER_2 = "x-up-calling-line-id2";
  private static final String NOKIA_IMSI_HEADER = "x-nokia-imsi";

  private static CryptMethods miClaroAppEncryptionMethod = CryptMethods.DES;

  Map<String, String> encryptionKeys = new HashMap<String, String>();

  private static final Logger LOGGER = Logger.getLogger(ComprasRoot.class);

  private Utils utils = new Utils();

  public void afterCompras(WebAppAccess webAppAccess) throws NamingException {

    LOGGER.info("ComprasRoot-LEA");

    javax.portlet.PortletRequest portletReq = (javax.portlet.PortletRequest) webAppAccess
        .getHttpServletRequest().getAttribute(Constants.PORTLET_REQUEST);

    RenderRequest renderRequest = (RenderRequest) portletReq;
    HttpServletRequest req = com.ibm.wps.pb.utils.portlet.PortletUtils
        .getHttpServletRequest(renderRequest);

    String msisdnHeader = req.getHeader(CALLING_LINE_HEADER);
    String msisdnHeader2 = req.getHeader(CALLING_LINE_HEADER_2);
    String imsi = req.getHeader(NOKIA_IMSI_HEADER);
    String admin = Constantes.FLAG_ADMIN_DESACTIVADO;
    String idxP = Constantes.VALOR_ID_PRODUCTO;
    String idMp = Constantes.VALOR_ID_METODOPAGO;

    int flagRoot = Constantes.VALOR_FLAG_ROOT;
    String serverName = req.getServerName();
    String serverPort = String.valueOf(req.getServerPort());

    // Obtenemos el canal
    LOGGER.info("LEA-PARAM_CANAL: " + req.getParameter(Constantes.PARAM_CANAL));
    String cn = req.getParameter(Constantes.PARAM_CANAL);
    String canal = (cn != null && !cn.trim().isEmpty() && Arrays.asList(
        VariablesWas.getConstanteCanales()).contains(cn)) ? cn : VariablesWas
        .getConstanteCanal();
    LOGGER.info("QueryString: " + req.getQueryString());
    LOGGER.info("Canal: " + canal);

    LOGGER.info("Canal1: " + canal);

    IXml datosSesion = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);

    if (req.getQueryString() != null) {
      LOGGER.info("Querystring !=null");
      try {
        idxP = req.getParameter(Constantes.PARAM_IDXP);
        LOGGER.info("parametro de  idProducto: " + idxP);
        idMp = req.getParameter(Constantes.PARAM_MP);
        LOGGER.info("parametro de  idMetodoPago: " + idMp);
        if (idxP == null) {
          idxP = Constantes.VALOR_ID_PRODUCTO;
        }
        LOGGER.info("parametro de  idProducto: " + idxP);
        idMp = req.getParameter(Constantes.PARAM_MP);
        if (idMp == null) {
          idMp = Constantes.VALOR_ID_METODOPAGO;
        }

      } catch (Exception e) {
        LOGGER.info("Querystring =null", e);
      }
    }
    datosSesion.findElement(Constantes.SES_ID_PRODUCTO).setText(idxP);

    // Obtenemos el flag de recarga
    String flagRecarga = req.getParameter(Constantes.PARAM_RECARGAS);
    LOGGER.info("FlagRecarga: " + flagRecarga);
    flagRecarga = utils.parseRechargeQueryString(flagRecarga);
    LOGGER.info("finalFlagRecargaValue: " + flagRecarga);

    utils.setSafelySessionVariableItem(datosSesion, Constantes.FLAG_RECARGA,
        flagRecarga);
    utils.startAndSaveSessionID(datosSesion);

    // Guardamos el canal como variable de sesion para usarlo en cada request
    // sub siguiente
    datosSesion.findElement(Constantes.SES_CANAL).setText(canal);

    // Guardamos el numero de linea del header, asi como el IMSI como variables
    // de sesion
    datosSesion
        .findElement(Constantes.SES_NUM_LINEA_HE)
        .setText(
            msisdnHeader != null && !msisdnHeader.trim().isEmpty() ? msisdnHeader
                : (msisdnHeader2 != null && !msisdnHeader2.trim().isEmpty() ? msisdnHeader2
                    : ""));
    datosSesion.findElement(Constantes.SES_IMSI).setText(
        imsi != null ? imsi : "");

    // Seteamos el valor root para saber si paso por el root en validaciones
    // posteriores
    datosSesion.findElement(Constantes.SES_ROOT).setText(
        String.valueOf(Constantes.VALOR_FLAG_ROOT));

    LOGGER
        .debug("MiClaroApp integracion fase 1 inicio - SOLO PARA CANAL 3 CON NUEVO PARAMETRO LISTNUM");
    // NOTA IMPORTANTE:wef automaticamente decodifica urlencoded parametros
    String listnum = req.getParameter(Constantes.LIST_NUM_MICLAROAPP);

    LOGGER.debug("listnum query param (automatically url-decoded by WEF): "
        + listnum);
    LOGGER.debug("MiClaroApp integración - limpiando variables de sesión");
    datosSesion.findElement(Constantes.MICLAROAPP_AUTHENTICATED_LINE).setText(
        Constantes.VALOR_VACIO);
    datosSesion.findElement(Constantes.MICLAROAPP_TOKEN).setText(
        Constantes.VALOR_VACIO);

    if (listnum != null) {
      LOGGER
          .info("Storing data in SP to allow redirection to integrated channel");
      try {
        datosSesion.findElement(Constantes.MICLAROAPP_TOKEN).setText(
            URLEncoder.encode(listnum, Constantes.UTF_8));
      } catch (UnsupportedEncodingException e) {
        LOGGER.error(
            "Ocurrio error guardando token encriptado para redireccion", e);
      }
    }

    if (canal.equals(Constantes.MICLAROAPP_CANAL) && listnum != null) {
      LOGGER.debug("Este es el canal" + canal);
      LOGGER.debug("Init MiClaroApp");
      try {
        MiClaroAppDataBean miClaroAppData = parseData(listnum, canal,
            getEncryptionKey(canal));
        if (miClaroAppData != null
            && (miClaroAppData.getLineType() == MiClaroAppLineTypes.M || miClaroAppData
                .getLineType() == MiClaroAppLineTypes.F)
            && miClaroAppData.isLogin()) {
          LOGGER.info("Parsed data: " + miClaroAppData.toString());
          LOGGER
              .info("Prevalece data de MiClaroApp sobre header enrichment, procederemos a forzar el autenticado");
          datosSesion.findElement(Constantes.MICLAROAPP_AUTHENTICATED_LINE)
              .setText(miClaroAppData.getIdentifier()); // esto guardara en SP
          // el valor de linea
          // autenticada
          datosSesion.findElement(Constantes.SES_CANAL).setText(canal);
          datosSesion.findElement(Constantes.SES_NUM_LINEA_HE).setText(
              miClaroAppData.getIdentifier());
          datosSesion.findElement(Constantes.SES_ROOT).setText(
              String.valueOf(Constantes.VALOR_FLAG_ROOT));

          // escogemos el primer header arbitrariamente, podria ser el 2do
          msisdnHeader = miClaroAppData.getIdentifier();
          msisdnHeader2 = null;
          LOGGER.info("IDPRODUCTO FlagRecarga  Req: ");
          // Obtener el idproducto
          idxP = req.getParameter(Constantes.PARAM_IDXP);
          LOGGER.info("IDPRODUCTO idProducto: " + idxP);
          idMp = req.getParameter(Constantes.PARAM_MP);
          LOGGER.info("IDPRODUCTO idProducto: " + idMp);
          if (idxP == null) {
            idxP = Constantes.VALOR_ID_PRODUCTO;
          }
          LOGGER.info("parametro de  idProducto: " + idxP);
          idMp = req.getParameter(Constantes.PARAM_MP);
          if (idMp == null) {
            idMp = Constantes.VALOR_ID_METODOPAGO;
          }
          datosSesion.findElement(Constantes.SES_ID_PRODUCTO).setText(idxP);

        } else {
          LOGGER
              .info("Se procesó data de miClaroApp pero no aplica realizar ajustes de lógica del portal de compras para esta petición");
        }
        if (miClaroAppData == null) {
          LOGGER
              .info("Ocurrió un error al obtener la data de miClaroApp. miClaroAppData==null is true ");
        }
      } catch (Exception e) {
        LOGGER.error(e);
      }
      LOGGER.debug("End MiClaroApp");
    } else {
      LOGGER.debug("No pasa por flujo miclaroapp");

    }
    LOGGER.debug("MiClaroApp integracion fase 1 fin");

    // Canal MICLAROAPP_RECARGA 23
    if (canal.equals(Constantes.MICLAROAPP_RECARGAS) && listnum != null) {
      LOGGER.debug("Este es el canal" + canal);
      try {
        MiClaroAppDataBean miClaroAppData = parseData(listnum, canal,
            getEncryptionKey(canal));
        if (miClaroAppData != null
            && (miClaroAppData.getLineType() == MiClaroAppLineTypes.M || miClaroAppData
                .getLineType() == MiClaroAppLineTypes.F)
            && miClaroAppData.isLogin()) {
          LOGGER.info("Parsed data: " + miClaroAppData.toString());
          LOGGER
              .info("Prevalece data de MiClaroApp sobre header enrichment, procederemos a forzar el autenticado");
          datosSesion.findElement(Constantes.MICLAROAPP_AUTHENTICATED_LINE)
              .setText(miClaroAppData.getIdentifier()); // esto guardara en SP
          // el valor de linea
          // autenticada
          datosSesion.findElement(Constantes.SES_CANAL).setText(canal);
          datosSesion.findElement(Constantes.SES_NUM_LINEA_HE).setText(
              miClaroAppData.getIdentifier());
          datosSesion.findElement(Constantes.SES_ROOT).setText(
              String.valueOf(Constantes.VALOR_FLAG_ROOT));

          // escogemos el primer header arbitrariamente, podria ser el 2do
          msisdnHeader = miClaroAppData.getIdentifier();
          msisdnHeader2 = null;
          LOGGER.info("IDPRODUCTO FlagRecarga  Req: " + flagRecarga);
          // Obtener el idproducto
          idxP = req.getParameter(Constantes.PARAM_IDXP);
          LOGGER.info("IDPRODUCTO idProducto: " + idxP);
          idMp = req.getParameter(Constantes.PARAM_MP);
          LOGGER.info("IDPRODUCTO idProducto: " + idMp);
          if (idxP == null) {
            idxP = Constantes.VALOR_ID_PRODUCTO;
          }
          LOGGER.info("parametro de  idProducto: " + idxP);
          idMp = req.getParameter(Constantes.PARAM_MP);
          if (idMp == null) {
            idMp = Constantes.VALOR_ID_METODOPAGO;
          }
          datosSesion.findElement(Constantes.SES_ID_PRODUCTO).setText(idxP);
        } else {
          LOGGER
              .info("Se procesó data de MICLAROAPP_RECARGAS pero no aplica realizar ajustes de lógica del portal de recargas para esta petición");
        }
        if (miClaroAppData == null) {
          LOGGER
              .info("Ocurrió un error al obtener la data de MICLAROAPP_RECARGAS. miClaroAppData == null is true ");
        }
      } catch (Exception e) {
        LOGGER.error(e);
      }
      LOGGER.debug("End MiClaroApp");
    } else {
      LOGGER.debug("No pasa por flujo MICLAROAPP_RECARGAS");

    }
    LOGGER.debug("MICLAROAPP_RECARGAS fin. ");

    try {
      // MCW integracion
      if (canal.equals(Constantes.MICLARO_CORPORATIVO_CANAL)
          || canal.equals(Constantes.MICLAROWEB_CANAL)) {
        MiClaroAppDataBean miClaroAppData = parseData(listnum, canal,
            getEncryptionKey(canal));

        if (
        // condicion de autenticacion MCW masivo
        (miClaroAppData != null
            && (miClaroAppData.getLineType() == MiClaroAppLineTypes.M || miClaroAppData
                .getLineType() == MiClaroAppLineTypes.F)
            && miClaroAppData.isLogin() && canal
              .equals(Constantes.MICLAROWEB_CANAL))
            ||
            // condicion de autenticacion MCW corpo
            (miClaroAppData != null
                && (miClaroAppData.getLineType() == MiClaroAppLineTypes.M || miClaroAppData
                    .getLineType() == MiClaroAppLineTypes.F)
                && miClaroAppData.isLogin()
                && miClaroAppData.getAdmin().equals(
                    Constantes.FLAG_ADMIN_ACTIVADO) && canal
                  .equals(Constantes.MICLARO_CORPORATIVO_CANAL))) {
          LOGGER.info("Parsed data: " + miClaroAppData.toString());
          LOGGER
              .info("Prevalece data de MCW "
                  + canal
                  + " sobre header enrichment, procederemos a forzar el autenticado");
          datosSesion.findElement(Constantes.SES_CANAL).setText(canal);
          datosSesion.findElement(Constantes.MICLAROAPP_AUTHENTICATED_LINE)
              .setText(miClaroAppData.getIdentifier());
          datosSesion.findElement(Constantes.SES_NUM_LINEA_HE).setText(
              miClaroAppData.getIdentifier());
          datosSesion.findElement(Constantes.SES_ROOT).setText(
              String.valueOf(Constantes.VALOR_FLAG_ROOT));
          msisdnHeader = miClaroAppData.getIdentifier();
          msisdnHeader2 = null;
          admin = miClaroAppData.getAdmin();
        } else {
          msisdnHeader = null;
          msisdnHeader2 = null;
          LOGGER
              .info("Ocurrio excepcion o no cumple condiciones para mostrarle el portal del canal "
                  + canal);
        }
        LOGGER.info("Fin autenticacion MCW " + canal);
      }
    } catch (Exception e) {
      LOGGER.error(e);
    }

    LOGGER.debug("msisdnHeader:::" + msisdnHeader);
    LOGGER.debug("msisdnHeader2:::" + msisdnHeader2);
    LOGGER.debug("imsi:::" + imsi);
    LOGGER.debug("serverPort :::" + serverPort);
    LOGGER.debug("serverName :::" + serverName);

    boolean isDevEnabled = VariablesWas.getConstanteEnvDev() != null
        && VariablesWas.getConstanteEnvDev().equals(Constantes.CADENA_UNO);

    idxP = datosSesion.findElement(Constantes.SES_ID_PRODUCTO).getText();

    String redirectURL = getRedirectURL(msisdnHeader, msisdnHeader2, admin,
        flagRoot, serverName, canal, flagRecarga, isDevEnabled, idxP, idMp);

    utils
        .setSafelySessionVariableItem(datosSesion, Constantes.SES_ADMIN, admin);
    LOGGER.debug("URL a redireccionar: " + redirectURL);
    com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,
        "var_urlRedirect", redirectURL, false);
    (new Utils()).storeOriginalLine(datosSesion, msisdnHeader, msisdnHeader2);

    webAppAccess.processPage("ip_comprasRoot");

  }

  public String getRedirectURL(String msisdnHeader, String msisdnHeader2,
      String admin, int flagRoot, String serverName, String canal,
      String flagRecarga, boolean isDevEnabled, String idxP, String idMp) {
    String redirectURL = Constantes.VALOR_VACIO;
    String numeroConsulta = Constantes.VALOR_VACIO;
    if (null != msisdnHeader && !msisdnHeader.isEmpty()) {
      numeroConsulta = msisdnHeader.substring(2, msisdnHeader.length());
    } else {
      if (null != msisdnHeader2 && !msisdnHeader2.isEmpty()) {
        numeroConsulta = msisdnHeader2.substring(2, msisdnHeader2.length());
      } else {
        numeroConsulta = Constantes.VALOR_VACIO;
      }
    }
    LOGGER.info("numeroConsulta:::" + numeroConsulta);
    if (isDevEnabled) {
      // DESARROLLO
      if (canal.equals("2")) {
        redirectURL = String.format(Constantes.REDIRECT_URL_AUTHENTICATED_DEV
            + Constantes.REDIRECT_DETAIL_LOCATION_URL, numeroConsulta,
            flagRoot, canal, flagRecarga, admin, idxP, idMp);
      } else if (canal.equals("4")) {
        redirectURL = String.format(
            Constantes.REDIRECT_URL_AUTHENTICATED_ALT_DEV
                + Constantes.REDIRECT_DETAIL_LOCATION_URL, numeroConsulta,
            flagRoot, canal, flagRecarga, admin, idxP, idMp);
      } else if (canal.equals(Constantes.MICLARO_CORPORATIVO_CANAL)) {
        redirectURL = String.format(
            Constantes.REDIRECT_URL_AUTHENTICATED_CORPO_DEV
                + Constantes.REDIRECT_DETAIL_LOCATION_URL, numeroConsulta,
            flagRoot, canal, flagRecarga, admin, idxP, idMp);

      } else if (canal.equals("3")) {
        redirectURL = String.format(Constantes.REDIRECT_URL_AUTHENTICATED_DEV
            + Constantes.REDIRECT_DETAIL_LOCATION_URL, numeroConsulta,
            flagRoot, canal, flagRecarga, admin, idxP, idMp);
      } else if (canal.equals("23")) {
        redirectURL = String.format(Constantes.REDIRECT_URL_AUTHENTICATED_DEV
            + Constantes.REDIRECT_DETAIL_LOCATION_URL, numeroConsulta,
            flagRoot, canal, flagRecarga, admin, idxP, idMp);
        LOGGER.info("MICLAROAPP_RECARGAS entro....");
      } else {
        redirectURL = String.format(Constantes.REDIRECT_URL_AUTHENTICATED_DEV
            + Constantes.REDIRECT_DETAIL_LOCATION_URL, numeroConsulta,
            flagRoot, canal, flagRecarga, admin, idxP, idMp);
      }
    } else {
      // PRODUCCION
      redirectURL = String.format(Constantes.REDIRECT_URL_AUTHENTICATED_PROD
          + Constantes.REDIRECT_DETAIL_LOCATION_URL, serverName,
          numeroConsulta, flagRoot, canal, flagRecarga, admin, idxP, idMp);
    }

    return redirectURL;
  }

  public String getEncryptionKey(String canal) {
    if (encryptionKeys.size() == 0) {
      encryptionKeys.put(Constantes.MICLARO_CORPORATIVO_CANAL,
          VariablesWas.getConstanteEncryptionKeyMCWCorporativo());
      encryptionKeys.put(Constantes.MICLAROWEB_CANAL,
          VariablesWas.getConstanteEncryptionKeyMCWMasivo());
      encryptionKeys.put(Constantes.MICLAROAPP_CANAL,
          VariablesWas.getConstanteEncryptionKeyMiClaroApp());
      encryptionKeys.put(Constantes.MICLAROAPP_RECARGAS,
          VariablesWas.getConstanteEncryptionKeyMiClaroApp());

    }
    return encryptionKeys.get(canal);
  }

  @SuppressWarnings("finally")
  public MiClaroAppDataBean parseData(String listnum, String canal,
      String encryptionKey) {
    LOGGER.info("Data a parsear: " + listnum);
    MiClaroAppDataBean data = null;
    LOGGER.info("encryptionKey: " + encryptionKey);
    try {
      CryptRequestBean cryptRequest = new CryptRequestBean();
      cryptRequest.setType(CryptMethods.DES);
      cryptRequest.setKey(encryptionKey);
      cryptRequest.setTextoOscuro(listnum);

      String decodedData = Utilitarios.decrypt(cryptRequest);
      LOGGER.info("Data que envía canal " + canal + " desencriptada: ["
          + decodedData + "]");
      if (decodedData != null
          && !decodedData.trim().equals(Constantes.VALOR_VACIO)) {
        String[] dataParts = decodedData
            .split(Constantes.CARACTER_PALOTE_ESCAPED);

        String expectedFormat = Constantes.ENCRYPTED_DATA_FORMAT_DEFAULT;
        int numberOfParts = 3;
        if (Constantes.MICLARO_CORPORATIVO_CANAL.equals(canal)) {
          numberOfParts = 4;
          expectedFormat = Constantes.ENCRYPTED_DATA_FORMAT_MCW_CORPO;
        }
        if (dataParts.length != numberOfParts) {
          throw new RuntimeException(
              "Error. Estructura de data encriptada no cumple formato "
                  + expectedFormat + ".  Se recibió " + decodedData);
        }

        String linetype = dataParts[0];
        String identifier = dataParts[1];
        String login = dataParts[2];
        LOGGER.info("linetype: " + linetype);
        LOGGER.info("identifier: " + identifier);
        LOGGER.info("login: " + login);

        String admin = Constantes.VALOR_VACIO;
        if (Constantes.MICLARO_CORPORATIVO_CANAL.equals(canal)) {
          admin = dataParts[3];
          LOGGER.info("admin: " + admin);
        }

        data = new MiClaroAppDataBean();
        if (linetype.equals(Constantes.MICLAROAPP_LINETYPE_MOVIL)) {
          data.setLineType(MiClaroAppLineTypes.M);
          if (identifier != null
              && !identifier.trim().equals(Constantes.VALOR_VACIO)
              && identifier.trim().length() == Constantes.NUMERO_ONCE) {
            data.setIdentifier(identifier);
          } else {
            throw new RuntimeException(
                "Missing or incorrect identifier Móvil [expected a line](linea o customerId) 51xxxxxxxxx.  Recibimos "
                    + identifier);
          }

        } else if (linetype.equals(Constantes.MICLAROAPP_LINETYPE_FIJO)) {
          data.setLineType(MiClaroAppLineTypes.F);
          if (identifier != null
              && !identifier.trim().equals(Constantes.VALOR_VACIO)
              && identifier.trim().length() >= Constantes.NUMERO_DIEZ) {
            data.setIdentifier(identifier);
          } else {
            throw new RuntimeException(
                "Missing or incorrect identifier Fijo [expected a line](linea o customerId) 51xxx... Recibimos "
                    + identifier);
          }

        } else {
          throw new RuntimeException("Unsupported line type: " + linetype);
        }

        if (login != null && login.equals(Constantes.MICLAROAPP_LOGIN_TRUE)) {
          data.setLogin(true);
        } else if (login != null
            && login.equals(Constantes.MICLAROAPP_LOGIN_FALSE)) {
          data.setLogin(false);
        } else {
          throw new RuntimeException(
              "Missing or incorrect login information from encriptado: "
                  + login);
        }

        if (Constantes.MICLARO_CORPORATIVO_CANAL.equals(canal)) {
          if (admin.equals(Constantes.FLAG_ADMIN_DESACTIVADO)
              || admin.equals(Constantes.FLAG_ADMIN_ACTIVADO)) {
            data.setAdmin(admin);
          } else {
            throw new RuntimeException(
                "Expected values for admin field are 0 or 1 from encriptado.  Received value "
                    + admin);
          }
        } else {
          data.setAdmin(Constantes.FLAG_ADMIN_DESACTIVADO);
        }

        LOGGER.info(data);
      } else {
        LOGGER.info("Null data");
        return null;
      }
      return data;
    } catch (Exception e) {
      LOGGER.error("Error parsing integration encrypted data : ", e);
      return null;
    }

  }

  public static CryptMethods getMiClaroAppEncryptionMethod() {
    return miClaroAppEncryptionMethod;
  }

  public static void setMiClaroAppEncryptionMethod(
      CryptMethods miClaroAppEncryptionMethod) {
    ComprasRoot.miClaroAppEncryptionMethod = miClaroAppEncryptionMethod;
  }
}
