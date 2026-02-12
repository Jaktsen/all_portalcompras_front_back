package com.claro.util;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.when;

import org.apache.log4j.Logger;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.MockitoJUnitRunner;

import com.bowstreet.util.IXml;
import com.bowstreet.webapp.Variables;
import com.bowstreet.webapp.WebAppAccess;
import com.claro.domain.BodyIdentificadorUsuario;
import com.claro.domain.BodyRequest;
import com.claro.domain.ParamComprasyPagos;
import com.claro.util.Constantes;
import com.claro.util.CrearRequestServicios;
import com.claro.util.UtilsTest;

@RunWith(MockitoJUnitRunner.class)
public class CrearRequestServiciosTest {
  Logger log = Logger.getLogger(UtilsTest.class);

  @Spy
  IXml datosSesion;
  @Spy
  IXml element;
  @Spy
  IXml elementCanal;
  @Spy
  IXml elementFlagRecarga;
  @Spy
  IXml elementLineaBeneficiaria;
  @Spy
  IXml elementLineaPagadora;
  @Spy
  IXml elementPrepagoCode;
  @Spy
  IXml elementTMCode;
  @Spy
  IXml elementTipoLinea;
  @Spy
  IXml elementOrigen;
  @Spy
  IXml elementCodCliente;
  @Spy
  IXml elementIdAplicacionSolicitante;
  @Spy
  IXml elementContractNumber;
  @Spy
  IXml elementEmailNotificacion;
  @Spy
  IXml elementCodPlanTarifario;
  @Spy
  IXml elementCodPlanComercial;
  @Spy
  IXml elementIdProductoServicio;
  @Spy
  IXml elementPivotLinetype;
  @Spy
  IXml elementCsIdPub;
  @Spy
  IXml elementIdSesion;
  @Spy
  IXml elementCustCode;

  @Spy
  IXml elementNombres;
  @Spy
  IXml elementApellidos;
  @Spy
  IXml elementRazonSocial;
  @Spy
  IXml elementDireccion;
  @Spy
  IXml elementCiudad;

  @Spy
  IXml elementNumDoc;
  @Spy
  IXml elementTipoDoc;
  @Spy
  IXml elementEmailUsuarioClaro;

  @Spy
  IXml elementCodigoPlanTarifario;
  @Spy
  IXml elementCodigoPlanComercial;

  @Spy
  IXml elementIdProducto;
  @Spy
  IXml elementNumLinea;
  @Spy
  IXml elementIdCuenta;
  @Spy
  IXml elementIdRecibo;
  @Spy
  IXml elementTipoCliente;
  @Spy
  IXml elementTipoPermiso;

  CrearRequestServicios crearRequestServicios;

  @Before
  public void begin() {
    crearRequestServicios = new CrearRequestServicios();
  }

  @Test
  public void setLineaOriginalRetornaLineaPagadoraIgualBeneficiariaCuandoDatosSesionOriginalEsNull() {
    BodyRequest bodyRequest = new BodyRequest();
    String beneficiarioPrepagoCode = "BeneficiarioPrepagoCode";
    String beneficiarioTMCode = "BeneficiarioTMCode";
    bodyRequest.setPrepagoCode(beneficiarioPrepagoCode);
    bodyRequest.setTmCode(beneficiarioTMCode);

    String lineaBeneficiaria = "51l974794467";
    when(datosSesion.findElement(Constantes.SES_CANAL))
        .thenReturn(elementCanal);
    when(datosSesion.findElement(Constantes.LINEA_ORIGINAL)).thenReturn(
        elementLineaPagadora);
    when(elementCanal.getText()).thenReturn(Constantes.MICLAROAPP_CANAL,
        Constantes.MICLAROWEB_CANAL);
    when(elementLineaPagadora.getText()).thenReturn(null);
    when(datosSesion.findElement(Constantes.LINEA_ORIGINAL_PLAN_PREPAGO))
        .thenReturn(elementPrepagoCode);
    when(datosSesion.findElement(Constantes.LINEA_ORIGINAL_PLAN_TMCODE))
        .thenReturn(elementTMCode);
    String originalPrepagoCode = "OriginalPrepagoCode";
    String originalTMCode = "OriginalTMCode";
    when(elementPrepagoCode.getText()).thenReturn(originalPrepagoCode);
    when(elementTMCode.getText()).thenReturn(originalTMCode);

    assertEquals(lineaBeneficiaria, crearRequestServicios.setLineaOriginal(
        bodyRequest, datosSesion, lineaBeneficiaria));
    assertEquals(lineaBeneficiaria, bodyRequest.getProductoServicioPagador());
    assertEquals(beneficiarioPrepagoCode, bodyRequest.getPrepagoCodePagador());
    assertEquals(beneficiarioTMCode, bodyRequest.getTmCodePagador());
  }

  @Test
  public void setLineaOriginalRetornaLineaPagadoraConformeAlCanalDesdeDatosSesion() {
    BodyRequest bodyRequest = new BodyRequest();
    String beneficiarioPrepagoCode = "BeneficiarioPrepagoCode";
    String beneficiarioTMCode = "BeneficiarioTMCode";
    bodyRequest.setPrepagoCode(beneficiarioPrepagoCode);
    bodyRequest.setTmCode(beneficiarioTMCode);

    String lineaBeneficiaria = "51l974794467";
    String lineaPagadora = "51973584793";
    when(datosSesion.findElement(Constantes.SES_CANAL))
        .thenReturn(elementCanal);
    when(datosSesion.findElement(Constantes.LINEA_ORIGINAL)).thenReturn(
        elementLineaPagadora);

    when(datosSesion.findElement(Constantes.LINEA_ORIGINAL_PLAN_PREPAGO))
        .thenReturn(elementPrepagoCode);
    when(datosSesion.findElement(Constantes.LINEA_ORIGINAL_PLAN_TMCODE))
        .thenReturn(elementTMCode);

    when(elementCanal.getText()).thenReturn(Constantes.MICLAROAPP_CANAL,
        Constantes.MICLAROWEB_CANAL);
    when(elementLineaPagadora.getText()).thenReturn(lineaPagadora);

    String originalPrepagoCode = "OriginalPrepagoCode";
    String originalTMCode = "OriginalTMCode";
    when(elementPrepagoCode.getText()).thenReturn(originalPrepagoCode);
    when(elementTMCode.getText()).thenReturn(originalTMCode);

    // miclaroapp
    assertEquals(lineaPagadora, crearRequestServicios.setLineaOriginal(
        bodyRequest, datosSesion, lineaBeneficiaria));
    assertEquals(lineaPagadora, bodyRequest.getProductoServicioPagador());
    assertEquals(originalPrepagoCode, bodyRequest.getPrepagoCodePagador());
    assertEquals(originalTMCode, bodyRequest.getTmCodePagador());

    // miclaroweb
    assertEquals(lineaBeneficiaria, crearRequestServicios.setLineaOriginal(
        bodyRequest, datosSesion, lineaBeneficiaria));
    assertEquals(lineaBeneficiaria, bodyRequest.getProductoServicioPagador());
    assertEquals(beneficiarioPrepagoCode, bodyRequest.getPrepagoCodePagador());
    assertEquals(beneficiarioTMCode, bodyRequest.getTmCodePagador());
  }

  @Test
  public void setLineaOriginalEnErrorRetornaEnCasoDeErrorLaLineaBeneficiaria() {
    BodyRequest bodyRequest = new BodyRequest();
    String beneficiarioPrepagoCode = "BeneficiarioPrepagoCode";
    String beneficiarioTMCode = "BeneficiarioTMCode";
    bodyRequest.setPrepagoCode(beneficiarioPrepagoCode);
    bodyRequest.setTmCode(beneficiarioTMCode);

    when(datosSesion.findElement(Mockito.anyString())).thenReturn(null);
    String lineaBeneficiaria = "5132434";
    assertEquals(lineaBeneficiaria, crearRequestServicios.setLineaOriginal(
        bodyRequest, datosSesion, lineaBeneficiaria));
    assertEquals(lineaBeneficiaria, bodyRequest.getProductoServicioPagador());
    assertEquals(beneficiarioPrepagoCode, bodyRequest.getPrepagoCodePagador());
    assertEquals(beneficiarioTMCode, bodyRequest.getTmCodePagador());
  }

  @Test
  public void setLineaOriginalRetornaLineaPagadoraIgualBeneficiariaCuandoDatosSesionOriginalEsEmptyString() {
    BodyRequest bodyRequest = new BodyRequest();
    String beneficiarioPrepagoCode = "BeneficiarioPrepagoCode";
    String beneficiarioTMCode = "BeneficiarioTMCode";
    bodyRequest.setPrepagoCode(beneficiarioPrepagoCode);
    bodyRequest.setTmCode(beneficiarioTMCode);

    String lineaBeneficiaria = "51l974794467";
    when(datosSesion.findElement(Constantes.SES_CANAL))
        .thenReturn(elementCanal);
    when(datosSesion.findElement(Constantes.LINEA_ORIGINAL)).thenReturn(
        elementLineaPagadora);
    when(elementCanal.getText()).thenReturn(Constantes.MICLAROAPP_CANAL,
        Constantes.MICLAROWEB_CANAL);
    when(elementLineaPagadora.getText()).thenReturn(Constantes.VALOR_VACIO);
    when(datosSesion.findElement(Constantes.LINEA_ORIGINAL_PLAN_PREPAGO))
        .thenReturn(elementPrepagoCode);
    when(datosSesion.findElement(Constantes.LINEA_ORIGINAL_PLAN_TMCODE))
        .thenReturn(elementTMCode);
    String originalPrepagoCode = "OriginalPrepagoCode";
    String originalTMCode = "OriginalTMCode";
    when(elementPrepagoCode.getText()).thenReturn(originalPrepagoCode);
    when(elementTMCode.getText()).thenReturn(originalTMCode);

    assertEquals(lineaBeneficiaria, crearRequestServicios.setLineaOriginal(
        bodyRequest, datosSesion, lineaBeneficiaria));
    assertEquals(lineaBeneficiaria, bodyRequest.getProductoServicioPagador());
    assertEquals(beneficiarioPrepagoCode, bodyRequest.getPrepagoCodePagador());
    assertEquals(beneficiarioTMCode, bodyRequest.getTmCodePagador());
  }

  @Test
  public void bodyPagarProductoWhenTipoLineaSesionEs1() {
    BodyRequest bodyRequest = new BodyRequest();
    String beneficiarioPrepagoCode = "BeneficiarioPrepagoCode";
    String beneficiarioTMCode = "BeneficiarioTMCode";
    bodyRequest.setPrepagoCode(beneficiarioPrepagoCode);
    bodyRequest.setTmCode(beneficiarioTMCode);

    Variables variables = Mockito.mock(Variables.class);
    when(variables.getXml(Constantes.VAR_DATOS_SESION)).thenReturn(datosSesion);

    String tipoLineaSes = "1";
    String originalPrepagoCode = "OriginalPrepagoCode";
    String originalTMCode = "OriginalTMCode";
    String lineaPagadora = "51997352963";
    String origen = "BSCS";
    String codCliente = "codClienteSesion";
    String contractNumber = "0292";
    String emailNotificacion = "yurajurqu@gmail.com";
    String codPlanTarifario = "Claro60_7";
    String codPlanComercial = "18";
    String idPoductoServicio = "51966789703";
    String pivotLinetype = "1";
    String csIdPub = "csidpub";
    String idSesion = "idSesion";

    when(datosSesion.findElement(Constantes.SES_CANAL))
        .thenReturn(elementCanal);
    when(datosSesion.findElement(Constantes.SES_TIPO_LINEA)).thenReturn(
        elementTipoLinea);
    when(datosSesion.findElement(Constantes.LINEA_ORIGINAL)).thenReturn(
        elementLineaPagadora);
    when(datosSesion.findElement(Constantes.LINEA_ORIGINAL_PLAN_PREPAGO))
        .thenReturn(elementPrepagoCode);
    when(datosSesion.findElement(Constantes.LINEA_ORIGINAL_PLAN_TMCODE))
        .thenReturn(elementTMCode);
    when(datosSesion.findElement(Constantes.SES_ORIGEN)).thenReturn(
        elementOrigen);
    when(datosSesion.findElement(Constantes.SES_COD_CLIENTE)).thenReturn(
        elementCodCliente);
    when(datosSesion.findElement(Constantes.SES_CONTRACT_NUMBER)).thenReturn(
        elementContractNumber);
    when(datosSesion.findElement(Constantes.SES_EMAIL_NOTIFICACION))
        .thenReturn(elementEmailNotificacion);
    when(datosSesion.findElement(Constantes.SES_COD_PLAN_TARIFARIO))
        .thenReturn(elementCodPlanTarifario);
    when(datosSesion.findElement(Constantes.SES_COD_PLAN_COMERCIAL))
        .thenReturn(elementCodPlanComercial);
    when(datosSesion.findElement(Constantes.SES_ID_PRODUCTO_SERVICIO))
        .thenReturn(elementIdProductoServicio);
    when(datosSesion.findElement(Constantes.QUERY_PIVOT_LINETYPE)).thenReturn(
        elementPivotLinetype);
    when(datosSesion.findElement(Constantes.SES_CSIDPUB)).thenReturn(
        elementCsIdPub);
    when(datosSesion.findElement(Constantes.SES_ID_TRANSACCION_UNICO))
        .thenReturn(elementIdSesion);
    when(elementCanal.getText()).thenReturn(Constantes.MICLAROAPP_CANAL,
        Constantes.MICLAROWEB_CANAL);
    when(elementLineaPagadora.getText()).thenReturn(lineaPagadora);
    when(elementPrepagoCode.getText()).thenReturn(originalPrepagoCode);
    when(elementTMCode.getText()).thenReturn(originalTMCode);
    when(elementTipoLinea.getText()).thenReturn(tipoLineaSes);
    when(elementOrigen.getText()).thenReturn(origen);
    when(elementCodCliente.getText()).thenReturn(codCliente);
    when(elementContractNumber.getText()).thenReturn(contractNumber);
    when(elementEmailNotificacion.getText()).thenReturn(emailNotificacion);
    when(elementCodPlanTarifario.getText()).thenReturn(codPlanTarifario);
    when(elementCodPlanComercial.getText()).thenReturn(codPlanComercial);
    when(elementIdProductoServicio.getText()).thenReturn(idPoductoServicio);
    when(elementPivotLinetype.getText()).thenReturn(pivotLinetype);
    when(elementCsIdPub.getText()).thenReturn(csIdPub);
    when(elementIdSesion.getText()).thenReturn(idSesion);

    WebAppAccess webAppAccess = Mockito.mock(WebAppAccess.class);
    when(webAppAccess.getVariables()).thenReturn(variables);
    String marketActivity = "MARKET_ACTIVITY";
    String codTipoLineaParam = "codTipoLineaParamComprasYPagos";
    String idCategoriaDeCompra = "idCategoriaDeCompra";
    String claroPuntosCliente = "claroPuntosCliente";
    String idProductoDeCompra = "idProductoDeCompra";
    String idMetodoPago = "idMetodoPago";
    String notificacionURLImage = "notificacionURLImage";
    String fechaSorteoCanje = "fechaSorteoCanje";
    String asuntoCorreoCanje = "asuntoCorreoCanje";
    String textoNotificacionCorreoCanje = "textoNotificacionCorreoCanje";
    String linkCondicionesSorteo = "linkCondicionesSorteo";
    String flagFavorito = "flagFavorito";
    ParamComprasyPagos paramComprasyPagos = new ParamComprasyPagos();
    paramComprasyPagos.setMarketActivity(marketActivity);
    paramComprasyPagos.setCodTipoLinea(codTipoLineaParam);
    paramComprasyPagos.setIdCategoriaDeCompra(idCategoriaDeCompra);
    paramComprasyPagos.setClaroPuntosCliente(claroPuntosCliente);
    paramComprasyPagos.setIdProductoDeCompra(idProductoDeCompra);
    paramComprasyPagos.setIdMetodoPago(idMetodoPago);

    paramComprasyPagos.setNotificacionURLImage(notificacionURLImage);
    paramComprasyPagos.setFechaSorteoCanje(fechaSorteoCanje);
    paramComprasyPagos.setAsuntoCorreoCanje(asuntoCorreoCanje);
    paramComprasyPagos
        .setTextoNotificacionCorreoCanje(textoNotificacionCorreoCanje);
    paramComprasyPagos.setLinkCondicionesSorteo(linkCondicionesSorteo);
    paramComprasyPagos.setFlagFavorito(flagFavorito);

    BodyRequest result = crearRequestServicios.bodyPagarProducto(webAppAccess,
        bodyRequest, paramComprasyPagos);

    assertEquals(codTipoLineaParam, result.getTipoLinea());
    assertEquals(idCategoriaDeCompra, result.getIdCategoriaDeCompra());
    assertEquals(claroPuntosCliente, result.getClaroPuntosCliente());
    assertEquals(idProductoDeCompra, result.getIdProductoDeCompra());
    assertEquals(idMetodoPago, result.getIdMetodoPago());
    assertEquals(origen, result.getOrigen());
    assertEquals(codCliente, result.getCodCliente());
    assertEquals(Constantes.VALOR_ID_APLICACION_SOLICITANTE,
        result.getIdAplicacionSolicitante());
    assertEquals(contractNumber, result.getIdContrato());
    assertEquals(Constantes.VALOR_TIPO_LINEA_PREPAGO, result.getCustCode());
    assertEquals(emailNotificacion, result.getEmailNotificacion());
    assertEquals(codPlanTarifario, result.getTmCode());
    assertEquals(codPlanComercial, result.getPrepagoCode());
    assertEquals(Constantes.VALOR_ID_APLICACION_SOLICITANTE,
        result.getCodigoCanal());
    assertEquals(idPoductoServicio, result.getProductoServicioBeneficiario());
    assertEquals(lineaPagadora, result.getProductoServicioPagador());
    assertEquals(originalPrepagoCode, result.getPrepagoCodePagador());
    assertEquals(originalTMCode, result.getTmCodePagador());
    assertEquals(notificacionURLImage, result.getNotificacionURLImage());
    assertEquals(fechaSorteoCanje, result.getFechaSorteoCanje());
    assertEquals(asuntoCorreoCanje, result.getAsuntoCorreoCanje());
    assertEquals(textoNotificacionCorreoCanje,
        result.getTextoNotificacionCorreoCanje());
    assertEquals(linkCondicionesSorteo, result.getLinkCondicionesSorteo());
    assertEquals(flagFavorito, result.getFlagFavorito());
    assertEquals(pivotLinetype, result.getflagPivot());
    assertEquals(csIdPub, result.getCsIdPub());
    assertEquals(idSesion, result.getIdSesion());
    assertEquals(marketActivity, result.getMarketActivity());

  }

  @Test
  public void bodyPagarProductoWhenTipoLineaSesionNoEs1() {
    BodyRequest bodyRequest = new BodyRequest();
    String beneficiarioPrepagoCode = "BeneficiarioPrepagoCode";
    String beneficiarioTMCode = "BeneficiarioTMCode";
    bodyRequest.setPrepagoCode(beneficiarioPrepagoCode);
    bodyRequest.setTmCode(beneficiarioTMCode);

    Variables variables = Mockito.mock(Variables.class);
    when(variables.getXml(Constantes.VAR_DATOS_SESION)).thenReturn(datosSesion);

    String tipoLineaSes = "2";
    String originalPrepagoCode = "OriginalPrepagoCode";
    String originalTMCode = "OriginalTMCode";
    String lineaPagadora = "51997352963";
    String origen = "BSCS";
    String codCliente = "codClienteSesion";
    String contractNumber = "0292";
    String emailNotificacion = "yurajurqu@gmail.com";
    String codPlanTarifario = "Claro60_7";
    String codPlanComercial = "18";
    String idPoductoServicio = "51966789703";
    String pivotLinetype = "1";
    String csIdPub = "csidpub";
    String idSesion = "idSesion";
    String custCode = "custCode";

    when(datosSesion.findElement(Constantes.SES_CANAL))
        .thenReturn(elementCanal);
    when(datosSesion.findElement(Constantes.SES_TIPO_LINEA)).thenReturn(
        elementTipoLinea);
    when(datosSesion.findElement(Constantes.LINEA_ORIGINAL)).thenReturn(
        elementLineaPagadora);
    when(datosSesion.findElement(Constantes.LINEA_ORIGINAL_PLAN_PREPAGO))
        .thenReturn(elementPrepagoCode);
    when(datosSesion.findElement(Constantes.LINEA_ORIGINAL_PLAN_TMCODE))
        .thenReturn(elementTMCode);
    when(datosSesion.findElement(Constantes.SES_ORIGEN)).thenReturn(
        elementOrigen);
    when(datosSesion.findElement(Constantes.SES_COD_CLIENTE)).thenReturn(
        elementCodCliente);
    when(datosSesion.findElement(Constantes.SES_CONTRACT_NUMBER)).thenReturn(
        elementContractNumber);
    when(datosSesion.findElement(Constantes.SES_EMAIL_NOTIFICACION))
        .thenReturn(elementEmailNotificacion);
    when(datosSesion.findElement(Constantes.SES_COD_PLAN_TARIFARIO))
        .thenReturn(elementCodPlanTarifario);
    when(datosSesion.findElement(Constantes.SES_COD_PLAN_COMERCIAL))
        .thenReturn(elementCodPlanComercial);
    when(datosSesion.findElement(Constantes.SES_ID_PRODUCTO_SERVICIO))
        .thenReturn(elementIdProductoServicio);
    when(datosSesion.findElement(Constantes.QUERY_PIVOT_LINETYPE)).thenReturn(
        elementPivotLinetype);
    when(datosSesion.findElement(Constantes.SES_CSIDPUB)).thenReturn(
        elementCsIdPub);
    when(datosSesion.findElement(Constantes.SES_ID_TRANSACCION_UNICO))
        .thenReturn(elementIdSesion);
    when(datosSesion.findElement(Constantes.SES_CUST_CODE)).thenReturn(
        elementCustCode);

    when(elementCanal.getText()).thenReturn(Constantes.MICLAROAPP_CANAL,
        Constantes.MICLAROWEB_CANAL);
    when(elementLineaPagadora.getText()).thenReturn(lineaPagadora);
    when(elementPrepagoCode.getText()).thenReturn(originalPrepagoCode);
    when(elementTMCode.getText()).thenReturn(originalTMCode);
    when(elementTipoLinea.getText()).thenReturn(tipoLineaSes);
    when(elementOrigen.getText()).thenReturn(origen);
    when(elementCodCliente.getText()).thenReturn(codCliente);
    when(elementContractNumber.getText()).thenReturn(contractNumber);
    when(elementEmailNotificacion.getText()).thenReturn(emailNotificacion);
    when(elementCodPlanTarifario.getText()).thenReturn(codPlanTarifario);
    when(elementCodPlanComercial.getText()).thenReturn(codPlanComercial);
    when(elementIdProductoServicio.getText()).thenReturn(idPoductoServicio);
    when(elementPivotLinetype.getText()).thenReturn(pivotLinetype);
    when(elementCsIdPub.getText()).thenReturn(csIdPub);
    when(elementIdSesion.getText()).thenReturn(idSesion);
    when(elementCustCode.getText()).thenReturn(custCode);

    WebAppAccess webAppAccess = Mockito.mock(WebAppAccess.class);
    when(webAppAccess.getVariables()).thenReturn(variables);
    String marketActivity = "MARKET_ACTIVITY";
    String codTipoLineaParam = "codTipoLineaParamComprasYPagos";
    String idCategoriaDeCompra = "idCategoriaDeCompra";
    String claroPuntosCliente = "claroPuntosCliente";
    String idProductoDeCompra = "idProductoDeCompra";
    String idMetodoPago = "idMetodoPago";
    String notificacionURLImage = "notificacionURLImage";
    String fechaSorteoCanje = "fechaSorteoCanje";
    String asuntoCorreoCanje = "asuntoCorreoCanje";
    String textoNotificacionCorreoCanje = "textoNotificacionCorreoCanje";
    String linkCondicionesSorteo = "linkCondicionesSorteo";
    String flagFavorito = "flagFavorito";
    ParamComprasyPagos paramComprasyPagos = new ParamComprasyPagos();
    paramComprasyPagos.setMarketActivity(marketActivity);
    paramComprasyPagos.setCodTipoLinea(codTipoLineaParam);
    paramComprasyPagos.setIdCategoriaDeCompra(idCategoriaDeCompra);
    paramComprasyPagos.setClaroPuntosCliente(claroPuntosCliente);
    paramComprasyPagos.setIdProductoDeCompra(idProductoDeCompra);
    paramComprasyPagos.setIdMetodoPago(idMetodoPago);

    paramComprasyPagos.setNotificacionURLImage(notificacionURLImage);
    paramComprasyPagos.setFechaSorteoCanje(fechaSorteoCanje);
    paramComprasyPagos.setAsuntoCorreoCanje(asuntoCorreoCanje);
    paramComprasyPagos
        .setTextoNotificacionCorreoCanje(textoNotificacionCorreoCanje);
    paramComprasyPagos.setLinkCondicionesSorteo(linkCondicionesSorteo);
    paramComprasyPagos.setFlagFavorito(flagFavorito);

    BodyRequest result = crearRequestServicios.bodyPagarProducto(webAppAccess,
        bodyRequest, paramComprasyPagos);

    assertEquals(codTipoLineaParam, result.getTipoLinea());
    assertEquals(idCategoriaDeCompra, result.getIdCategoriaDeCompra());
    assertEquals(claroPuntosCliente, result.getClaroPuntosCliente());
    assertEquals(idProductoDeCompra, result.getIdProductoDeCompra());
    assertEquals(idMetodoPago, result.getIdMetodoPago());
    assertEquals(origen, result.getOrigen());
    assertEquals(codCliente, result.getCodCliente());
    assertEquals(Constantes.VALOR_ID_APLICACION_SOLICITANTE,
        result.getIdAplicacionSolicitante());
    assertEquals(contractNumber, result.getIdContrato());
    assertEquals(custCode, result.getCustCode());
    assertEquals(emailNotificacion, result.getEmailNotificacion());
    assertEquals(codPlanTarifario, result.getTmCode());
    assertEquals(codPlanComercial, result.getPrepagoCode());
    assertEquals(Constantes.VALOR_ID_APLICACION_SOLICITANTE,
        result.getCodigoCanal());
    assertEquals(idPoductoServicio, result.getProductoServicioBeneficiario());
    assertEquals(lineaPagadora, result.getProductoServicioPagador());
    assertEquals(originalPrepagoCode, result.getPrepagoCodePagador());
    assertEquals(originalTMCode, result.getTmCodePagador());
    assertEquals(notificacionURLImage, result.getNotificacionURLImage());
    assertEquals(fechaSorteoCanje, result.getFechaSorteoCanje());
    assertEquals(asuntoCorreoCanje, result.getAsuntoCorreoCanje());
    assertEquals(textoNotificacionCorreoCanje,
        result.getTextoNotificacionCorreoCanje());
    assertEquals(linkCondicionesSorteo, result.getLinkCondicionesSorteo());
    assertEquals(flagFavorito, result.getFlagFavorito());
    assertEquals(pivotLinetype, result.getflagPivot());
    assertEquals(csIdPub, result.getCsIdPub());
    assertEquals(idSesion, result.getIdSesion());
    assertEquals(marketActivity, result.getMarketActivity());

  }

  @Test
  public void bodyPagarDocumento() {
    BodyRequest bodyRequest = new BodyRequest();
    String beneficiarioPrepagoCode = "BeneficiarioPrepagoCode";
    String beneficiarioTMCode = "BeneficiarioTMCode";
    bodyRequest.setPrepagoCode(beneficiarioPrepagoCode);
    bodyRequest.setTmCode(beneficiarioTMCode);

    Variables variables = Mockito.mock(Variables.class);
    when(variables.getXml(Constantes.VAR_DATOS_SESION)).thenReturn(datosSesion);

    String tipoLineaSes = "2";
    String originalPrepagoCode = "OriginalPrepagoCode";
    String originalTMCode = "OriginalTMCode";
    String lineaPagadora = "51997352963";
    String origen = "BSCS";
    String codCliente = "codClienteSesion";
    String contractNumber = "0292";
    String emailNotificacion = "yurajurqu@gmail.com";
    String codPlanTarifario = "Claro60_7";
    String codPlanComercial = "18";
    String idPoductoServicio = "51966789703";
    String pivotLinetype = "1";
    String csIdPub = "csidpub";
    String idSesion = "idSesion";
    String custCode = "custCode";

    when(datosSesion.findElement(Constantes.SES_CANAL))
        .thenReturn(elementCanal);
    when(datosSesion.findElement(Constantes.LINEA_ORIGINAL)).thenReturn(
        elementLineaPagadora);
    when(datosSesion.findElement(Constantes.LINEA_ORIGINAL_PLAN_PREPAGO))
        .thenReturn(elementPrepagoCode);
    when(datosSesion.findElement(Constantes.LINEA_ORIGINAL_PLAN_TMCODE))
        .thenReturn(elementTMCode);
    when(datosSesion.findElement(Constantes.SES_COD_CLIENTE)).thenReturn(
        elementCodCliente);
    when(datosSesion.findElement(Constantes.SES_EMAIL_NOTIFICACION))
        .thenReturn(elementEmailNotificacion);
    when(datosSesion.findElement(Constantes.SES_COD_PLAN_TARIFARIO))
        .thenReturn(elementCodPlanTarifario);
    when(datosSesion.findElement(Constantes.SES_COD_PLAN_COMERCIAL))
        .thenReturn(elementCodPlanComercial);
    when(datosSesion.findElement(Constantes.SES_ID_PRODUCTO_SERVICIO))
        .thenReturn(elementIdProductoServicio);
    when(datosSesion.findElement(Constantes.QUERY_PIVOT_LINETYPE)).thenReturn(
        elementPivotLinetype);
    when(datosSesion.findElement(Constantes.SES_CSIDPUB)).thenReturn(
        elementCsIdPub);
    when(datosSesion.findElement(Constantes.SES_ID_TRANSACCION_UNICO))
        .thenReturn(elementIdSesion);
    when(datosSesion.findElement(Constantes.SES_NOMBRES)).thenReturn(
        elementNombres);
    when(datosSesion.findElement(Constantes.SES_APELLIDOS)).thenReturn(
        elementApellidos);
    when(datosSesion.findElement(Constantes.SES_RAZON_SOCIAL)).thenReturn(
        elementRazonSocial);
    when(datosSesion.findElement(Constantes.SES_DIRECCION)).thenReturn(
        elementDireccion);
    when(datosSesion.findElement(Constantes.SES_CIUDAD)).thenReturn(
        elementCiudad);

    when(elementCanal.getText()).thenReturn(Constantes.MICLAROAPP_CANAL,
        Constantes.MICLAROWEB_CANAL);
    when(elementLineaPagadora.getText()).thenReturn(lineaPagadora);
    when(elementPrepagoCode.getText()).thenReturn(originalPrepagoCode);
    when(elementTMCode.getText()).thenReturn(originalTMCode);
    when(elementCodCliente.getText()).thenReturn(codCliente);
    when(elementEmailNotificacion.getText()).thenReturn(emailNotificacion);
    when(elementCodPlanTarifario.getText()).thenReturn(codPlanTarifario);
    when(elementCodPlanComercial.getText()).thenReturn(codPlanComercial);
    when(elementIdProductoServicio.getText()).thenReturn(idPoductoServicio);
    when(elementPivotLinetype.getText()).thenReturn(pivotLinetype);
    when(elementCsIdPub.getText()).thenReturn(csIdPub);
    when(elementIdSesion.getText()).thenReturn(idSesion);

    String nombres = "nombres";
    String apellidos = "apellidos";
    when(elementNombres.getText()).thenReturn(nombres);
    when(elementApellidos.getText()).thenReturn(apellidos);
    String razonSocial = "razonSocial";
    when(elementRazonSocial.getText()).thenReturn(razonSocial);
    String direccion = "direccion";
    when(elementDireccion.getText()).thenReturn(direccion);
    String ciudad = "ciudad";
    when(elementCiudad.getText()).thenReturn(ciudad);

    WebAppAccess webAppAccess = Mockito.mock(WebAppAccess.class);
    when(webAppAccess.getVariables()).thenReturn(variables);
    String marketActivity = "MARKET_ACTIVITY";
    String codTipoLineaParam = "codTipoLineaParamComprasYPagos";
    String idCategoriaDeCompra = "idCategoriaDeCompra";
    String claroPuntosCliente = "claroPuntosCliente";
    String idProductoDeCompra = "idProductoDeCompra";
    String idMetodoPago = "idMetodoPago";
    String notificacionURLImage = "notificacionURLImage";
    String fechaSorteoCanje = "fechaSorteoCanje";
    String asuntoCorreoCanje = "asuntoCorreoCanje";
    String textoNotificacionCorreoCanje = "textoNotificacionCorreoCanje";
    String linkCondicionesSorteo = "linkCondicionesSorteo";
    String flagFavorito = "flagFavorito";
    ParamComprasyPagos paramComprasyPagos = new ParamComprasyPagos();
    paramComprasyPagos.setMarketActivity(marketActivity);
    paramComprasyPagos.setCodTipoLinea(codTipoLineaParam);
    paramComprasyPagos.setIdCategoriaDeCompra(idCategoriaDeCompra);
    paramComprasyPagos.setClaroPuntosCliente(claroPuntosCliente);
    paramComprasyPagos.setIdProductoDeCompra(idProductoDeCompra);
    paramComprasyPagos.setIdMetodoPago(idMetodoPago);
    String numeroOrden = "numeroOrden";
    paramComprasyPagos.setNumeroOrden(numeroOrden);
    String objeto = "objeto";
    paramComprasyPagos.setObjeto(objeto);

    paramComprasyPagos.setNotificacionURLImage(notificacionURLImage);
    paramComprasyPagos.setFechaSorteoCanje(fechaSorteoCanje);
    paramComprasyPagos.setAsuntoCorreoCanje(asuntoCorreoCanje);
    paramComprasyPagos
        .setTextoNotificacionCorreoCanje(textoNotificacionCorreoCanje);
    paramComprasyPagos.setLinkCondicionesSorteo(linkCondicionesSorteo);
    paramComprasyPagos.setFlagFavorito(flagFavorito);
    String isPaymentEngine = "1";
    paramComprasyPagos.setIsPaymentEngine(isPaymentEngine);

    BodyRequest result = crearRequestServicios.bodyPagarDocumento(webAppAccess,
        paramComprasyPagos);

    assertEquals(numeroOrden, result.getNumeroOrden());
    assertEquals(objeto, result.getObjeto());
    assertEquals(emailNotificacion, result.getEmailNotificacion());
    assertEquals(codPlanTarifario, result.getTmCode());
    assertEquals(codPlanComercial, result.getPrepagoCode());
    assertEquals(Constantes.VALOR_ID_APLICACION_SOLICITANTE,
        result.getCodigoCanal());
    assertEquals(idCategoriaDeCompra, result.getIdCategoriaDeCompra());
    assertEquals(idMetodoPago, result.getIdMetodoPago());
    assertEquals(idProductoDeCompra, result.getIdProductoDeCompra());
    assertEquals(idPoductoServicio, result.getProductoServicioBeneficiario());
    assertEquals(lineaPagadora, result.getProductoServicioPagador());
    assertEquals(originalPrepagoCode, result.getPrepagoCodePagador());
    assertEquals(originalTMCode, result.getTmCodePagador());
    assertEquals(nombres, result.getNombres());
    assertEquals(apellidos, result.getApellidos());
    assertEquals(razonSocial, result.getRazonSocial());
    assertEquals(direccion, result.getDireccion());
    assertEquals(ciudad, result.getCiudad());
    assertEquals(flagFavorito, result.getFlagFavorito());
    assertEquals(isPaymentEngine, result.getIsPaymentEngine());
    assertEquals(pivotLinetype, result.getflagPivot());
    assertEquals(codCliente, result.getCodCliente());
    assertEquals(csIdPub, result.getCsIdPub());
    assertEquals(idSesion, result.getIdSesion());
    assertEquals(marketActivity, result.getMarketActivity());

  }

  @Test
  public void bodyPagarDocumentoWhenEmailDatoSesionIsNull() {
    BodyRequest bodyRequest = new BodyRequest();
    String beneficiarioPrepagoCode = "BeneficiarioPrepagoCode";
    String beneficiarioTMCode = "BeneficiarioTMCode";
    bodyRequest.setPrepagoCode(beneficiarioPrepagoCode);
    bodyRequest.setTmCode(beneficiarioTMCode);

    Variables variables = Mockito.mock(Variables.class);
    when(variables.getXml(Constantes.VAR_DATOS_SESION)).thenReturn(datosSesion);

    String tipoLineaSes = "2";
    String originalPrepagoCode = "OriginalPrepagoCode";
    String originalTMCode = "OriginalTMCode";
    String lineaPagadora = "51997352963";
    String origen = "BSCS";
    String codCliente = "codClienteSesion";
    String contractNumber = "0292";
    String emailNotificacion = "yurajurqu@gmail.com";
    String codPlanTarifario = "Claro60_7";
    String codPlanComercial = "18";
    String idPoductoServicio = "51966789703";
    String pivotLinetype = "1";
    String csIdPub = "csidpub";
    String idSesion = "idSesion";
    String custCode = "custCode";

    when(datosSesion.findElement(Constantes.SES_CANAL))
        .thenReturn(elementCanal);
    when(datosSesion.findElement(Constantes.LINEA_ORIGINAL)).thenReturn(
        elementLineaPagadora);
    when(datosSesion.findElement(Constantes.LINEA_ORIGINAL_PLAN_PREPAGO))
        .thenReturn(elementPrepagoCode);
    when(datosSesion.findElement(Constantes.LINEA_ORIGINAL_PLAN_TMCODE))
        .thenReturn(elementTMCode);
    when(datosSesion.findElement(Constantes.SES_COD_CLIENTE)).thenReturn(
        elementCodCliente);
    when(datosSesion.findElement(Constantes.SES_EMAIL_NOTIFICACION))
        .thenReturn(elementEmailNotificacion);
    when(datosSesion.findElement(Constantes.SES_COD_PLAN_TARIFARIO))
        .thenReturn(elementCodPlanTarifario);
    when(datosSesion.findElement(Constantes.SES_COD_PLAN_COMERCIAL))
        .thenReturn(elementCodPlanComercial);
    when(datosSesion.findElement(Constantes.SES_ID_PRODUCTO_SERVICIO))
        .thenReturn(elementIdProductoServicio);
    when(datosSesion.findElement(Constantes.QUERY_PIVOT_LINETYPE)).thenReturn(
        elementPivotLinetype);
    when(datosSesion.findElement(Constantes.SES_CSIDPUB)).thenReturn(
        elementCsIdPub);
    when(datosSesion.findElement(Constantes.SES_ID_TRANSACCION_UNICO))
        .thenReturn(elementIdSesion);
    when(datosSesion.findElement(Constantes.SES_NOMBRES)).thenReturn(
        elementNombres);
    when(datosSesion.findElement(Constantes.SES_APELLIDOS)).thenReturn(
        elementApellidos);
    when(datosSesion.findElement(Constantes.SES_RAZON_SOCIAL)).thenReturn(
        elementRazonSocial);
    when(datosSesion.findElement(Constantes.SES_DIRECCION)).thenReturn(
        elementDireccion);
    when(datosSesion.findElement(Constantes.SES_CIUDAD)).thenReturn(
        elementCiudad);

    when(elementCanal.getText()).thenReturn(Constantes.MICLAROAPP_CANAL,
        Constantes.MICLAROWEB_CANAL);
    when(elementLineaPagadora.getText()).thenReturn(lineaPagadora);
    when(elementPrepagoCode.getText()).thenReturn(originalPrepagoCode);
    when(elementTMCode.getText()).thenReturn(originalTMCode);
    when(elementCodCliente.getText()).thenReturn(codCliente);
    when(elementEmailNotificacion.getText()).thenReturn(null);
    when(elementCodPlanTarifario.getText()).thenReturn(codPlanTarifario);
    when(elementCodPlanComercial.getText()).thenReturn(codPlanComercial);
    when(elementIdProductoServicio.getText()).thenReturn(idPoductoServicio);
    when(elementPivotLinetype.getText()).thenReturn(pivotLinetype);
    when(elementCsIdPub.getText()).thenReturn(csIdPub);
    when(elementIdSesion.getText()).thenReturn(idSesion);

    String nombres = "nombres";
    String apellidos = "apellidos";
    when(elementNombres.getText()).thenReturn(nombres);
    when(elementApellidos.getText()).thenReturn(apellidos);
    String razonSocial = "razonSocial";
    when(elementRazonSocial.getText()).thenReturn(razonSocial);
    String direccion = "direccion";
    when(elementDireccion.getText()).thenReturn(direccion);
    String ciudad = "ciudad";
    when(elementCiudad.getText()).thenReturn(ciudad);

    WebAppAccess webAppAccess = Mockito.mock(WebAppAccess.class);
    when(webAppAccess.getVariables()).thenReturn(variables);
    String marketActivity = "MARKET_ACTIVITY";
    String codTipoLineaParam = "codTipoLineaParamComprasYPagos";
    String idCategoriaDeCompra = "idCategoriaDeCompra";
    String claroPuntosCliente = "claroPuntosCliente";
    String idProductoDeCompra = "idProductoDeCompra";
    String idMetodoPago = "idMetodoPago";
    String notificacionURLImage = "notificacionURLImage";
    String fechaSorteoCanje = "fechaSorteoCanje";
    String asuntoCorreoCanje = "asuntoCorreoCanje";
    String textoNotificacionCorreoCanje = "textoNotificacionCorreoCanje";
    String linkCondicionesSorteo = "linkCondicionesSorteo";
    String flagFavorito = "flagFavorito";
    ParamComprasyPagos paramComprasyPagos = new ParamComprasyPagos();
    paramComprasyPagos.setMarketActivity(marketActivity);
    paramComprasyPagos.setCodTipoLinea(codTipoLineaParam);
    paramComprasyPagos.setIdCategoriaDeCompra(idCategoriaDeCompra);
    paramComprasyPagos.setClaroPuntosCliente(claroPuntosCliente);
    paramComprasyPagos.setIdProductoDeCompra(idProductoDeCompra);
    paramComprasyPagos.setIdMetodoPago(idMetodoPago);
    String emailNotificacionAngular = "emailNotificacionAngular";
    paramComprasyPagos.setEmailNotificacion(emailNotificacionAngular);
    String numeroOrden = "numeroOrden";
    paramComprasyPagos.setNumeroOrden(numeroOrden);
    String objeto = "objeto";
    paramComprasyPagos.setObjeto(objeto);

    paramComprasyPagos.setNotificacionURLImage(notificacionURLImage);
    paramComprasyPagos.setFechaSorteoCanje(fechaSorteoCanje);
    paramComprasyPagos.setAsuntoCorreoCanje(asuntoCorreoCanje);
    paramComprasyPagos
        .setTextoNotificacionCorreoCanje(textoNotificacionCorreoCanje);
    paramComprasyPagos.setLinkCondicionesSorteo(linkCondicionesSorteo);
    paramComprasyPagos.setFlagFavorito(flagFavorito);
    String isPaymentEngine = "1";
    paramComprasyPagos.setIsPaymentEngine(isPaymentEngine);

    BodyRequest result = crearRequestServicios.bodyPagarDocumento(webAppAccess,
        paramComprasyPagos);

    assertEquals(numeroOrden, result.getNumeroOrden());
    assertEquals(objeto, result.getObjeto());
    assertEquals(emailNotificacionAngular, result.getEmailNotificacion());
    assertEquals(codPlanTarifario, result.getTmCode());
    assertEquals(codPlanComercial, result.getPrepagoCode());
    assertEquals(Constantes.VALOR_ID_APLICACION_SOLICITANTE,
        result.getCodigoCanal());
    assertEquals(idCategoriaDeCompra, result.getIdCategoriaDeCompra());
    assertEquals(idMetodoPago, result.getIdMetodoPago());
    assertEquals(idProductoDeCompra, result.getIdProductoDeCompra());
    assertEquals(idPoductoServicio, result.getProductoServicioBeneficiario());
    assertEquals(lineaPagadora, result.getProductoServicioPagador());
    assertEquals(originalPrepagoCode, result.getPrepagoCodePagador());
    assertEquals(originalTMCode, result.getTmCodePagador());
    assertEquals(nombres, result.getNombres());
    assertEquals(apellidos, result.getApellidos());
    assertEquals(razonSocial, result.getRazonSocial());
    assertEquals(direccion, result.getDireccion());
    assertEquals(ciudad, result.getCiudad());
    assertEquals(flagFavorito, result.getFlagFavorito());
    assertEquals(isPaymentEngine, result.getIsPaymentEngine());
    assertEquals(pivotLinetype, result.getflagPivot());
    assertEquals(codCliente, result.getCodCliente());
    assertEquals(csIdPub, result.getCsIdPub());
    assertEquals(idSesion, result.getIdSesion());
    assertEquals(marketActivity, result.getMarketActivity());

  }

  @Test
  public void requestIdentificadorUsuario() {

    Variables variables = Mockito.mock(Variables.class);
    when(variables.getXml(Constantes.VAR_DATOS_SESION)).thenReturn(datosSesion);
    WebAppAccess webAppAccess = Mockito.mock(WebAppAccess.class);
    when(webAppAccess.getVariables()).thenReturn(variables);

    String emailUsuarioClaro = "1";
    String numDoc = "002";
    String tipoDoc = "00000000";

    when(datosSesion.findElement(Constantes.SES_EMAIL_CLARO)).thenReturn(
        elementEmailUsuarioClaro);
    when(datosSesion.findElement(Constantes.SES_TIPO_DOC)).thenReturn(
        elementTipoDoc);
    when(datosSesion.findElement(Constantes.SES_NUM_DOCUMENTO)).thenReturn(
        elementNumDoc);

    when(elementEmailUsuarioClaro.getText()).thenReturn(emailUsuarioClaro);
    when(elementNumDoc.getText()).thenReturn(numDoc);
    when(elementTipoDoc.getText()).thenReturn(tipoDoc);

    BodyIdentificadorUsuario result = crearRequestServicios
        .requestIdentificadorUsuario(webAppAccess);

    assertEquals(emailUsuarioClaro, result.getEmail());
    assertEquals(numDoc, result.getNumeroDocumento());
    assertEquals(tipoDoc, result.getTipoDocumento());
  }

  @Test
  public void bodyRequestCategoriaTest() {

    Variables variables = Mockito.mock(Variables.class);
    when(variables.getXml(Constantes.VAR_DATOS_SESION)).thenReturn(datosSesion);
    WebAppAccess webAppAccess = Mockito.mock(WebAppAccess.class);
    when(webAppAccess.getVariables()).thenReturn(variables);

    String tipoLinea = "1";
    String codigoPlanTarifario = "Claro60_5";
    String codigoPlanComercial = "317";

    when(datosSesion.findElement(Constantes.SES_TIPO_LINEA)).thenReturn(
        elementTipoLinea);
    when(datosSesion.findElement(Constantes.SES_COD_PLAN_TARIFARIO))
        .thenReturn(elementCodigoPlanTarifario);
    when(datosSesion.findElement(Constantes.SES_COD_PLAN_COMERCIAL))
        .thenReturn(elementCodigoPlanComercial);

    when(elementTipoLinea.getText()).thenReturn(tipoLinea);
    when(elementCodigoPlanTarifario.getText()).thenReturn(codigoPlanTarifario);
    when(elementCodigoPlanComercial.getText()).thenReturn(codigoPlanComercial);

    BodyRequest result = crearRequestServicios
        .bodyRequestCategoria(webAppAccess);

    assertEquals(tipoLinea, result.getTipoLinea());
  }

  @Test
  public void bodyRequestCategoriasXproductoTest() {
    Variables variables = Mockito.mock(Variables.class);
    when(variables.getXml(Constantes.VAR_DATOS_SESION)).thenReturn(datosSesion);
    WebAppAccess webAppAccess = Mockito.mock(WebAppAccess.class);
    when(webAppAccess.getVariables()).thenReturn(variables);

    when(datosSesion.findElement(Constantes.SES_CANAL))
        .thenReturn(elementCanal);
    when(elementCanal.getText()).thenReturn(Constantes.MICLAROAPP_CANAL,
        Constantes.MICLAROWEB_CANAL);

    when(datosSesion.findElement(Constantes.SES_ID_PRODUCTO)).thenReturn(
        elementIdProducto);
    when(elementIdProducto.getText()).thenReturn("0");

    BodyRequest rpta = crearRequestServicios.bodyRequestCategoriasXproducto(
        webAppAccess, "probando");

    assertEquals("0", rpta.getIdProducto());
  }

  @Test
  public void bodyRequestProductosTest() {
    Variables variables = Mockito.mock(Variables.class);
    when(variables.getXml(Constantes.VAR_DATOS_SESION)).thenReturn(datosSesion);
    WebAppAccess webAppAccess = Mockito.mock(WebAppAccess.class);
    when(webAppAccess.getVariables()).thenReturn(variables);

    String numLinea = "51934710644";
    String codigoPlanTarifario = "Claro60_5";
    String codigoPlanComercial = "317";
    String contractNumber = "0292";

    when(datosSesion.findElement(Constantes.SES_COD_PLAN_TARIFARIO))
        .thenReturn(elementCodigoPlanTarifario);
    when(elementCodigoPlanTarifario.getText()).thenReturn(codigoPlanTarifario);

    when(datosSesion.findElement(Constantes.SES_COD_PLAN_COMERCIAL))
        .thenReturn(elementCodigoPlanComercial);
    when(elementCodigoPlanComercial.getText()).thenReturn(codigoPlanComercial);

    when(datosSesion.findElement(Constantes.SES_CONTRACT_NUMBER)).thenReturn(
        elementContractNumber);
    when(elementContractNumber.getText()).thenReturn(contractNumber);

    when(datosSesion.findElement(Constantes.SES_NUM_LINEA)).thenReturn(
        elementNumLinea);
    when(elementNumLinea.getText()).thenReturn(numLinea);

    ParamComprasyPagos comprasyPagos = new ParamComprasyPagos();
    comprasyPagos.setIdCategoria("89");
    comprasyPagos.setCodigoCategoria("99");
    BodyRequest rpta = crearRequestServicios.bodyRequestProductos(webAppAccess,
        comprasyPagos);

    assertEquals(numLinea, rpta.getNumeroLinea());
  }

  @Test
  public void bodyRequestMetodosPagoTest() {
    Variables variables = Mockito.mock(Variables.class);
    when(variables.getXml(Constantes.VAR_DATOS_SESION)).thenReturn(datosSesion);
    WebAppAccess webAppAccess = Mockito.mock(WebAppAccess.class);
    when(webAppAccess.getVariables()).thenReturn(variables);

    String numDoc = "002";
    String tipoDoc = "00000000";
    String tipoLineaSes = "1";
    String idPoductoServicio = "51966789703";

    when(datosSesion.findElement(Constantes.SES_TIPO_DOC)).thenReturn(
        elementTipoDoc);
    when(elementTipoDoc.getText()).thenReturn(tipoDoc);

    when(datosSesion.findElement(Constantes.SES_TIPO_LINEA)).thenReturn(
        elementTipoLinea);
    when(elementTipoLinea.getText()).thenReturn(tipoLineaSes);

    when(datosSesion.findElement(Constantes.SES_ID_PRODUCTO_SERVICIO))
        .thenReturn(elementIdProductoServicio);
    when(elementIdProductoServicio.getText()).thenReturn(idPoductoServicio);

    when(datosSesion.findElement(Constantes.SES_NUM_DOCUMENTO)).thenReturn(
        elementNumDoc);
    when(elementNumDoc.getText()).thenReturn(numDoc);

    when(datosSesion.findElement(Constantes.SES_CANAL))
        .thenReturn(elementCanal);
    when(elementCanal.getText()).thenReturn(Constantes.MICLAROAPP_CANAL,
        Constantes.MICLAROWEB_CANAL);

    ParamComprasyPagos comprasyPagos = new ParamComprasyPagos();
    comprasyPagos.setIdProductoDeCompra("151");
    comprasyPagos.setCodTipoLinea("1");

    crearRequestServicios.bodyRequestMetodosPago(webAppAccess, comprasyPagos);
  }

  public void bodyRequestBaseTest() {
    Variables variables = Mockito.mock(Variables.class);
    when(variables.getXml(Constantes.VAR_DATOS_SESION)).thenReturn(datosSesion);
    WebAppAccess webAppAccess = Mockito.mock(WebAppAccess.class);
    when(webAppAccess.getVariables()).thenReturn(variables);

    String idPoductoServicio = "51966789703";
    String tipoLineaSes = "2";
    String tipoPermiso = "4";
    String tipoCliente = "1";
    String idRecibo = "1";
    String idCuenta = "1";

    // idCuenta - elementIdCuenta
    when(datosSesion.findElement(Constantes.SES_ID_CUENTA)).thenReturn(
        elementIdCuenta);
    when(elementIdCuenta.getText()).thenReturn(idCuenta);

    // idRecibo - elementIdRecibo
    when(datosSesion.findElement(Constantes.SES_ID_RECIBO)).thenReturn(
        elementIdRecibo);
    when(elementIdRecibo.getText()).thenReturn(idRecibo);

    // idProductoServicio
    when(datosSesion.findElement(Constantes.SES_ID_PRODUCTO_SERVICIO))
        .thenReturn(elementIdProductoServicio);
    when(elementIdProductoServicio.getText()).thenReturn(idPoductoServicio);

    // tipoCliente - elementTipoCliente
    when(datosSesion.findElement(Constantes.SES_TIPO_CLIENTE)).thenReturn(
        elementTipoCliente);
    when(elementTipoCliente.getText()).thenReturn(tipoCliente);

    // tipoLinea
    when(datosSesion.findElement(Constantes.SES_TIPO_LINEA)).thenReturn(
        elementTipoLinea);
    when(elementTipoLinea.getText()).thenReturn(tipoLineaSes);

    // tipoPermiso - elementTipoPermiso
    when(datosSesion.findElement(Constantes.SES_TIPO_PERMISO)).thenReturn(
        elementTipoPermiso);
    when(elementTipoPermiso.getText()).thenReturn(tipoPermiso);

    BodyRequest rpta = crearRequestServicios.bodyRequestBase(webAppAccess);

    assertEquals(idPoductoServicio, rpta.getIdProductoServicio());
  }

  @Test
  public void bodyRequestBaseAlternoTest() {
    Variables variables = Mockito.mock(Variables.class);
    when(variables.getXml(Constantes.VAR_DATOS_SESION)).thenReturn(datosSesion);
    WebAppAccess webAppAccess = Mockito.mock(WebAppAccess.class);
    when(webAppAccess.getVariables()).thenReturn(variables);

    String idPoductoServicio = "51966789703";
    String tipoLineaSes = "2";
    String tipoPermiso = "4";
    String tipoCliente = "1";
    String idRecibo = "1";
    String idCuenta = "1";

    when(datosSesion.findElement(Constantes.SES_ID_CUENTA)).thenReturn(
        elementIdCuenta);
    when(elementIdCuenta.getText()).thenReturn(idCuenta);

    when(datosSesion.findElement(Constantes.SES_ID_RECIBO)).thenReturn(
        elementIdRecibo);
    when(elementIdRecibo.getText()).thenReturn(idRecibo);

    when(datosSesion.findElement(Constantes.SES_ID_PRODUCTO_SERVICIO))
        .thenReturn(elementIdProductoServicio);
    when(elementIdProductoServicio.getText()).thenReturn(idPoductoServicio);

    when(datosSesion.findElement(Constantes.SES_TIPO_CLIENTE)).thenReturn(
        elementTipoCliente);
    when(elementTipoCliente.getText()).thenReturn(tipoCliente);

    when(datosSesion.findElement(Constantes.SES_TIPO_PERMISO)).thenReturn(
        elementTipoPermiso);
    when(elementTipoPermiso.getText()).thenReturn(tipoPermiso);

    crearRequestServicios.bodyRequestBaseAlterno(webAppAccess);

  }

  @Test
  public void bodyRequestRoamingTest() {
    Variables variables = Mockito.mock(Variables.class);
    when(variables.getXml(Constantes.VAR_DATOS_SESION)).thenReturn(datosSesion);
    WebAppAccess webAppAccess = Mockito.mock(WebAppAccess.class);
    when(webAppAccess.getVariables()).thenReturn(variables);

    bodyRequestBaseTest();
    crearRequestServicios.bodyRequestRoaming(webAppAccess);
  }
}
