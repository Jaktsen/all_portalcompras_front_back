package com.claro.util;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.when;

import java.io.IOException;

import org.apache.log4j.BasicConfigurator;
import org.apache.log4j.Logger;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.MockitoJUnitRunner;

import com.bowstreet.util.IXml;
import com.claro.domain.BodyRequest;

@RunWith(MockitoJUnitRunner.class)
public class UtilsTest {
  Logger log = Logger.getLogger(UtilsTest.class);

  Utils utils = new Utils();
  @Spy
  IXml datosSesion;
  @Spy
  IXml element;

  @Captor
  ArgumentCaptor<String> idSesionGenerated;

  @Test
  public void isRechargeFeatureEnabledTest() {
    when(datosSesion.findElement(Mockito.anyString())).thenReturn(element);
    when(element.getText()).thenReturn("1", "0");

    assertEquals(true, utils.isRechargeFeatureEnabled(datosSesion));
    assertEquals(false, utils.isRechargeFeatureEnabled(datosSesion));

    when(datosSesion.findElement(Mockito.anyString())).thenReturn(null);
    assertEquals(false, utils.isRechargeFeatureEnabled(datosSesion));

  }

  @Test
  public void parseRechargeQueryStringTest() {

    assertEquals("1", utils.parseRechargeQueryString("1"));
    assertEquals("1", utils.parseRechargeQueryString(" 1 "));
    assertEquals("1", utils.parseRechargeQueryString(" 1"));
    assertEquals("1", utils.parseRechargeQueryString("1 "));
    assertEquals("1", utils.parseRechargeQueryString("1        "));
    assertEquals("0", utils.parseRechargeQueryString("1   3     "));
    assertEquals("0", utils.parseRechargeQueryString(null));
  }

  @Test
  public void setBodyRequestUniqueTransactionIdSuccessful() {

    when(datosSesion.findElement(Mockito.anyString())).thenReturn(element);
    String idSesion = "1234567890";
    when(element.getText()).thenReturn(idSesion);

    BodyRequest bodyRequest = new BodyRequest();
    String result = utils.setBodyRequestSessionId(datosSesion, bodyRequest);
    assertEquals(bodyRequest.getIdSesion(), result);
  }

  @Test
  public void initiateUniqueTransactionIdWhenSuccessful() {

    Utils utilsOriginal = new Utils();
    Utils utils = Mockito.spy(utilsOriginal);
    String idSesion = "1234567890123";

    Mockito
        .doReturn(idSesion)
        .when(utils)
        .setSafelySessionVariableItem(Mockito.any(IXml.class),
            Mockito.anyString(), Mockito.anyString());

    // when(datosSesion.findElement(Mockito.anyString())).thenReturn(element);
    // Mockito.doNothing().when(element).setText(Mockito.anyString());
    // when(element.getText()).thenReturn(idSesion);
    // assertEquals(idSesion, utils.initiateUniqueTransactionId(datosSesion));
    // Mockito.verify(utils).setSafelySessionVariableItem(Mockito.any(IXml.class),
    // Mockito.anyString(), idSesionGenerated.capture());

    String result = utils.startAndSaveSessionID(datosSesion);
    log.info("result: " + result);
    assertNotNull(result);
    // assertEquals(idSesionGenerated.getValue(), result);

  }

  @Test
  public void getSafelySessionVariableItemWhenFoundElementIsNullReturnsEmptyString() {

    when(datosSesion.findElement(Mockito.anyString())).thenReturn(null);
    String idSesion = "1234567890";
    assertEquals(Constantes.VALOR_VACIO, utils.getSafelySessionVariableItem(
        datosSesion, Constantes.SES_ID_TRANSACCION_UNICO));
  }

  @Test
  public void getSafelySessionVariableItemWhenSuccessful() {

    when(datosSesion.findElement(Mockito.anyString())).thenReturn(element);
    String idSesion = "1234567890";
    when(element.getText()).thenReturn(idSesion);
    assertEquals(idSesion, utils.getSafelySessionVariableItem(datosSesion,
        Constantes.SES_ID_TRANSACCION_UNICO));
  }

  @Test
  public void getSafelySessionVariableItemWhenDatosSesionNullReturnsEmptyString() {
    assertEquals(Constantes.VALOR_VACIO, utils.getSafelySessionVariableItem(
        null, Constantes.SES_ID_TRANSACCION_UNICO));
  }

  @Test
  public void setSafelySessionVariableItemWhenSuccessful() {

    when(datosSesion.findElement(Mockito.anyString())).thenReturn(element);
    Mockito.doNothing().when(element).setText(Mockito.anyString());
    String idSesion = "1234567890";
    when(element.getText()).thenReturn(idSesion);
    assertEquals(idSesion, utils.setSafelySessionVariableItem(datosSesion,
        Constantes.SES_ID_TRANSACCION_UNICO, idSesion));
  }

  @Test
  public void setSafelySessionVariableItemWhenDatosSesionElementIsNotFound() {

    when(datosSesion.findElement(Mockito.anyString())).thenReturn(null);
    String idSesion = "1234567890";
    assertEquals(Constantes.VALOR_VACIO, utils.setSafelySessionVariableItem(
        datosSesion, Constantes.SES_ID_TRANSACCION_UNICO, idSesion));
  }

  @Test
  public void storeOriginalLine_Success() throws IOException {

    when(datosSesion.findElement(Mockito.anyString())).thenReturn(element);
    Mockito.doNothing().when(element).setText(Mockito.anyString());

    Utils utils = new Utils();

    String msisdnHeader = "51974794467";
    String msisdnHeader2 = "";
    when(element.getText()).thenReturn("1234567", msisdnHeader);

    assertEquals(msisdnHeader,
        utils.storeOriginalLine(datosSesion, msisdnHeader, msisdnHeader2));

    msisdnHeader = "574794467";
    msisdnHeader2 = "51974794478";
    when(element.getText()).thenReturn("46b6c36e-d830-4c63-ad8d-195a51e5261d",
        msisdnHeader2);
    assertEquals(msisdnHeader2,
        utils.storeOriginalLine(datosSesion, msisdnHeader, msisdnHeader2));

    msisdnHeader = "31";
    msisdnHeader2 = "456";
    when(element.getText()).thenReturn("46b6c36e-d830-4c63-ad8d-195a51e5261d",
        Constantes.VALOR_VACIO);

    assertEquals(Constantes.VALOR_VACIO,
        utils.storeOriginalLine(datosSesion, msisdnHeader, msisdnHeader2));

    msisdnHeader = "";
    msisdnHeader2 = "";
    when(element.getText()).thenReturn("23243-d830-4c63-ad8d-195a51e5261d",
        Constantes.VALOR_VACIO);

    assertEquals(Constantes.VALOR_VACIO,
        utils.storeOriginalLine(datosSesion, msisdnHeader, msisdnHeader2));

    msisdnHeader = null;
    msisdnHeader2 = null;
    when(element.getText()).thenReturn("43434-d830-4c63-ad8d-195a51e5261d",
        Constantes.VALOR_VACIO);
    assertEquals(Constantes.VALOR_VACIO,
        utils.storeOriginalLine(datosSesion, msisdnHeader, msisdnHeader2));
  }

  @Test
  public void storeOriginalLine_Error() throws IOException {

    when(datosSesion.findElement(Mockito.anyString())).thenReturn(null);

    Utils utils = new Utils();

    String msisdnHeader = "51974794467";
    String msisdnHeader2 = "";

    assertEquals(Constantes.VALOR_VACIO,
        utils.storeOriginalLine(datosSesion, msisdnHeader, msisdnHeader2));

  }
}
