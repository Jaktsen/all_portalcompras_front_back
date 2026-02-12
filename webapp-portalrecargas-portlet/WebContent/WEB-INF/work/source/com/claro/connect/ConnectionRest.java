package com.claro.connect;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import com.bowstreet.util.IXml;
import com.bowstreet.util.JSONUtil;
import com.bowstreet.webapp.WebAppAccess;
import com.claro.services.ComprasyPagos;
import com.claro.util.Constantes;
import com.claro.util.Utilitarios;
import com.claro.util.Utils;
import com.claro.util.VariablesWas;

public class ConnectionRest extends ComprasyPagos {

  /**
	 * 
	 */
  private Utils utils = new Utils();
  private static final long serialVersionUID = 1L;
  private static final Logger log = Logger.getLogger(ConnectionRest.class);

  public IXml connectRestCliente(URL url, String input, String metodo,
      WebAppAccess webAppAccess) {
    String mensajeLog = Utilitarios.obtenerMensajeLog(webAppAccess, metodo);
    log.info(mensajeLog + "3.1 Inicio " + metodo);
    IXml result = null;
    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);
    HttpURLConnection conn = null;
    BufferedReader bufferedReader = null;
    try {
      log.info(mensajeLog + "3.2 url de conexion " + url);
      conn = (HttpURLConnection) url.openConnection();
      conn.setDoOutput(true);
      conn.setRequestMethod(Constantes.HEADER_POST);
      conn.setRequestProperty(Constantes.HEADER_CONTENT_TYPE,
          Constantes.VALOR_CONTENT_TYPE_HEADER);
      String idTransaccionSession = datosSession.findElement(
          Constantes.SES_ID_TRANSACCION).getText();
      String autorizationWas = VariablesWas.getConstanteAutorization();
      conn.setRequestProperty(Constantes.HEADER_AUTORIZACION, autorizationWas);
      conn.setRequestProperty(Constantes.HEADER_ID_TRANSACCION,
          idTransaccionSession);

      if (Arrays.asList(Constantes.METHOD_NAMES_OBTENER_TIPO_CLIENTE).contains(
          metodo)) {
        conn.setRequestProperty(Constantes.USERID,
            Constantes.USERID_OBTENER_TIPO_CLIENTE);
        conn.setRequestProperty(Constantes.TIMESTAMP, new SimpleDateFormat(
            Constantes.PC_DATETIME_FORMAT).format(new Date()));
      }
      log.info(mensajeLog + "3.2.5 headers ");
      Map<String, List<String>> requestProperties = conn.getRequestProperties();
      for (Map.Entry<String, List<String>> entry : requestProperties.entrySet()) {
        log.info(mensajeLog + " HTTP HEADER [" + entry.getKey() + "]");
        List<String> values = entry.getValue();
        for (String value : values) {
          log.info(mensajeLog + " HTTP HEADER VALUE [" + value + "]");
        }
        log.info(mensajeLog + " HTTP HEADER END [" + entry.getKey() + "]");
      }

      log.info(mensajeLog + "3.3 inputRequest " + input);
      OutputStream os = conn.getOutputStream();
      os.write(input.getBytes("UTF-8"));
      os.flush();
      bufferedReader = new BufferedReader(new InputStreamReader(
          conn.getInputStream(), "UTF-8"));
      String output;
      String resultado = "";
      while ((output = bufferedReader.readLine()) != null) {
        resultado += output;
      }
      conn.disconnect();
      log.info(mensajeLog + "3.4 resultado json " + resultado);
      result = JSONUtil.json2Xml(resultado);
    } catch (Exception e) {
      if (conn != null) {
        InputStream is = conn.getErrorStream();
        if (is != null) {
          BufferedReader bf = null;
          try {
            bf = new BufferedReader(new InputStreamReader(is, "UTF-8"));
            String output;
            StringBuilder resultado = new StringBuilder();
            while ((output = bf.readLine()) != null) {
              resultado.append(output);
            }
            log.error("Error response: " + resultado);
          } catch (Exception e2) {
            log.error("Error al obtener stream de error: ", e2);
          } finally {
            if (bf != null) {
              try {
                bf.close();
              } catch (IOException e3) {
                log.error("Error al cerrar el stream de error: ", e3);
              }
            }
          }
        }
      }
      log.error(mensajeLog + "error connectRest: ", e);
      result = Utilitarios.setearErrorGeneral(webAppAccess, metodo);
    } finally {
      if (bufferedReader != null) {
        try {
          bufferedReader.close();
        } catch (IOException e) {
          log.error("Error al cerrar el stream de entrada: ", e);
        }
      }
      if (conn != null)
        conn.disconnect();
    }
    return result;

  }

  public IXml connectRest(URL url, String input, String metodo,
      WebAppAccess webAppAccess) {
    String mensajeLog = Utilitarios.obtenerMensajeLog(webAppAccess, metodo);
    log.info(mensajeLog + "3.1 Inicio " + metodo);

    IXml result = null;
    IXml datosSession = webAppAccess.getVariables().getXml(
        Constantes.VAR_DATOS_SESION);
    InetAddress ip;

    HttpURLConnection conn = null;
    BufferedReader bufferedReader = null;

    try {
      log.info(mensajeLog + "3.2 url de conexion " + url);
      conn = (HttpURLConnection) url.openConnection();
      conn.setDoOutput(true);
      conn.setRequestMethod(Constantes.HEADER_POST);
      conn.setRequestProperty(Constantes.HEADER_CONTENT_TYPE,
          Constantes.VALOR_CONTENT_TYPE_HEADER);
      String idTransaccionSession = datosSession.findElement(
          Constantes.SES_ID_TRANSACCION).getText();
      String fechaHeader = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ")
          .format(new Date());
      String autorizationPortalWas = "";

      if (metodo.equals("obtenerTipoClienteNoAutenticado")
          || metodo.equals("obtenerTipoCliente")) {
        autorizationPortalWas = "Basic dXNybWljbGFyb2FwcDpKWVVTREdGJDREODlk";
      } else if (metodo.equals(Constantes.HEADER_OPERACION_REG_RECARGA_TC)
          || metodo.equals(Constantes.HEADER_OPERACION_FIN_RECARGA_TC)) {
        autorizationPortalWas = VariablesWas
            .getConstanteAutorizationPortalRecarga();
      } else {
        autorizationPortalWas = VariablesWas.getConstanteAutorizationPortal();
      }

      conn.setRequestProperty(Constantes.HEADER_AUTORIZACION,
          autorizationPortalWas);
      conn.setRequestProperty(Constantes.HEADER_ID_TRANSACCION,
          idTransaccionSession);

      try {
        String sessionId = utils.getSafelySessionVariableItem(datosSession,
            Constantes.SES_ID_TRANSACCION_UNICO);
        conn.setRequestProperty(Constantes.HEADER_SESSION_ID, sessionId);
      } catch (Exception e) {
        log.error("Ocurrio error controlado enviando HTTP header idSesion ");
      }

      ip = InetAddress.getLocalHost();
      conn.setRequestProperty(Constantes.HEADER_MSGID, ip.getHostAddress()
          .toString());
      conn.setRequestProperty(Constantes.HEADER_TIME, fechaHeader);
      conn.setRequestProperty(Constantes.HEADER_USER_ID, datosSession
          .findElement(Constantes.SES_CANAL).getText());
      log.info("--------------------------CANAL DE PROCEDENCIA -------------------------------: "
          + datosSession.findElement(Constantes.SES_CANAL).getText());
      conn.setRequestProperty(Constantes.HEADER_ACCEPT,
          Constantes.VALOR_CONTENT_TYPE);
      log.info(mensajeLog + "3.3 inputRequest " + input);
      OutputStream os = conn.getOutputStream();
      os.write(input.getBytes("UTF-8"));
      os.flush();
      bufferedReader = new BufferedReader(new InputStreamReader(
          conn.getInputStream(), "UTF-8"));
      String output;
      String resultado = "";
      while ((output = bufferedReader.readLine()) != null) {
        resultado += output;
      }
      log.info(mensajeLog + "3.4 resultado json " + resultado);
      result = JSONUtil.json2Xml(resultado);

    } catch (Exception e) {
      if (conn != null) {
        InputStream is = conn.getErrorStream();
        if (is != null) {
          BufferedReader bf = null;
          try {
            bf = new BufferedReader(new InputStreamReader(is, "UTF-8"));
            String output;
            StringBuilder resultado = new StringBuilder();
            while ((output = bf.readLine()) != null) {
              resultado.append(output);
            }
            log.error("Error response: " + resultado);
          } catch (Exception e2) {
            log.error("Error al obtener stream de error: ", e2);
          } finally {
            if (bf != null) {
              try {
                bf.close();
              } catch (IOException e3) {
                log.error("Error al cerrar el stream de error: ", e3);
              }
            }
          }
        }
      }
      log.error(mensajeLog + "error connectRest: ", e);
      result = Utilitarios.setearErrorGeneral(webAppAccess, metodo);
    } finally {
      if (bufferedReader != null) {
        try {
          bufferedReader.close();
        } catch (IOException e) {
          log.error("Error al cerrar el stream de entrada: ", e);
        }
      }
      if (conn != null)
        conn.disconnect();
    }
    return result;

  }

}
