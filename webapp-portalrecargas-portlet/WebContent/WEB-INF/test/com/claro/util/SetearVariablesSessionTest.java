package com.claro.util;

import static org.junit.Assert.*;
import static org.mockito.Mockito.when;

import org.apache.log4j.BasicConfigurator;
import org.apache.log4j.Logger;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.MockitoJUnitRunner;

import com.bowstreet.util.IXml;

@RunWith(MockitoJUnitRunner.class)
public class SetearVariablesSessionTest {
  Logger log = Logger.getLogger(SetearVariablesSessionTest.class);

  @Spy
  IXml datosSesion;
  @Spy
  IXml datosdeLinea;

  @Spy
  IXml element;
  @Spy
  IXml elementCanal;
  @Spy
  IXml elementLineaBeneficiaria;
  @Spy
  IXml elementLineaPagadora;
  @Spy
  IXml elementIdProductoServicio;
  @Spy
  IXml datosLineaElementPrepagoCode;
  @Spy
  IXml datosLineaElementTMCode;
  @Spy
  IXml datosSesionElementPrepagoCode;
  @Spy
  IXml datosSesionElementTMCode;
  @Spy
  IXml datosSesionGenericElement;
  @Spy
  IXml datosLineaGenericElement;

  SetearVariablesSession setearVariablesSession = new SetearVariablesSession();

  String lineaPagadoraSesion;
  String lineaActualSesion;
  String datosLineaElementPrepagoCodeText;
  String datosLineaElementTMCodeText;

  public void prepareMocks(boolean makeError) {
    when(datosSesion.findElement(Constantes.LINEA_ORIGINAL)).thenReturn(
        elementLineaPagadora);
    when(elementLineaPagadora.getText()).thenReturn(lineaPagadoraSesion);
    when(datosSesion.findElement(Constantes.SES_ID_PRODUCTO_SERVICIO))
        .thenReturn(elementIdProductoServicio);
    when(elementIdProductoServicio.getText()).thenReturn(lineaActualSesion);

    when(datosSesion.findElement(Constantes.LINEA_ORIGINAL_PLAN_PREPAGO))
        .thenReturn(datosSesionElementPrepagoCode);
    Mockito.doNothing().when(datosSesionElementPrepagoCode)
        .setText(Mockito.anyString());

    when(datosSesion.findElement(Constantes.LINEA_ORIGINAL_PLAN_TMCODE))
        .thenReturn(datosSesionElementTMCode);
    Mockito.doNothing().when(datosSesionElementTMCode)
        .setText(Mockito.anyString());

    when(datosdeLinea.findElement(Constantes.SES_COD_PLAN_COMERCIAL))
        .thenReturn(makeError ? null : datosLineaElementPrepagoCode);
    when(datosdeLinea.findElement(Constantes.SES_COD_PLAN_TARIFARIO))
        .thenReturn(makeError ? null : datosLineaElementTMCode);

    if (!makeError) {
      when(datosLineaElementPrepagoCode.getText()).thenReturn(
          datosLineaElementPrepagoCodeText);
      when(datosLineaElementTMCode.getText()).thenReturn(
          datosLineaElementTMCodeText);
    }
  }

  // @Test
  // public void
  // setSessionVariableDatosLineaToDatosSesionWhenGeneralExceptionThenEmptyStringWillBeStored(){
  // String MOCK_LABEL = "MOCK_LABEL";
  // assertEquals(Constantes.VALOR_VACIO,
  // setearVariablesSession.setSessionVariableDatosLineaToDatosSesionSafely(datosSesion,
  // null, MOCK_LABEL));
  // }
  @Test
  public void setSessionVariableDatosLineaToDatosSesionWhenDatosLineaElementBringsDataThenItsValueWillBeStored() {
    when(datosSesion.findElement(Mockito.anyString())).thenReturn(
        datosSesionGenericElement);
    when(datosdeLinea.findElement(Mockito.anyString())).thenReturn(
        datosLineaGenericElement);
    String MOCK_VALUE = "MOCK_VALUE";
    when(datosLineaGenericElement.getText()).thenReturn(MOCK_VALUE);
    Mockito.doNothing().when(datosSesionGenericElement)
        .setText(Mockito.anyString());

    String MOCK_LABEL = "MOCK_LABEL";
    assertEquals(MOCK_VALUE,
        setearVariablesSession.setSessionVariableDatosLineaToDatosSesionSafely(
            datosSesion, datosdeLinea, MOCK_LABEL));
  }

  @Test
  public void setSessionVariableDatosLineaToDatosSesionWhenDatosLineaElementIsNullThenEmptyStringWillBeStored() {
    when(datosSesion.findElement(Mockito.anyString())).thenReturn(
        datosSesionGenericElement);
    when(datosdeLinea.findElement(Mockito.anyString())).thenReturn(null);
    Mockito.doNothing().when(datosSesionGenericElement)
        .setText(Mockito.anyString());

    String MOCK_LABEL = "MOCK_LABEL";
    assertEquals(Constantes.VALOR_VACIO,
        setearVariablesSession.setSessionVariableDatosLineaToDatosSesionSafely(
            datosSesion, datosdeLinea, MOCK_LABEL));
  }

  @Test
  public void saveOriginLineAdditionalDataWhenIsEqualToCurrentLineThenWeTakeValuesFromDatosDeLineaForPlanesPrepagoTMCode() {
    datosLineaElementPrepagoCodeText = "datosLineaElementPrepagoCodeText";
    datosLineaElementTMCodeText = "datosLineaElementTMCodeText";
    lineaPagadoraSesion = "51974794467";
    lineaActualSesion = "51974794467";
    prepareMocks(false);
    String result = setearVariablesSession.saveOriginLineAdditionalData(
        datosSesion, datosdeLinea);
    assertEquals(datosLineaElementPrepagoCodeText + Constantes.SEPARADOR_COMMA
        + datosLineaElementTMCodeText, result);
  }

  @Test
  public void saveOriginLineAdditionalDataWhenErrorGeneralThenDoesNothingAndReturnsEmptyString() {
    datosLineaElementPrepagoCodeText = "datosLineaElementPrepagoCodeText";
    datosLineaElementTMCodeText = "datosLineaElementTMCodeText";
    lineaPagadoraSesion = "51974794467";
    lineaActualSesion = "51974794467";
    when(datosSesion.findElement(Constantes.LINEA_ORIGINAL)).thenReturn(
        elementLineaPagadora);
    when(elementLineaPagadora.getText()).thenReturn(null);
    when(datosSesion.findElement(Constantes.SES_ID_PRODUCTO_SERVICIO))
        .thenReturn(elementIdProductoServicio);
    when(elementIdProductoServicio.getText()).thenReturn(null);

    String result = setearVariablesSession.saveOriginLineAdditionalData(
        datosSesion, datosdeLinea);
    assertEquals(Constantes.VALOR_VACIO, result);
  }

  @Test
  public void saveOriginLineAdditionalDataWhenIsEqualToCurrentLineAndDatosLineaProducesErrorThenWeSaveEmptyPlanesPrepagoTMCode() {
    datosLineaElementPrepagoCodeText = "datosLineaElementPrepagoCodeText";
    datosLineaElementTMCodeText = "datosLineaElementTMCodeText";
    lineaPagadoraSesion = "51974794467";
    lineaActualSesion = "51974794467";
    prepareMocks(true);

    String result = setearVariablesSession.saveOriginLineAdditionalData(
        datosSesion, datosdeLinea);
    assertEquals(Constantes.SEPARADOR_COMMA, result);
  }

  @Test
  public void saveOriginLineAdditionalDataWhenIsNotEqualToCurrentLineThenReturnsEmptyStringAndDoesNothing() {
    datosLineaElementPrepagoCodeText = "datosLineaElementPrepagoCodeText";
    datosLineaElementTMCodeText = "datosLineaElementTMCodeText";
    lineaPagadoraSesion = "51974794467";
    lineaActualSesion = "51974794443";
    when(datosSesion.findElement(Constantes.LINEA_ORIGINAL)).thenReturn(
        elementLineaPagadora);
    when(elementLineaPagadora.getText()).thenReturn(lineaPagadoraSesion);
    when(datosSesion.findElement(Constantes.SES_ID_PRODUCTO_SERVICIO))
        .thenReturn(elementIdProductoServicio);
    when(elementIdProductoServicio.getText()).thenReturn(lineaActualSesion);
    String result = setearVariablesSession.saveOriginLineAdditionalData(
        datosSesion, datosdeLinea);
    assertEquals(Constantes.VALOR_VACIO, result);
  }

  @Test
  public void saveOriginLineAdditionalDataWhenLineaOriginalAndLineaActualsonNulasThenReturnsEmptyStringAndDoesNothing() {
    datosLineaElementPrepagoCodeText = "datosLineaElementPrepagoCodeText";
    datosLineaElementTMCodeText = "datosLineaElementTMCodeText";
    lineaPagadoraSesion = "51974794467";
    lineaActualSesion = "51974794443";
    when(datosSesion.findElement(Constantes.LINEA_ORIGINAL)).thenReturn(null);
    when(datosSesion.findElement(Constantes.SES_ID_PRODUCTO_SERVICIO))
        .thenReturn(null);
    String result = setearVariablesSession.saveOriginLineAdditionalData(
        datosSesion, datosdeLinea);
    assertEquals(Constantes.VALOR_VACIO, result);
  }

  @Test
  public void saveOriginLineAdditionalDataWhenLineaOriginalConValorAndLineaActualNulaThenReturnsEmptyStringAndDoesNothing() {
    datosLineaElementPrepagoCodeText = "datosLineaElementPrepagoCodeText";
    datosLineaElementTMCodeText = "datosLineaElementTMCodeText";
    lineaPagadoraSesion = "51974794467";
    lineaActualSesion = "51974794443";
    when(datosSesion.findElement(Constantes.LINEA_ORIGINAL)).thenReturn(
        elementLineaPagadora);
    when(elementLineaPagadora.getText()).thenReturn(lineaPagadoraSesion);
    when(datosSesion.findElement(Constantes.SES_ID_PRODUCTO_SERVICIO))
        .thenReturn(null);
    String result = setearVariablesSession.saveOriginLineAdditionalData(
        datosSesion, datosdeLinea);
    assertEquals(Constantes.VALOR_VACIO, result);
  }
}
