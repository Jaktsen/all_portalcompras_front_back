package com.claro.services;

import static org.junit.Assert.*;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.net.URL;

import javax.naming.NamingException;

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

import com.bowstreet.util.IXml;
import com.bowstreet.util.JSONUtil;
import com.bowstreet.webapp.Variables;
import com.bowstreet.webapp.WebAppAccess;
import com.claro.services.ComprasyPagos;
import com.claro.util.Constantes;
import com.claro.util.MockJsonResponsesUtil;
import com.claro.util.PincodeKeys;
import com.claro.util.Utilitarios;
import com.claro.util.Utils;
import com.claro.util.VariablesWas;

@RunWith(MockitoJUnitRunner.class)
public class ComprasyPagosTest {
  Logger log = Logger.getLogger(ComprasyPagosTest.class);

  private LocalTestServer server = new LocalTestServer(null, null);

  String serverUrl;

  @After
  public void tearDown() throws Exception {
    server.stop();
  }

  private HttpRequestHandler myHttpRequestHandlerPivot = new HttpRequestHandler() {
    @Override
    public void handle(HttpRequest request, HttpResponse response,
        HttpContext context) throws HttpException, IOException {
      String uri = request.getRequestLine().getUri();
      response.setHeader("Content-type", "text/xml;charset=UTF-8");
      String responseJson = MockJsonResponsesUtil
          .readMockJson(MockJsonResponsesUtil.mockPivot);
      // if (uri.contains("ok")) {
      // responseJson = responseJson.replace("${codigoRespuesta}", CODIGO_OK);
      // responseJson = responseJson.replace("${mensajeRespuesta}", MENSAJE_OK);
      // }
      // else if (uri.contains("error")) {
      // responseJson = responseJson.replace("${codigoRespuesta}",
      // CODIGO_ERROR);
      // responseJson = responseJson.replace("${mensajeRespuesta}",
      // MENSAJE_ERROR);
      // } else if (uri.contains("500")) {
      // response.setEntity(new StringEntity("<root>Error</root>"));
      // response.setStatusCode(500);
      // return;
      // }
      response.setEntity(new StringEntity(responseJson, "UTF-8"));
    }
  };

  @Before
  public void setUp() throws Exception {
    server.start();
    server.register("/pivot/*", myHttpRequestHandlerPivot);
    serverUrl = "http:/" + server.getServiceAddress();
    String port = server.getServiceAddress().getPort() + "";
  }

  @InjectMocks
  ComprasyPagos comprasyPagos;

  @Mock
  Utils utils;

  @Spy
  IXml result;
  @Spy
  IXml response;
  @Spy
  IXml body;
  @Spy
  IXml pincodeEncriptado;

  @Test
  public void decryptPincodeForMiClaroVideoAndMiClaroMusicaShouldUseAES() {
    PincodeKeys keys = new PincodeKeys();
    keys.setKey("u65K#3Aa$627bk");
    keys.setSalt("x95Z@689q97w$c9");
    String data = "6nF4s37LB*k%tPoS^ajk";
    String encryptData = Utilitarios
        .encriptarAES128(data, keys, "[LOG_PREFIX]");
    log.info(encryptData);
    String codigoCategoria = "13";

    when(utils.getPincodeKeys(Mockito.anyString(), Mockito.anyString()))
        .thenReturn(keys);

    when(result.findElement(Mockito.anyString())).thenReturn(response);
    when(response.findElement(Mockito.anyString())).thenReturn(body);
    when(pincodeEncriptado.getText()).thenReturn(encryptData);

    Mockito.doAnswer(new Answer() {
      @Override
      public Object answer(InvocationOnMock invocation) throws Throwable {
        String data = (String) invocation.getArguments()[0];
        System.out.println("data: " + data);
        if (data.equals(Constantes.MESSAGE_PINCODE_ENCRIPTADO)) {
          System.out.println("encriptado 1");
          return pincodeEncriptado;
        }
        return null;
      }
    }).when(body).findElement(Mockito.anyString());

    String decryptedText = comprasyPagos.decryptPincode("mensajeLog", result,
        codigoCategoria, null);
    assertEquals(data, decryptedText);
  }

  @Test
  public void decryptPincodeForMiClaroVideoAndMiClaroMusicaWithoutEncryptedCodeShouldNotDecryptAtAll() {
    PincodeKeys keys = new PincodeKeys();
    keys.setKey("u65K#3Aa$627bk");
    keys.setSalt("x95Z@689q97w$c9");
    String data = "6nF4s37LB*k%tPoS^ajk";
    String encryptData = Utilitarios.encriptarAES128(data, keys, "");
    log.info(encryptData);
    String codigoCategoria = "13";

    when(result.findElement(Mockito.anyString())).thenReturn(response);
    when(response.findElement(Mockito.anyString())).thenReturn(body);
    when(pincodeEncriptado.getText()).thenReturn(Constantes.VALOR_VACIO);

    Mockito.doAnswer(new Answer() {
      @Override
      public Object answer(InvocationOnMock invocation) throws Throwable {
        String data = (String) invocation.getArguments()[0];
        System.out.println("data: " + data);
        if (data.equals(Constantes.MESSAGE_PINCODE_ENCRIPTADO)) {
          System.out.println("encriptado 1");
          return pincodeEncriptado;
        }
        return null;
      }
    }).when(body).findElement(Mockito.anyString());

    String decryptedText = comprasyPagos.decryptPincode("mensajeLog", result,
        codigoCategoria, null);
    assertEquals(Constantes.VALOR_VACIO, decryptedText);
  }

  @Test
  public void decryptPincodeWithNullCodigoCategoriaShouldNotDecryptAtAll() {
    PincodeKeys keys = new PincodeKeys();
    keys.setKey("u65K#3Aa$627bk");
    keys.setSalt("x95Z@689q97w$c9");
    String data = "6nF4s37LB*k%tPoS^ajk";
    String encryptData = Utilitarios.encriptarAES128(data, keys, "");
    log.info(encryptData);
    String codigoCategoria = null;

    String decryptedText = comprasyPagos.decryptPincode("mensajeLog", result,
        codigoCategoria, null);
    assertEquals(Constantes.VALOR_VACIO, decryptedText);
  }

  @Test
  public void decryptPincodeWithEmptyCodigoCategoriaShouldNotDecryptAtAll() {
    PincodeKeys keys = new PincodeKeys();
    keys.setKey("u65K#3Aa$627bk");
    keys.setSalt("x95Z@689q97w$c9");
    String data = "6nF4s37LB*k%tPoS^ajk";
    String encryptData = Utilitarios.encriptarAES128(data, keys, "");
    log.info(encryptData);
    String codigoCategoria = Constantes.VALOR_VACIO;

    String decryptedText = comprasyPagos.decryptPincode("mensajeLog", result,
        codigoCategoria, null);
    assertEquals(Constantes.VALOR_VACIO, decryptedText);
  }

  @Test
  public void decryptPincodeForMiClaroVideoAndMiClaroMusicaWitNullEncryptedCodeShouldNotDecryptAtAll() {
    PincodeKeys keys = new PincodeKeys();
    keys.setKey("u65K#3Aa$627bk");
    keys.setSalt("x95Z@689q97w$c9");
    String data = "6nF4s37LB*k%tPoS^ajk";
    String encryptData = Utilitarios.encriptarAES128(data, keys, "");
    log.info(encryptData);
    String codigoCategoria = "13";

    when(result.findElement(Mockito.anyString())).thenReturn(response);
    when(response.findElement(Mockito.anyString())).thenReturn(body);

    Mockito.doAnswer(new Answer() {
      @Override
      public Object answer(InvocationOnMock invocation) throws Throwable {
        String data = (String) invocation.getArguments()[0];
        System.out.println("data: " + data);
        if (data.equals(Constantes.MESSAGE_PINCODE_ENCRIPTADO)) {
          System.out.println("encriptado 1");
          return null;
        }
        return null;
      }
    }).when(body).findElement(Mockito.anyString());

    String decryptedText = comprasyPagos.decryptPincode("mensajeLog", result,
        codigoCategoria, null);
    assertEquals(Constantes.VALOR_VACIO, decryptedText);
  }

  @Test
  public void decryptPincodeForCategoryWithoutKeysShouldNotDecryptAtAll() {
    PincodeKeys keys = new PincodeKeys();
    keys.setKey("u65K#3Aa$627bk");
    keys.setSalt("x95Z@689q97w$c9");
    String data = "6nF4s37LB*k%tPoS^ajk";
    String encryptData = Utilitarios.encriptarAES128(data, keys, "");
    log.info(encryptData);
    String codigoCategoria = "1";

    when(utils.getPincodeKeys(Mockito.anyString(), Mockito.anyString()))
        .thenReturn(null);
    when(result.findElement(Mockito.anyString())).thenReturn(response);
    when(response.findElement(Mockito.anyString())).thenReturn(body);
    when(pincodeEncriptado.getText()).thenReturn(encryptData);

    Mockito.doAnswer(new Answer() {
      @Override
      public Object answer(InvocationOnMock invocation) throws Throwable {
        String data = (String) invocation.getArguments()[0];
        System.out.println("data: " + data);
        if (data.equals(Constantes.MESSAGE_PINCODE_ENCRIPTADO)) {
          System.out.println("encriptado 1");
          return pincodeEncriptado;
        }
        return null;
      }
    }).when(body).findElement(Mockito.anyString());

    String decryptedText = comprasyPagos.decryptPincode("mensajeLog", result,
        codigoCategoria, null);
    assertEquals(Constantes.VALOR_VACIO, decryptedText);
  }

  @Test
  public void queryPivot() throws IOException, NamingException {

    log.info("=======================Inicio: queryPivot ");
    VariablesWas.CONSTANTE_PIVOT_URL_DEFAULT_VALUE = serverUrl + "/pivot/ok";

    IXml connResult = Mockito.mock(IXml.class);
    IXml messageResponse = Mockito.mock(IXml.class);
    IXml responseBody = Mockito.mock(IXml.class);
    IXml consultarLineaResponse = Mockito.mock(IXml.class);
    IXml rptConsulta = Mockito.mock(IXml.class);
    Mockito.when(connResult.findElement(Constantes.RESPONSE_MESSAGE_RESPONSE))
        .thenReturn(messageResponse);
    Mockito.when(messageResponse.findElement(Constantes.RESPONSE_BODY))
        .thenReturn(responseBody);
    Mockito.when(
        responseBody
            .findElement(Constantes.RESPONSE_CONSULTARLINEACUENTARESPONSE))
        .thenReturn(consultarLineaResponse);
    Mockito.when(
        consultarLineaResponse.findElement(Constantes.RESPONSE_RPTACONSULTA))
        .thenReturn(rptConsulta);
    String pivotRpta = "rpta";
    Mockito.when(rptConsulta.getText()).thenReturn(pivotRpta);

    Mockito.when(
        utils.connectRest(Mockito.any(URL.class), Mockito.anyString(),
            Mockito.anyString(), Mockito.any(WebAppAccess.class))).thenReturn(
        connResult);

    IXml idTransaccion = Mockito.mock(IXml.class);
    Mockito.when(idTransaccion.getText()).thenReturn("idTx");
    IXml idSesion = Mockito.mock(IXml.class);
    Mockito.when(idSesion.getText()).thenReturn("idSs");
    IXml ip = Mockito.mock(IXml.class);
    // Mockito.when(ip.getText()).thenReturn("127.0.0.1");
    IXml canal = Mockito.mock(IXml.class);
    Mockito.when(canal.getText()).thenReturn("canal");

    IXml datosSesion = Mockito.mock(IXml.class);
    Mockito.when(datosSesion.findElement(Constantes.SES_ID_TRANSACCION))
        .thenReturn(idTransaccion);
    Mockito.when(datosSesion.findElement(Constantes.SES_ID_TRANSACCION_UNICO))
        .thenReturn(idSesion);
    Mockito.when(datosSesion.findElement(Constantes.SES_WS_IP)).thenReturn(ip);
    Mockito.when(datosSesion.findElement(Constantes.SES_CANAL)).thenReturn(
        canal);

    Variables variables = Mockito.mock(Variables.class);
    Mockito.when(variables.getXml(Constantes.VAR_DATOS_SESION)).thenReturn(
        datosSesion);

    WebAppAccess webAppAccess = Mockito.mock(WebAppAccess.class);
    Mockito.when(webAppAccess.getVariables()).thenReturn(variables);

    String result = comprasyPagos.queryPivot(webAppAccess, "966789703");
    assertEquals(pivotRpta, result);

    log.info("=======================Fin: queryPivot ");
  }
}
