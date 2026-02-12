package com.claro.services;

import static org.junit.Assert.*;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.net.URLDecoder;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

import javax.naming.NamingException;
import javax.portlet.PortletConfig;
import javax.portlet.PortletContext;
import javax.portlet.PortletRequest;
import javax.portlet.RenderRequest;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletRequestWrapper;
import javax.servlet.http.HttpServletResponse;

import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.entity.StringEntity;
import org.apache.http.localserver.LocalTestServer;
import org.apache.http.protocol.HttpContext;
import org.apache.http.protocol.HttpRequestHandler;
import org.apache.log4j.BasicConfigurator;
import org.apache.log4j.Logger;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.junit.MockitoJUnitRunner;
import org.mockito.stubbing.Answer;

import sun.misc.BASE64Encoder;

import com.bowstreet.ibmportal.PortalUtil;
import com.bowstreet.util.IXml;
import com.bowstreet.webapp.Variables;
import com.bowstreet.webapp.WebAppAccess;
import com.claro.domain.CryptMethods;
import com.claro.domain.MiClaroAppDataBean;
import com.claro.domain.MiClaroAppLineTypes;
import com.claro.util.Constantes;
import com.claro.util.MockJsonResponsesUtil;
import com.claro.util.Utilitarios;
import com.claro.util.UtilitariosTest;
import com.claro.util.VariablesWas;
import com.ibm.portal.portlet.Constants;

@RunWith(MockitoJUnitRunner.class)
public class ComprasRootTest {
  Logger log = Logger.getLogger(ComprasRootTest.class);

  @Mock
  HttpServletRequest httpRequest;

  @Mock
  PortletRequest portletRequest;

  @Mock
  WebAppAccess webAppAccess;

  @Mock
  Variables variables;

  @Spy
  IXml datosSesionElement;

  @Spy
  IXml lineaActualElement;

  ComprasRoot comprasRoot = null;

  @Before
  public void setUp() throws Exception {
    comprasRoot = new ComprasRoot();
  }

  @Test
  public void testMCWMasivoMovilAutenticado() {
    String fakeKeyOK = "123456789abcdefghi000000000";
    comprasRoot.setMiClaroAppEncryptionMethod(CryptMethods.DES);
    String textoOscuro = Utilitarios.encriptar("M|51974794467|1",
        fakeKeyOK.getBytes());
    textoOscuro = URLDecoder.decode(textoOscuro);
    MiClaroAppDataBean data = comprasRoot.parseData(textoOscuro,
        Constantes.MICLAROWEB_CANAL, fakeKeyOK);
    assertNotNull(data);
    assertEquals("0", data.getAdmin());
    assertTrue(data.isLogin());
    assertEquals("51974794467", data.getIdentifier());
    assertEquals(MiClaroAppLineTypes.M, data.getLineType());
  }

  @Test
  public void testMCWMasivoMovilFormatoIncorrecto() {
    String fakeKeyOK = "123456789abcdefghi000000000";
    comprasRoot.setMiClaroAppEncryptionMethod(CryptMethods.DES);
    String textoOscuro = Utilitarios.encriptar("M|51974794|1",
        fakeKeyOK.getBytes());
    textoOscuro = URLDecoder.decode(textoOscuro);
    MiClaroAppDataBean data = comprasRoot.parseData(textoOscuro,
        Constantes.MICLAROWEB_CANAL, fakeKeyOK);
    assertNull(data);
  }

  @Test
  public void testMCWMasivoMovilEmpty() {
    String fakeKeyOK = "123456789abcdefghi000000000";
    comprasRoot.setMiClaroAppEncryptionMethod(CryptMethods.DES);
    String textoOscuro = Utilitarios.encriptar("M||1", fakeKeyOK.getBytes());
    textoOscuro = URLDecoder.decode(textoOscuro);
    MiClaroAppDataBean data = comprasRoot.parseData(textoOscuro,
        Constantes.MICLAROWEB_CANAL, fakeKeyOK);
    assertNull(data);
  }

  @Test
  public void testMCWMasivoFijoNoAutenticado() {
    String fakeKeyOK = "123456789abcdefghi000000000";
    comprasRoot.setMiClaroAppEncryptionMethod(CryptMethods.DES);
    String textoOscuro = Utilitarios.encriptar("F|5187444679|1",
        fakeKeyOK.getBytes());
    textoOscuro = URLDecoder.decode(textoOscuro);
    MiClaroAppDataBean data = comprasRoot.parseData(textoOscuro,
        Constantes.MICLAROWEB_CANAL, fakeKeyOK);
    assertNotNull(data);
    assertEquals("0", data.getAdmin());
    assertTrue(data.isLogin());
    assertEquals("5187444679", data.getIdentifier());
    assertEquals(MiClaroAppLineTypes.F, data.getLineType());
  }

  @Test
  public void testMCWCorporativoMovilAutenticadoYAdmin() {
    String fakeKeyOK = "123456789abcdefghi000000000";
    comprasRoot.setMiClaroAppEncryptionMethod(CryptMethods.DES);
    String textoOscuro = Utilitarios.encriptar("M|51974794467|1|1",
        fakeKeyOK.getBytes());
    textoOscuro = URLDecoder.decode(textoOscuro);
    MiClaroAppDataBean data = comprasRoot.parseData(textoOscuro,
        Constantes.MICLARO_CORPORATIVO_CANAL, fakeKeyOK);
    assertNotNull(data);
    assertEquals("1", data.getAdmin());
    assertTrue(data.isLogin());
    assertEquals("51974794467", data.getIdentifier());
    assertEquals(MiClaroAppLineTypes.M, data.getLineType());
  }

  @Test
  public void leerData3DES() {
    String fakeKeyOK = "123456789abcdefghi000000000";
    comprasRoot.setMiClaroAppEncryptionMethod(CryptMethods.DES);

    String textoOscuro = Utilitarios.encriptar("M|51974794467|1",
        fakeKeyOK.getBytes());
    log.info("texto oscuro: " + textoOscuro);
    textoOscuro = URLDecoder.decode(textoOscuro);
    MiClaroAppDataBean data = comprasRoot
        .parseData(textoOscuro, "3", fakeKeyOK);
    assertEquals(data.getIdentifier(), "51974794467");
    assertEquals(MiClaroAppLineTypes.M, data.getLineType());
    assertEquals(true, data.isLogin());

    // identifier vacío
    textoOscuro = Utilitarios.encriptar("F||1", fakeKeyOK.getBytes());
    log.info("texto oscuro: " + textoOscuro);
    textoOscuro = URLDecoder.decode(textoOscuro);
    data = comprasRoot.parseData(textoOscuro, "3", fakeKeyOK);
    log.info(data);
    assertNull(data);

    textoOscuro = Utilitarios
        .encriptar("M|51974794467|0", fakeKeyOK.getBytes());
    log.info("texto oscuro: " + textoOscuro);
    textoOscuro = URLDecoder.decode(textoOscuro);
    data = comprasRoot.parseData(textoOscuro, "3", fakeKeyOK);
    assertEquals(data.getIdentifier(), "51974794467");
    assertEquals(MiClaroAppLineTypes.M, data.getLineType());
    assertEquals(false, data.isLogin());

    textoOscuro = Utilitarios
        .encriptar("F|51974794467|0", fakeKeyOK.getBytes());
    log.info("texto oscuro: " + textoOscuro);
    textoOscuro = URLDecoder.decode(textoOscuro);
    data = comprasRoot.parseData(textoOscuro, "3", fakeKeyOK);
    assertEquals(data.getIdentifier(), "51974794467");
    assertEquals(MiClaroAppLineTypes.F, data.getLineType());
    assertEquals(false, data.isLogin());

    textoOscuro = Utilitarios.encriptar("F|51974794467|sdf|0",
        fakeKeyOK.getBytes());
    log.info("texto oscuro: " + textoOscuro);
    textoOscuro = URLDecoder.decode(textoOscuro);
    data = comprasRoot.parseData(textoOscuro, "3", fakeKeyOK);
    assertNull(data);

    textoOscuro = Utilitarios.encriptar("F519747944670", fakeKeyOK.getBytes());
    log.info("texto oscuro: " + textoOscuro);
    textoOscuro = URLDecoder.decode(textoOscuro);
    data = comprasRoot.parseData(textoOscuro, "3", fakeKeyOK);
    assertNull(data);

    // identifier no tiene 11 digitos
    textoOscuro = Utilitarios.encriptar("F|4301072|1", fakeKeyOK.getBytes());
    log.info("texto oscuro: " + textoOscuro);
    textoOscuro = URLDecoder.decode(textoOscuro);
    data = comprasRoot.parseData(textoOscuro, "3", fakeKeyOK);
    assertNull(data);

    // unsupported line type
    textoOscuro = Utilitarios
        .encriptar("H|51974794467|1", fakeKeyOK.getBytes());
    log.info("texto oscuro: " + textoOscuro);
    textoOscuro = URLDecoder.decode(textoOscuro);
    data = comprasRoot.parseData(textoOscuro, "3", fakeKeyOK);
    assertNull(data);
    // unsupported login type
    textoOscuro = Utilitarios.encriptar("F|51974794467|yu",
        fakeKeyOK.getBytes());
    log.info("texto oscuro: " + textoOscuro);
    textoOscuro = URLDecoder.decode(textoOscuro);
    data = comprasRoot.parseData(textoOscuro, "3", fakeKeyOK);
    assertNull(data);

    textoOscuro = Utilitarios.encriptar("F|519747944670", fakeKeyOK.getBytes());
    log.info("texto oscuro: " + textoOscuro);
    textoOscuro = URLDecoder.decode(textoOscuro);
    data = comprasRoot.parseData(textoOscuro, "3", fakeKeyOK);
    assertNull(data);

    // desencriptacion retorna nulo debido a que se usa una llave incorrecta
    textoOscuro = Utilitarios.encriptar("F|519747944670|1",
        fakeKeyOK.getBytes());
    log.info("texto oscuro: " + textoOscuro);
    textoOscuro = URLDecoder.decode(textoOscuro);
    // cuidado con este codigo
    // comprasRoot.setMiclaroAppCryptKey("123","3",fakeKeyOK);
    // cuidado con este codigo
    data = comprasRoot.parseData(textoOscuro, "3", fakeKeyOK);
    // assertNull(data);
  }

  @Test(expected = RuntimeException.class)
  public void leerDataWrongKeySize() {
    String fakeKeyOK = "123456789";
    comprasRoot.setMiClaroAppEncryptionMethod(CryptMethods.DES);

    Utilitarios.encriptar("M|51974794467|1", fakeKeyOK.getBytes());

  }

  @Test
  public void testMCWCorporativoNonAdminWillReturnNullObject() {
    String fakeKeyOK = "123456789abcdefghi000000000";
    comprasRoot.setMiClaroAppEncryptionMethod(CryptMethods.DES);
    String textoOscuro = Utilitarios.encriptar("M|51974794467|1|0",
        fakeKeyOK.getBytes());
    textoOscuro = URLDecoder.decode(textoOscuro);
    MiClaroAppDataBean data = comprasRoot.parseData(textoOscuro,
        Constantes.MICLARO_CORPORATIVO_CANAL, fakeKeyOK);
    assertNotNull(data);
    assertEquals(data.getIdentifier(), "51974794467");
    assertEquals(MiClaroAppLineTypes.M, data.getLineType());
    assertEquals(true, data.isLogin());
    assertEquals("0", data.getAdmin());
  }

  @Test
  public void testMCWCorporativoAdminFlagFormatoNoValidoWillReturnNullObject() {
    String fakeKeyOK = "123456789abcdefghi000000000";
    comprasRoot.setMiClaroAppEncryptionMethod(CryptMethods.DES);
    String textoOscuro = Utilitarios.encriptar("M|51974794467|1|9",
        fakeKeyOK.getBytes());
    textoOscuro = URLDecoder.decode(textoOscuro);
    MiClaroAppDataBean data = comprasRoot.parseData(textoOscuro,
        Constantes.MICLARO_CORPORATIVO_CANAL, fakeKeyOK);
    assertNull(data);
  }

  @Test
  public void testErrorDesencriptacionWhenDataIsGibberishWillReturnNullObject() {
    String fakeKeyOK = "12345600";
    comprasRoot.setMiClaroAppEncryptionMethod(CryptMethods.DES);
    MiClaroAppDataBean data = comprasRoot.parseData("das32324234",
        Constantes.MICLARO_CORPORATIVO_CANAL, fakeKeyOK);
    assertNull(data);
  }

  @Test
  public void testErrorDesencriptacionWhenDataIsEmptyStringWillReturnNullObject() {
    String fakeKeyOK = "123456789abcdefghi000000000";
    comprasRoot.setMiClaroAppEncryptionMethod(CryptMethods.DES);
    String textoOscuro = Utilitarios.encriptar("  ", fakeKeyOK.getBytes());
    textoOscuro = URLDecoder.decode(textoOscuro);
    MiClaroAppDataBean data = comprasRoot.parseData(textoOscuro,
        Constantes.MICLARO_CORPORATIVO_CANAL, fakeKeyOK);
    assertNull(data);
  }

  @Test
  public void testErrorLoginIsNull() {
    String fakeKeyOK = "123456789abcdefghi000000000";
    comprasRoot.setMiClaroAppEncryptionMethod(CryptMethods.DES);
    String textoOscuro = Utilitarios.encriptar("1|51888888888|  ",
        fakeKeyOK.getBytes());
    textoOscuro = URLDecoder.decode(textoOscuro);
    MiClaroAppDataBean data = comprasRoot.parseData(textoOscuro,
        Constantes.MICLAROWEB_CANAL, fakeKeyOK);
    assertNull(data);
  }

  @Test
  public void testRedirectURLGivenDevAndHeader1Set() {
    String msisdnHeader = "51942680930";
    String numero = msisdnHeader.substring(2, msisdnHeader.length());
    int flagRoot = 1;
    String msisdnHeader2 = "";
    String admin = "1";
    String serverName = "serverName";
    String canal = "1";
    String flagRecarga = "0";
    boolean isDevEnabled = true;
    String url = comprasRoot.getRedirectURL(msisdnHeader, msisdnHeader2, admin,
        flagRoot, serverName, canal, flagRecarga, isDevEnabled, "0", "0");
    log.info("url redirect: " + url);
    assertNotNull(url);
    assertEquals(String.format(Constantes.REDIRECT_URL_AUTHENTICATED_DEV
        + Constantes.REDIRECT_DETAIL_LOCATION_URL, numero, flagRoot, canal,
        flagRecarga, admin, "0", "0"), url);
  }

  @Test
  public void testRedirectURLGivenProdAndHeader2Set() {
    String msisdnHeader = "";
    int flagRoot = 1;
    String msisdnHeader2 = "51942680930";
    String numero = msisdnHeader2.substring(2, msisdnHeader2.length());
    String admin = "0";
    String serverName = "serverName";
    String canal = "8";
    String flagRecarga = "1";
    boolean isDevEnabled = false;
    String url = comprasRoot.getRedirectURL(msisdnHeader, msisdnHeader2, admin,
        flagRoot, serverName, canal, flagRecarga, isDevEnabled, "0", "0");
    log.info(url);
    assertNotNull(url);
    assertEquals(String.format(Constantes.REDIRECT_URL_AUTHENTICATED_PROD
        + Constantes.REDIRECT_DETAIL_LOCATION_URL, serverName, numero,
        flagRoot, canal, flagRecarga, admin, "0", "0"), url);
  }

  @Test
  public void testRedirectURLGivenProdAndNoHeaderSet() {
    String msisdnHeader = "";
    int flagRoot = 1;
    String msisdnHeader2 = "";
    String numero = "";
    String admin = "0";
    String serverName = "serverName";
    String canal = "8";
    String flagRecarga = "1";
    boolean isDevEnabled = false;
    String url = comprasRoot.getRedirectURL(msisdnHeader, msisdnHeader2, admin,
        flagRoot, serverName, canal, flagRecarga, isDevEnabled, "0", "0");
    log.info(url);
    assertNotNull(url);
    assertEquals(String.format(Constantes.REDIRECT_URL_AUTHENTICATED_PROD
        + Constantes.REDIRECT_DETAIL_LOCATION_URL, serverName, numero,
        flagRoot, canal, flagRecarga, admin, "0", "0"), url);
  }

  @Test
  public void testRedirectURLGivenDevAndHeader2AndChannel2() {
    String msisdnHeader = "";
    int flagRoot = 1;
    String msisdnHeader2 = "942680930";
    String numero = msisdnHeader2.substring(2, msisdnHeader2.length());
    String admin = "0";
    String serverName = "serverName";
    String canal = "2";
    String flagRecarga = "1";
    boolean isDevEnabled = true;
    String url = comprasRoot.getRedirectURL(msisdnHeader, msisdnHeader2, admin,
        flagRoot, serverName, canal, flagRecarga, isDevEnabled, "0", "0");
    log.info(url);
    assertNotNull(url);
    assertEquals(String.format(Constantes.REDIRECT_URL_AUTHENTICATED_DEV
        + Constantes.REDIRECT_DETAIL_LOCATION_URL, numero, flagRoot, canal,
        flagRecarga, admin, "0", "0"), url);
  }

  @Test
  public void testRedirectURLGivenDevAndHeader1AndChannel4() {
    String msisdnHeader = "942680930";
    String numero = msisdnHeader.substring(2, msisdnHeader.length());
    int flagRoot = 1;
    String msisdnHeader2 = "";
    String admin = "0";
    String serverName = "serverName";
    String canal = "4";
    String flagRecarga = "1";
    boolean isDevEnabled = true;
    String url = comprasRoot.getRedirectURL(msisdnHeader, msisdnHeader2, admin,
        flagRoot, serverName, canal, flagRecarga, isDevEnabled, "0", "0");
    log.info(url);
    assertNotNull(url);
    assertEquals(String.format(Constantes.REDIRECT_URL_AUTHENTICATED_ALT_DEV
        + Constantes.REDIRECT_DETAIL_LOCATION_URL, numero, flagRoot, canal,
        flagRecarga, admin, "0", "0"), url);
  }

  @Test
  public void testRedirectURLGivenDevAndHeader1AndChannelCorporativo() {
    String msisdnHeader = "942680930";
    String numero = msisdnHeader.substring(2, msisdnHeader.length());
    int flagRoot = 1;
    String msisdnHeader2 = "";
    String admin = "0";
    String serverName = "serverName";
    String canal = "9";
    String flagRecarga = "1";
    boolean isDevEnabled = true;
    String url = comprasRoot.getRedirectURL(msisdnHeader, msisdnHeader2, admin,
        flagRoot, serverName, canal, flagRecarga, isDevEnabled, "0", "0");
    log.info(url);
    assertNotNull(url);
    assertEquals(String.format(Constantes.REDIRECT_URL_AUTHENTICATED_CORPO_DEV
        + Constantes.REDIRECT_DETAIL_LOCATION_URL, numero, flagRoot, canal,
        flagRecarga, admin, "0", "0"), url);
  }

  @Test
  public void testRedirectURLGivenProdAndHeaderNull() {
    String msisdnHeader = null;
    int flagRoot = 1;
    String numero = "";
    String msisdnHeader2 = null;
    String admin = "0";
    String serverName = "serverName";
    String canal = "9";
    String flagRecarga = "1";
    boolean isDevEnabled = false;
    String url = comprasRoot.getRedirectURL(msisdnHeader, msisdnHeader2, admin,
        flagRoot, serverName, canal, flagRecarga, isDevEnabled, "0", "0");
    log.info(url);
    assertNotNull(url);
    assertEquals(String.format(Constantes.REDIRECT_URL_AUTHENTICATED_PROD
        + Constantes.REDIRECT_DETAIL_LOCATION_URL, serverName, numero,
        flagRoot, canal, flagRecarga, admin, "0", "0"), url);
  }

  @Test
  public void getEncryptionKeyTest() {
    String canal = "3";
    Map<String, String> encryptionKeys = new HashMap<String, String>();

    if (encryptionKeys.size() == 0) {
      encryptionKeys.put(Constantes.MICLARO_CORPORATIVO_CANAL,
          VariablesWas.getConstanteEncryptionKeyMCWCorporativo());
      encryptionKeys.put(Constantes.MICLAROWEB_CANAL,
          VariablesWas.getConstanteEncryptionKeyMCWMasivo());
      encryptionKeys.put(Constantes.MICLAROAPP_CANAL,
          VariablesWas.getConstanteEncryptionKeyMiClaroApp());

    }

    String encripted = comprasRoot.getEncryptionKey(canal);
    log.info("Encriptado: " + encripted);
  }

  /*
   * @Test public void afterCompras() { HttpServletRequest request =
   * Mockito.mock(HttpServletRequest.class);
   * when(request.getHeader("x-up-calling-line-id")).thenReturn("51952337751");
   * when(webAppAccess.getHttpServletRequest()).thenReturn(request);
   * 
   * log.info("headersq: " + request.toString());
   * 
   * try { comprasRoot.afterCompras(webAppAccess); } catch (NamingException e) {
   * log.error(e.getMessage(), e); } }
   */

}
