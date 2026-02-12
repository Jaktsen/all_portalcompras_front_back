package com.claro.services;

import static org.junit.Assert.*;

import org.apache.log4j.BasicConfigurator;
import org.apache.log4j.Logger;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.MockitoJUnitRunner;

import com.bowstreet.util.IXml;
import com.bowstreet.webapp.Variables;
import com.bowstreet.webapp.WebAppAccess;
import com.claro.domain.ParamComprasyPagos;
import com.claro.util.Constantes;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class ConsultasComprasTest {
  Logger log = Logger.getLogger(ComprasRootTest.class);

  ConsultasCompras consultasCompras;

  @Mock
  WebAppAccess webAppAccess;
  @Mock
  Variables variables;
  @Spy
  IXml datosSesionElement;
  @Spy
  IXml lineaActualElement;

  @Test
  public void printTriplica_CasoExitoso() {
    consultasCompras = new ConsultasCompras();
    when(webAppAccess.getVariables()).thenReturn(variables);
    when(variables.getXml(Mockito.anyString())).thenReturn(datosSesionElement);
    when(datosSesionElement.findElement(Mockito.anyString())).thenReturn(
        lineaActualElement);
    String lineaActual = "974794467";
    when(lineaActualElement.getText()).thenReturn(lineaActual);
    String triplica = "Triplica3";
    assertEquals(String.format("tiene triplica: linea %s tiene %s",
        lineaActual, triplica), consultasCompras.printTriplica(webAppAccess,
        triplica));
  }

  @Test
  public void printTriplica_CasoCuandoRetornaNul() {
    consultasCompras = new ConsultasCompras();
    when(webAppAccess.getVariables()).thenReturn(variables);
    when(variables.getXml(Mockito.anyString())).thenReturn(null);
    assertEquals(Constantes.VALOR_VACIO,
        consultasCompras.printTriplica(webAppAccess, "Triplica3"));
  }

  @Test
  public void printTriplica_CasoExitoso_EmptyStringLineaActual() {
    consultasCompras = new ConsultasCompras();
    when(webAppAccess.getVariables()).thenReturn(variables);
    when(variables.getXml(Mockito.anyString())).thenReturn(datosSesionElement);
    when(datosSesionElement.findElement(Mockito.anyString())).thenReturn(null);
    String triplica = "Triplica3";
    consultasCompras.printTriplica(webAppAccess, triplica);
    assertEquals(String.format("tiene triplica: linea %s tiene %s",
        Constantes.VALOR_VACIO, triplica), consultasCompras.printTriplica(
        webAppAccess, triplica));

  }

  @Test
  public void fillRecomendadosRequestParams() {
    consultasCompras = new ConsultasCompras();
    ParamComprasyPagos paramComprasyPagos = new ParamComprasyPagos();
    consultasCompras.fillRecomendadosRequestParams(
        Constantes.PONTIS_ENABLED_FLAG, paramComprasyPagos,
        Constantes.VALOR_BUSQUEDA_TRIPLICA);
    assertEquals(String.valueOf(Constantes.VALOR_BUSQUEDA_PONTIS),
        paramComprasyPagos.getIdCategoria());
    assertEquals(String.valueOf(Constantes.VALOR_BUSQUEDA_TRIPLICA),
        paramComprasyPagos.getCodigoCategoria());

    consultasCompras.fillRecomendadosRequestParams(
        Constantes.PONTIS_ENABLED_FLAG, paramComprasyPagos,
        Constantes.VALOR_BUSQUEDA_SOLO_OFERTAS);
    assertEquals(String.valueOf(Constantes.VALOR_BUSQUEDA_PONTIS),
        paramComprasyPagos.getIdCategoria());
    assertEquals(String.valueOf(Constantes.VALOR_BUSQUEDA_SOLO_OFERTAS),
        paramComprasyPagos.getCodigoCategoria());

    consultasCompras.fillRecomendadosRequestParams(
        Constantes.PONTIS_ENABLED_FLAG + "xxx", paramComprasyPagos,
        Constantes.VALOR_BUSQUEDA_SOLO_OFERTAS);
    assertEquals(String.valueOf(Constantes.VALOR_BUSQUEDA_SOLO_OFERTAS),
        paramComprasyPagos.getIdCategoria());
    assertEquals(String.valueOf(Constantes.VALOR_BUSQUEDA_SOLO_OFERTAS),
        paramComprasyPagos.getCodigoCategoria());

    consultasCompras.fillRecomendadosRequestParams(
        Constantes.PONTIS_ENABLED_FLAG + "xxx", paramComprasyPagos,
        Constantes.VALOR_BUSQUEDA_TRIPLICA);
    assertEquals(String.valueOf(Constantes.VALOR_BUSQUEDA_TRIPLICA),
        paramComprasyPagos.getIdCategoria());
    assertEquals(String.valueOf(Constantes.VALOR_BUSQUEDA_TRIPLICA),
        paramComprasyPagos.getCodigoCategoria());

    consultasCompras.fillRecomendadosRequestParams(null, paramComprasyPagos,
        Constantes.VALOR_BUSQUEDA_TRIPLICA);
    assertEquals(String.valueOf(Constantes.VALOR_BUSQUEDA_TRIPLICA),
        paramComprasyPagos.getIdCategoria());
    assertEquals(String.valueOf(Constantes.VALOR_BUSQUEDA_TRIPLICA),
        paramComprasyPagos.getCodigoCategoria());

    consultasCompras.fillRecomendadosRequestParams("", paramComprasyPagos,
        Constantes.VALOR_BUSQUEDA_SOLO_OFERTAS);
    assertEquals(String.valueOf(Constantes.VALOR_BUSQUEDA_SOLO_OFERTAS),
        paramComprasyPagos.getIdCategoria());
    assertEquals(String.valueOf(Constantes.VALOR_BUSQUEDA_SOLO_OFERTAS),
        paramComprasyPagos.getCodigoCategoria());
  }

  @Test
  public void getPontisEnabledStatus() {
    consultasCompras = new ConsultasCompras();
    String mensajeLog = "[Tx=111]";
    // isPontisEnabled viene con flag 1 activo
    String requestJson = "{\"msisdn\":\"51973584793\",\"codigocaptcha\":null,\"fuenteIngreso\":null,\"autenticado\":null,\"isPontisEnabled\":\"1\"}";
    String pontisEnabledStatus = consultasCompras.getPontisEnabledStatus(
        requestJson, mensajeLog);
    assertEquals(Constantes.PONTIS_ENABLED_FLAG, pontisEnabledStatus);
    // isPontisEnabled viene con flag 0 apagado
    requestJson = "{\"msisdn\":\"51973584793\",\"codigocaptcha\":null,\"fuenteIngreso\":null,\"autenticado\":null,\"isPontisEnabled\":\"0\"}";
    assertEquals(Constantes.PONTIS_DISABLED_FLAG,
        consultasCompras.getPontisEnabledStatus(requestJson, mensajeLog));
    // isPontisEnabled viene con flag diferente a 0 y 1
    requestJson = "{\"msisdn\":\"51973584793\",\"codigocaptcha\":null,\"fuenteIngreso\":null,\"autenticado\":null,\"isPontisEnabled\":\"434\"}";
    assertEquals(Constantes.PONTIS_DISABLED_FLAG,
        consultasCompras.getPontisEnabledStatus(requestJson, mensajeLog));
    // isPontisEnabled viene con otro nombre
    requestJson = "{\"msisdn\":\"51973584793\",\"codigocaptcha\":null,\"fuenteIngreso\":null,\"autenticado\":null,\"isPontisEndabled\":\"1\"}";
    assertEquals(Constantes.PONTIS_DISABLED_FLAG,
        consultasCompras.getPontisEnabledStatus(requestJson, mensajeLog));
    // isPontisEnabled no aparece en json
    requestJson = "{\"msisdn\":\"51973584793\",\"codigocaptcha\":null,\"fuenteIngreso\":null,\"autenticado\":null}";
    assertEquals(Constantes.PONTIS_DISABLED_FLAG,
        consultasCompras.getPontisEnabledStatus(requestJson, mensajeLog));

    // isPontisEnabled null
    requestJson = "{\"msisdn\":\"51973584793\",\"codigocaptcha\":null,\"fuenteIngreso\":null,\"autenticado\":null,\"isPontisEnabled\":null}";
    assertEquals(Constantes.PONTIS_DISABLED_FLAG,
        consultasCompras.getPontisEnabledStatus(requestJson, mensajeLog));
    assertEquals(Constantes.PONTIS_DISABLED_FLAG,
        consultasCompras.getPontisEnabledStatus(requestJson, mensajeLog));

  }

}
