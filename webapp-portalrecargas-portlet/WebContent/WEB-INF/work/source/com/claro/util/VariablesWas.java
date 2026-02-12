package com.claro.util;

import java.io.Serializable;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;

import org.apache.log4j.Logger;

import com.claro.pe.Propiedades;

public class VariablesWas implements Serializable {

  /**
   * jllopez
   */
  private static final long serialVersionUID = 1L;
  private static final Logger LOG = Logger.getLogger(VariablesWas.class);

  private static final String RUTA_DATA_SOURCE = "rep/dev/Generalmiclaro";
  // private static final String RUTA_DATA_SOURCE = "rep/PortalCompras";

  private static String URL_IDENTICAR_USUARIO = "com.claro.endpoint.identificarUsuario";
  private static String URL_OBTENER_DATOS_LINEA = "com.claro.endpoint.datoslinea";
  private static String URL_VALIDAR_DEGRADACION = "com.claro.endpoint.validardegradacion";
  private static String URL_OBTENER_SALDO = "com.claro.endpoint.obtenersaldo";
  private static String URL_OBTENER_CREDITO_SALDO_PRODUCTO = "com.claro.endpoint.creditosaldo";
  private static String URL_OBTENER_CATEGORIAS = "com.claro.endpoint.categorias";
  private static String URL_OBTENER_CATEGORIAS_X_PRODUCTO = "com.claro.endpoint.categoriasxproducto";
  private static String URL_OBTENER_OFERTAS_X_CATEGORIA = "com.claro.endpoint.productos";
  private static String URL_OBTENER_METODO_PAGOS = "com.claro.endpoint.metodospagos";
  private static String URL_PAGAR_PRODUCTO_COMPRA = "com.claro.endpoint.pagarcompra";
  private static String URL_INICIO_TRANSACCION_TC_TD = "com.claro.endpoint.iniciotransaccion";
  private static String URL_FIN_TRANSACCION_TC_TC = "com.claro.endpoint.fintransaccion";
  private static String URL_VALIDAR_COMPRA_ROAMING = "com.claro.endpoint.validarcompra";
  private static String URL_ENVIAR_TOKEN = "com.claro.endpoint.enviartoken";
  private static String URL_VALIDAR_TOKEN = "com.claro.endpoint.validartoken";
  private static String URL_VALIDAR_LDAP = "com.claro.endpoint.validarldap";
  private static String URL_VALIDAR_USUARIO_BLOQUEADO = "com.claro.endpoint.usubloqueado";
  private static String URL_VALIDAR_LINEA_COMPRA = "com.claro.endpoint.lineacompra";
  private static String URL_VALIDAR_ROAMING_ACTIVO = "com.claro.endpoint.roaming";
  private static String URL_ENVIAR_NOTIFICACIONES = "com.claro.endpoint.enviarnotificaciones";
  private static String URL_OBTENER_ULTIMA_RECARGA = "com.claro.endpoint.ultimarecarga";
  private static String URL_CONFIRMAR_ADELANTO = "com.claro.endpoint.confirmaradelanto";
  private static String URL_MANTENIMIENTO_FAVORITOS = "com.claro.endpoint.favoritos";

  private static String CONSTANTE_AUTORIZATION = "com.claro.endpoint.autorization";
  private static String CONSTANTE_AUTORIZATION_PORTAL = "com.claro.endpoint.autorizationportal";
  private static String CONSTANTE_VALIDAR_CAPCHA = "com.claro.compras.conf.captcha.active";
  private static String CONSTANTE_CANALES = "com.claro.endpoint.canales";
  private static String CONSTANTE_CANAL = "com.claro.endpoint.canal";
  private static String CONSTANTE_CANAL_MICLAROWEB = "com.claro.endpoint.canal.miclaroweb";

  private static String CONSTANTE_CANAL_CORPORATIVO = "com.claro.endpoint.canal.miclaroweb.corporativo";

  // Integracion corporativo
  private static String[] CONSTANTE_CANALES_DEFAULT = { "1", "2", "3", "4",
      "5", "6", "7", "8", "9" };

  private static String CONSTANTE_ADMIN = "0";

  private static String CONSTANTE_ENCRYPTION_KEY = "com.claro.key.encript.pc";
  private static String CONSTANTE_CODIGO_PORTAL = "com.claro.compras.motorpagos.codigo_portal";

  private static final String CONSTANTE_ENV_DEV = "com.claro.env.dev";
  private static final String CONSTANTE_PIVOT_URL = "com.claro.endpoint.queryPivot";
  private static final String CONSTANTE_ENCRYPTION_KEY_MICLAROAPP = "com.claro.key.encript.miclaroapp";
  private static final String CONSTANTE_ENCRYPTION_KEY_MCWMASIVO = "com.claro.key.encrypt.mcwmasivo";
  private static final String CONSTANTE_ENCRYPTION_KEY_MCWCORPORATIVO = "com.claro.key.encrypt.mcwcorporativo";
  private static final String CONSTANTE_CBIO_CONSULTARLINEACUENTA_TIPOCONSULTA = "com.claro.endpoint.consultarLineaCuenta.tipoConsulta";
  private static final String TIPOCONSULTA_CBIO_DEFAULT_VALUE = "10";

  public static String CONSTANTE_PIVOT_URL_DEFAULT_VALUE = Constantes.VALOR_VACIO;

  private static String URL_REGISTRAR_RECARGA_TC = "com.claro.endpoint.registra.recarga.tc";
  private static String URL_FINALIZAR_RECARGA_TC = "com.claro.endpoint.finalizar.recarga.tc";

  private static String CONSTANTE_AUTORIZATION_PORTAL_RECARGA = "com.claro.endpoint.autorizationportal.recarga";

  public static String getProperty(String propName) throws NamingException {
    Context varContext = new InitialContext();
    Propiedades varPropiedades = (Propiedades) varContext
        .lookup(RUTA_DATA_SOURCE);
    String varHost = (String) varPropiedades.getAttribute(propName);
    return varHost;
  }

  public static String getCodigoPortalMotorPagos() throws NamingException {
    return getProperty(CONSTANTE_CODIGO_PORTAL);
  }

  public static String getURLIdentificarUsuario() throws NamingException {
    return getProperty(URL_IDENTICAR_USUARIO);
  }

  public static String getURLObtenerDatosLinea() throws NamingException {
    return getProperty(URL_OBTENER_DATOS_LINEA);
  }

  public static String getURLValidarDegradacion() throws NamingException {
    return getProperty(URL_VALIDAR_DEGRADACION);
  }

  public static String getURLObtenerSaldo() throws NamingException {
    return getProperty(URL_OBTENER_SALDO);
  }

  public static String getURLConfirmarAdelanto() throws NamingException {
    return getProperty(URL_CONFIRMAR_ADELANTO);
  }

  public static String getURLObtenerCreditoSaldo() throws NamingException {
    return getProperty(URL_OBTENER_CREDITO_SALDO_PRODUCTO);
  }

  public static String getURLObtenerCategorias() throws NamingException {
    return getProperty(URL_OBTENER_CATEGORIAS);
  }

  public static String getURLObtenerCategoriasXproducto()
      throws NamingException {
    return getProperty(URL_OBTENER_CATEGORIAS_X_PRODUCTO);
  }

  public static String getURLObtenerProductosxCategoria()
      throws NamingException {
    return getProperty(URL_OBTENER_OFERTAS_X_CATEGORIA);
  }

  public static String getURLObtenerMediosPago() throws NamingException {
    return getProperty(URL_OBTENER_METODO_PAGOS);
  }

  public static String getURLPagarProductoCompra() throws NamingException {
    return getProperty(URL_PAGAR_PRODUCTO_COMPRA);
  }

  public static String getURLInicioTransaccionTCTD() throws NamingException {
    return getProperty(URL_INICIO_TRANSACCION_TC_TD);
  }

  public static String getURLFinTransaccionTCTD() throws NamingException {
    return getProperty(URL_FIN_TRANSACCION_TC_TC);
  }

  public static String getURLValidarCompraRoaming() throws NamingException {
    return getProperty(URL_VALIDAR_COMPRA_ROAMING);
  }

  public static String getURLEnviarToken() throws NamingException {
    return getProperty(URL_ENVIAR_TOKEN);
  }

  public static String getURLValidarToken() throws NamingException {
    return getProperty(URL_VALIDAR_TOKEN);
  }

  public static String getURLValidarLDAP() throws NamingException {
    return getProperty(URL_VALIDAR_LDAP);
  }

  public static String getURLValidarUsuarioBloqueado() throws NamingException {
    return getProperty(URL_VALIDAR_USUARIO_BLOQUEADO);
  }

  public static String getURLValidarLineaCompra() throws NamingException {
    return getProperty(URL_VALIDAR_LINEA_COMPRA);
  }

  public static String getURLValidarRoamingActivo() throws NamingException {
    return getProperty(URL_VALIDAR_ROAMING_ACTIVO);
  }

  public static String getURLEnviarNotificaciones() throws NamingException {
    return getProperty(URL_ENVIAR_NOTIFICACIONES);
  }

  public static String getConstanteAutorization() throws NamingException {
    return getProperty(CONSTANTE_AUTORIZATION);
  }

  public static String getConstanteAutorizationPortal() throws NamingException {
    try {
      return getProperty(CONSTANTE_AUTORIZATION_PORTAL);
    } catch (Exception e) {
      return Constantes.VALOR_VACIO;
    }
  }

  public static String getURLObtenerUltimaRecarga() throws NamingException {
    return getProperty(URL_OBTENER_ULTIMA_RECARGA);
  }

  public static String getConstanteCapcha() throws NamingException {
    return getProperty(CONSTANTE_VALIDAR_CAPCHA);
  }

  public static String[] getConstanteCanales() {
    try {
      String c = getProperty(CONSTANTE_CANALES);
      LOG.info(CONSTANTE_CANALES + ": " + c);
      return c != null && !c.trim().isEmpty() ? c.split(",")
          : CONSTANTE_CANALES_DEFAULT;
    } catch (NamingException e) {
      LOG.error("Error en varibles WAS: ", e);
    }
    return CONSTANTE_CANALES_DEFAULT;
  }

  public static String getConstanteEncryptionKey() throws NamingException {
    return getProperty(CONSTANTE_ENCRYPTION_KEY);
  }

  public static String getConstanteCanal() throws NamingException {
    return getProperty(CONSTANTE_CANAL);
  }

  public static String getConstanteCanalMiClaroWeb() {
    try {
      return getProperty(CONSTANTE_CANAL_MICLAROWEB);
    } catch (NamingException e) {
      return null;
    }
  }

  public static String getConstanteCanalCorporativo() {
    try {
      return getProperty(CONSTANTE_CANAL_CORPORATIVO);
    } catch (NamingException e) {
      return null;
    }
  }

  public static String getConstanteEnvDev() {
    try {
      return getProperty(CONSTANTE_ENV_DEV);
    } catch (NamingException ex) {
      return null;
    }
  }

  public static String getConstanteEncryptionKeyMiClaroApp() {
    try {
      return getProperty(CONSTANTE_ENCRYPTION_KEY_MICLAROAPP);
    } catch (NamingException ex) {
      return null;
    }
  }

  public static String getConstanteEncryptionKeyMCWMasivo() {
    try {
      return getProperty(CONSTANTE_ENCRYPTION_KEY_MCWMASIVO);
    } catch (NamingException ex) {
      return null;
    }
  }

  public static String getCBIOTipoConsulta() {
    try {
      return getProperty(CONSTANTE_CBIO_CONSULTARLINEACUENTA_TIPOCONSULTA)
          .trim();
    } catch (Exception ex) {
      return TIPOCONSULTA_CBIO_DEFAULT_VALUE;
    }
  }

  public static String getConstanteEncryptionKeyMCWCorporativo() {
    try {
      return getProperty(CONSTANTE_ENCRYPTION_KEY_MCWCORPORATIVO);
    } catch (NamingException ex) {
      return null;
    }
  }

  public static String getURLMantenimientoFavoritos() throws NamingException {
    return getProperty(URL_MANTENIMIENTO_FAVORITOS);
  }

  public static String getConstanteQueryPivotURL() {
    try {
      return getProperty(CONSTANTE_PIVOT_URL);
    } catch (NamingException ex) {
      return CONSTANTE_PIVOT_URL_DEFAULT_VALUE;
    }
  }

  public static String getConstanteAdmin() throws NamingException {
    return getProperty(CONSTANTE_ADMIN);
  }

  public static String getKeyPincode(String categoria, String logPrefix) {
    try {
      String keyProperty = "com.claro.pc.key.pincode." + categoria;
      String keyPincode = getProperty(keyProperty);
      LOG.info(logPrefix + " keyProperty: " + keyProperty);
      return keyPincode;
    } catch (Exception e) {
      return null;
    }
  }

  public static String getSaltPincode(String categoria, String logPrefix) {
    try {
      String saltProperty = "com.claro.pc.salt.pincode." + categoria;
      String saltValue = getProperty(saltProperty);
      LOG.info(logPrefix + " buscando salt pincode: " + saltProperty);
      return saltValue;
    } catch (Exception e) {
      return null;
    }
  }

  public static String getURLRegistraRecargaTC() throws NamingException {
    return getProperty(URL_REGISTRAR_RECARGA_TC);
  }

  public static String getURLfinalizarRecargaTC() throws NamingException {
    return getProperty(URL_FINALIZAR_RECARGA_TC);
  }

  public static String getConstanteAutorizationPortalRecarga()
      throws NamingException {
    try {
      return getProperty(CONSTANTE_AUTORIZATION_PORTAL_RECARGA);
    } catch (Exception e) {
      return Constantes.VALOR_VACIO;
    }
  }

}
