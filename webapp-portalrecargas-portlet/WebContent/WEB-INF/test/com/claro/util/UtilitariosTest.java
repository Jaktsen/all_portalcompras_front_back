package com.claro.util;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.when;

import java.io.IOException;

import org.apache.log4j.BasicConfigurator;
import org.apache.log4j.Logger;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.junit.MockitoJUnitRunner;
import org.mockito.stubbing.Answer;

import com.bowstreet.util.IXml;
import com.bowstreet.webapp.Variables;
import com.bowstreet.webapp.WebAppAccess;
import com.claro.domain.MessageResponse;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

@RunWith(MockitoJUnitRunner.class)
public class UtilitariosTest {
  Logger log = Logger.getLogger(UtilitariosTest.class);

  @Captor
  ArgumentCaptor<String> inputCapture;

  @Mock
  WebAppAccess webAppAccess;
  @Mock
  Variables variables;
  @Spy
  IXml datosSesion;
  @Spy
  IXml element;

  @Mock
  Utils utils;

  @Test
  public void obtenerMensajeLogWhenSessionIdExistsReturnsMessageLogWithIt() {
    String operacion = "read Btooom!";
    when(webAppAccess.getVariables()).thenReturn(variables);
    when(variables.getXml(Mockito.anyString())).thenReturn(datosSesion);
    when(datosSesion.findElement(Mockito.anyString())).thenReturn(element);
    when(element.getText()).thenReturn("b4f5f6fb-39b8-42cf-9f4e");
    String result = Utilitarios.obtenerMensajeLog(webAppAccess, operacion);
    log.info(result);
    assertNotNull(result);

  }

  @Test
  public void testEncriptar() {

    String codigoEncriptar = "12|345|67";
    byte[] llaveDescencriptar = "123456789123456789123456789".getBytes();
    String result = Utilitarios.encriptar(codigoEncriptar, llaveDescencriptar);
    String claro = Utilitarios.desencriptarEncode(result, llaveDescencriptar);
    assertEquals(codigoEncriptar, claro);

    codigoEncriptar = "Oma|r Barb|oza";
    llaveDescencriptar = "LlaveDesencriptacionPortalComprasClaro".getBytes();
    result = Utilitarios.encriptar(codigoEncriptar, llaveDescencriptar);
    claro = Utilitarios.desencriptarEncode(result, llaveDescencriptar);
    assertEquals(codigoEncriptar, claro);

  }

  @Test
  public void testDesencriptar() {
    String encrypted = "U8DFWS2yXOjmZSd4OjP6Uw%3D%3D";
    String result = Utilitarios.desencriptarEncode(encrypted,
        "123456789123456789123456789".getBytes());
    assertEquals(result, "Omar Barboza");
    log.info("result: " + result);

    encrypted = "kwY1L9X5r2Y5ckdSYWFcug%3D%3D";
    result = Utilitarios.desencriptarEncode(encrypted,
        "123456789123456789123456789".getBytes());
    assertEquals(result, "M|51974794467|1");
    log.info("result: " + result);
  }

  @Test(expected = RuntimeException.class)
  public void testEncriptarErrorWrongKeySize() {
    String codigoEncriptar = "12|345|67";
    byte[] llaveDescencriptar = "123456789".getBytes();
    String result = Utilitarios.encriptar(codigoEncriptar, llaveDescencriptar);
  }

  @Test
  public void testDesEncriptarErrorException() {
    String codigoDesEncriptar = null;

    byte[] llaveDescencriptar = "\u0048\u0065\u006C\u006C\u006F".getBytes();
    String result = Utilitarios.desencriptarEncode(codigoDesEncriptar,
        llaveDescencriptar);
    assertNull(result);
  }

  @Test
  public void AESEncrypt() {
    PincodeKeys keys = new PincodeKeys();
    keys.setKey("M1Cl4r021L0g1n");
    keys.setSalt("S@1TM1Cl4r02@21");
    String data = "random text 2332332 2123123123";
    assertEquals(
        data,
        Utilitarios.desencriptarAES128(
            Utilitarios.encriptarAES128(data, keys, ""), keys, ""));
    data = "EZub5..KbDyj/4GcL=Z:giB?},8;-u";
    assertEquals(
        data,
        Utilitarios.desencriptarAES128(
            Utilitarios.encriptarAES128(data, keys, ""), keys, ""));
    data = "G#=%#yQX,?ierKB#32Yerv3!5KGh&g";
    assertEquals(
        data,
        Utilitarios.desencriptarAES128(
            Utilitarios.encriptarAES128(data, keys, ""), keys, ""));
    data = "Xiq5w?:VAN}Rz,tKZzAV#.eE$cPLt{";
    assertEquals(
        data,
        Utilitarios.desencriptarAES128(
            Utilitarios.encriptarAES128(data, keys, ""), keys, ""));
    data = "9i=&7CpbzcEfNt&_FxBpPAv6r+Ee33";
    assertEquals(
        data,
        Utilitarios.desencriptarAES128(
            Utilitarios.encriptarAES128(data, keys, ""), keys, ""));
    data = "?3KDr?.fWd-gQi[$tbp#Ae3)hP4r9z";
    assertEquals(
        data,
        Utilitarios.desencriptarAES128(
            Utilitarios.encriptarAES128(data, keys, ""), keys, ""));
    data = "]w2AG%&6S4}(v(HAMSJZ:hK}jV*3.u";
    assertEquals(
        data,
        Utilitarios.desencriptarAES128(
            Utilitarios.encriptarAES128(data, keys, ""), keys, ""));
    data = "n2%}7G%c!D/8n[K/}nAmny5Um-j_rb";
    assertEquals(
        data,
        Utilitarios.desencriptarAES128(
            Utilitarios.encriptarAES128(data, keys, ""), keys, ""));
    data = "g;8j4U&+{a][pD7E;Q,5cj!/#WF&,Z";
    assertEquals(
        data,
        Utilitarios.desencriptarAES128(
            Utilitarios.encriptarAES128(data, keys, ""), keys, ""));
    data = "96&]&nt_Xy3m*)#&[VDm_/GPmhSDXj";
    assertEquals(
        data,
        Utilitarios.desencriptarAES128(
            Utilitarios.encriptarAES128(data, keys, ""), keys, ""));
    data = "@#8g,D*m[LcGf9g{LM#:4GC@Uw6z3n";
    assertEquals(
        data,
        Utilitarios.desencriptarAES128(
            Utilitarios.encriptarAES128(data, keys, ""), keys, ""));

  }

  @Test
  public void test() {
    PincodeKeys keys = new PincodeKeys();
    keys.setKey("u65K#3Aa$627ac");
    keys.setSalt("x95Z@689q97w$de");
    String data = "2389JXHU";
    String encriptado = Utilitarios.encriptarAES128(data, keys, "");
    String clear = Utilitarios.desencriptarAES128(encriptado, keys, "");
    assertEquals(data, clear);
    System.out.println(encriptado);
    System.out.println(data);

  }

  @Test
  public void getValueOrEmptyString() {
    String testValue = null;
    assertEquals(Constantes.VALOR_VACIO,
        Utilitarios.getValueOrEmptyString(testValue));
    testValue = "abc";
    assertEquals(testValue, Utilitarios.getValueOrEmptyString(testValue));
    testValue = "  ";
    assertEquals(testValue, Utilitarios.getValueOrEmptyString(testValue));
    testValue = "";
    assertEquals(testValue, Utilitarios.getValueOrEmptyString(testValue));
  }

  @Test
  public void isValid() {
    assertFalse(Utilitarios.isValid(""));
    assertFalse(Utilitarios.isValid(null));
    assertTrue(Utilitarios.isValid("xskakal"));
  }

  @Test
  public void isEmailValid() {
    assertTrue(Utilitarios.isEmailValid("mail@gmail.com"));
    assertFalse(Utilitarios.isEmailValid("mailgmail.com"));
    assertFalse(Utilitarios.isEmailValid(null));
    assertFalse(Utilitarios.isEmailValid("   "));
    assertFalse(Utilitarios.isEmailValid(""));
  }

  @Test
  public void setearResponseObtenerTipoCliente() throws JsonParseException,
      JsonMappingException, IOException {

    when(webAppAccess.getVariables()).thenReturn(variables);
    when(variables.getXml(Mockito.anyString())).thenReturn(datosSesion);

    IXml resultElement = Mockito.mock(IXml.class);
    IXml msisdnContainerElement = Mockito.mock(IXml.class);
    IXml msisdnElement = Mockito.mock(IXml.class);
    IXml result = Mockito.mock(IXml.class);
    when(result.findElement(Mockito.anyString())).thenReturn(resultElement);
    when(resultElement.findElement(Mockito.anyString())).thenReturn(
        resultElement);
    when(resultElement.cloneElement()).thenReturn(msisdnContainerElement);

    when(msisdnContainerElement.findElement("msisdn"))
        .thenReturn(msisdnElement);
    String msisdn = "966789703";
    when(msisdnElement.getText()).thenReturn(msisdn);

    Answer<String> answer = new Answer<String>() {
      public String answer(InvocationOnMock invocation) throws Throwable {
        return invocation.getArgument(1);
      }
    };

    Utils utilitario = Mockito.mock(Utils.class);
    IXml response = Mockito.mock(IXml.class);
    when(utilitario.convertJson2Xml(Mockito.anyString())).thenReturn(response);
    when(
        utilitario.getSafelySessionVariableItem(Mockito.any(IXml.class),
            Mockito.anyString())).thenAnswer(answer);

    String idRespuestaDatosLinea = "0";
    IXml resultado = Utilitarios.setearResponseObtenerTipoCliente(webAppAccess,
        result, idRespuestaDatosLinea, utilitario);

    Mockito.verify(utilitario).convertJson2Xml(inputCapture.capture());

    ObjectMapper mapper = new ObjectMapper();
    MessageResponse res = mapper.readValue(inputCapture.getValue(),
        MessageResponse.class);
    assertEquals(Constantes.QUERY_PIVOT_LINETYPE, res.getBodyResponse()
        .getBodyDefaultResponse().getBodyValueResponse().getPivot());
    assertEquals(msisdn, res.getBodyResponse().getBodyDefaultResponse()
        .getBodyValueResponse().getMsisdn());
    assertEquals(Constantes.SES_PLAN, res.getBodyResponse()
        .getBodyDefaultResponse().getBodyValueResponse().getPlanRoaming());
    assertEquals(Constantes.SES_TIPO_CLIENTE, res.getBodyResponse()
        .getBodyDefaultResponse().getBodyValueResponse().getTipoCliente());
    assertEquals(Constantes.SES_TIPO_LINEA, res.getBodyResponse()
        .getBodyDefaultResponse().getBodyValueResponse().getTipoLinea());
    assertTrue(Integer.parseInt(idRespuestaDatosLinea) == res.getBodyResponse()
        .getBodyDefaultResponse().getBodyValueResponse().getIdRespuesta());
    assertEquals(Constantes.SES_COD_PLAN_COMERCIAL, res.getBodyResponse()
        .getBodyDefaultResponse().getBodyValueResponse()
        .getCodigoPlanComercial());
    assertEquals(Constantes.SES_COD_PLAN_TARIFARIO, res.getBodyResponse()
        .getBodyDefaultResponse().getBodyValueResponse()
        .getCodigoPlanTarifario());
    assertEquals(Constantes.SES_CODIGO_BLOQUEO, res.getBodyResponse()
        .getBodyDefaultResponse().getBodyValueResponse().getCodigoBloqueo());
    assertEquals(Constantes.SES_CSIDPUB, res.getBodyResponse()
        .getBodyDefaultResponse().getBodyValueResponse().getCsIdPub());
    assertEquals(Constantes.VALOR_MENSAJE_EXITO, res.getBodyResponse()
        .getBodyDefaultResponse().getBodyValueResponse().getMensaje());
    assertTrue(res.getBodyResponse().getBodyDefaultResponse()
        .getBodyValueResponse().getEmailClaro());
    assertNotNull(resultado);

  }

  @Test
  public void setearResponseObtenerTipoClienteCorreoClaroNull()
      throws JsonParseException, JsonMappingException, IOException {

    when(webAppAccess.getVariables()).thenReturn(variables);
    when(variables.getXml(Mockito.anyString())).thenReturn(datosSesion);

    IXml resultElement = Mockito.mock(IXml.class);
    IXml msisdnContainerElement = Mockito.mock(IXml.class);
    IXml msisdnElement = Mockito.mock(IXml.class);
    IXml result = Mockito.mock(IXml.class);
    when(result.findElement(Mockito.anyString())).thenReturn(resultElement);
    when(resultElement.findElement(Mockito.anyString())).thenReturn(
        resultElement);
    when(resultElement.cloneElement()).thenReturn(msisdnContainerElement);

    when(msisdnContainerElement.findElement("msisdn"))
        .thenReturn(msisdnElement);
    String msisdn = "966789703";
    when(msisdnElement.getText()).thenReturn(msisdn);

    Answer<String> answer = new Answer<String>() {
      public String answer(InvocationOnMock invocation) throws Throwable {
        String itemLabel = invocation.getArgument(1);
        String result = itemLabel;
        if (itemLabel.equalsIgnoreCase(Constantes.SES_EMAIL_CLARO)) {
          result = null;
        }
        return result;
      }
    };

    Utils utilitario = Mockito.mock(Utils.class);
    IXml response = Mockito.mock(IXml.class);
    when(utilitario.convertJson2Xml(Mockito.anyString())).thenReturn(response);
    when(
        utilitario.getSafelySessionVariableItem(Mockito.any(IXml.class),
            Mockito.anyString())).thenAnswer(answer);

    String idRespuestaDatosLinea = "0";
    IXml resultado = Utilitarios.setearResponseObtenerTipoCliente(webAppAccess,
        result, idRespuestaDatosLinea, utilitario);

    Mockito.verify(utilitario).convertJson2Xml(inputCapture.capture());

    ObjectMapper mapper = new ObjectMapper();
    MessageResponse res = mapper.readValue(inputCapture.getValue(),
        MessageResponse.class);
    assertEquals(Constantes.QUERY_PIVOT_LINETYPE, res.getBodyResponse()
        .getBodyDefaultResponse().getBodyValueResponse().getPivot());
    assertEquals(msisdn, res.getBodyResponse().getBodyDefaultResponse()
        .getBodyValueResponse().getMsisdn());
    assertEquals(Constantes.SES_PLAN, res.getBodyResponse()
        .getBodyDefaultResponse().getBodyValueResponse().getPlanRoaming());
    assertEquals(Constantes.SES_TIPO_CLIENTE, res.getBodyResponse()
        .getBodyDefaultResponse().getBodyValueResponse().getTipoCliente());
    assertEquals(Constantes.SES_TIPO_LINEA, res.getBodyResponse()
        .getBodyDefaultResponse().getBodyValueResponse().getTipoLinea());
    assertTrue(Integer.parseInt(idRespuestaDatosLinea) == res.getBodyResponse()
        .getBodyDefaultResponse().getBodyValueResponse().getIdRespuesta());
    assertEquals(Constantes.SES_COD_PLAN_COMERCIAL, res.getBodyResponse()
        .getBodyDefaultResponse().getBodyValueResponse()
        .getCodigoPlanComercial());
    assertEquals(Constantes.SES_COD_PLAN_TARIFARIO, res.getBodyResponse()
        .getBodyDefaultResponse().getBodyValueResponse()
        .getCodigoPlanTarifario());
    assertEquals(Constantes.SES_CODIGO_BLOQUEO, res.getBodyResponse()
        .getBodyDefaultResponse().getBodyValueResponse().getCodigoBloqueo());
    assertEquals(Constantes.SES_CSIDPUB, res.getBodyResponse()
        .getBodyDefaultResponse().getBodyValueResponse().getCsIdPub());
    assertEquals(Constantes.VALOR_MENSAJE_EXITO, res.getBodyResponse()
        .getBodyDefaultResponse().getBodyValueResponse().getMensaje());
    assertFalse(res.getBodyResponse().getBodyDefaultResponse()
        .getBodyValueResponse().getEmailClaro());
    assertNotNull(resultado);

  }

}
