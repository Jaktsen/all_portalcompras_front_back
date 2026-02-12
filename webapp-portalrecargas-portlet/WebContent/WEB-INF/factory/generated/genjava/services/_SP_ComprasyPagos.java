/**
 * Title:        _SP_ComprasyPagos
 *
 * Licensed Materials - Property of IBM
 * 5724-O03
 * Copyright 2006, 2007. IBM Corp. All rights reserved.
 * US Government Users Restricted Rights - Use, duplication or disclosure restricted by GSA ADP Schedule Contract with IBM Corp.
 * See Web Experience Factory ( product id 5724-O03 ) product license for terms and conditions of use.
 *
 * Description:  Generated methods class for IBM Web Experience Factory application.
 *
 * This code was automatically generated at 03:40:33 PM on mar 30, 2022
 * by the IBM Web Experience Factory -- do not edit manually.
 * Generated using the following Profiles - Sin perfil.
 *
 */
package genjava.services;


/* begin method imports */
import com.bowstreet.builders.webapp.methods.SharedVariable;
import com.bowstreet.util.cache.CacheManager;
import com.bowstreet.util.IExemplar;
import com.bowstreet.util.IXml;
import com.bowstreet.util.SystemProperties;
import com.bowstreet.util.SystemTrace;
import com.bowstreet.util.XmlTreeWalker;
import com.bowstreet.util.XmlUtil;
import com.bowstreet.webapp.DataConverter;
import com.bowstreet.webapp.LinkedModel;
import com.bowstreet.webapp.ModelInstanceCreator;
import com.bowstreet.webapp.RegenSettings;
import com.bowstreet.webapp.RequestData;
import com.bowstreet.webapp.RequestInputs;
import com.bowstreet.webapp.Schema;
import com.bowstreet.webapp.util.URLMapper;
import com.bowstreet.webapp.util.UserInfo;
import com.bowstreet.webapp.Variable;
import com.bowstreet.webapp.VariableContext;
import com.bowstreet.webapp.Variables;
import com.bowstreet.webapp.WebApp;
import com.bowstreet.webapp.WebAppAccess;
import com.bowstreet.webapp.WebAppData;
import com.bowstreet.webapp.WebAppHandle;
import java.util.*;
import javax.servlet.http.*;
/* end method imports */

/**
 * Auto-generated methods class for IBM Web Experience Factory application.
 */
public class _SP_ComprasyPagos  implements IExemplar
{

/**
 * Creates a new instance of this class
 */
public Object newInstance()
{
   return new _SP_ComprasyPagos();
}

/*begin*/
/**
 * Generated Method [so_obtenerTipoClienteInitInputs]
 */
public void so_obtenerTipoClienteInitInputs(WebAppAccess webAppAccess)
{
    IXml inputs = webAppAccess.getVariables().getXml("so_obtenerTipoClienteTargetInputStructure").cloneElement();
    IXml data = webAppAccess.getVariables().getXml("so_obtenerTipoClienteInputs");
    if (data == null) {
        data = XmlUtil.create("inputRestRequest");
    }
    inputs.setText("arg1", DataConverter.toString(data.getText("requestJson")));
    inputs.setText("null", null);
    webAppAccess.getVariables().setXml("so_obtenerTipoClienteCalledActionInputs", inputs);
}


/**
 * Generated Method [so_obtenerTipoClienteExecute]
 */
public void so_obtenerTipoClienteExecute(WebAppAccess webAppAccess)
{
    so_obtenerTipoClienteInitInputs(webAppAccess);
    IXml inputs = webAppAccess.getVariables().getXml("so_obtenerTipoClienteCalledActionInputs");
    IXml results = (IXml)webAppAccess.callMethod("ljo_comprasypagos.obtenerTipoCliente", new Object[] {
        inputs.getText("arg1")
    } );
    so_obtenerTipoClienteSetResults(webAppAccess, results);
}


/**
 * Generated Method [so_obtenerTipoClienteSetResults]
 */
public void so_obtenerTipoClienteSetResults(WebAppAccess webAppAccess, IXml operationResults)
{
    IXml results = XmlUtil.create("comunResponseType");
    if (operationResults == null) {
        operationResults = XmlUtil.create("data");
    }
    XmlUtil.copyAttributes(operationResults,results,false);
    IXml data = operationResults;
    results.copyContent(data);
    webAppAccess.getVariables().setXml("so_obtenerTipoClienteResults", results);
}


/**
 * Generated Method [so_obtenerCaptchaExecute]
 */
public void so_obtenerCaptchaExecute(WebAppAccess webAppAccess)
{
    IXml results = (IXml)webAppAccess.callMethod("ljo_comprasypagos.obtenerCaptcha");
    so_obtenerCaptchaSetResults(webAppAccess, results);
}


/**
 * Generated Method [so_obtenerCaptchaSetResults]
 */
public void so_obtenerCaptchaSetResults(WebAppAccess webAppAccess, IXml operationResults)
{
    IXml results = XmlUtil.create("comunResponseType");
    if (operationResults == null) {
        operationResults = XmlUtil.create("data");
    }
    XmlUtil.copyAttributes(operationResults,results,false);
    IXml data = operationResults;
    results.copyContent(data);
    webAppAccess.getVariables().setXml("so_obtenerCaptchaResults", results);
}


/**
 * Generated Method [so_obtenerCategoriaInitInputs]
 */
public void so_obtenerCategoriaInitInputs(WebAppAccess webAppAccess)
{
    IXml inputs = webAppAccess.getVariables().getXml("so_obtenerCategoriaTargetInputStructure").cloneElement();
    IXml data = webAppAccess.getVariables().getXml("so_obtenerCategoriaInputs");
    if (data == null) {
        data = XmlUtil.create("inputRestRequest");
    }
    inputs.setText("arg1", DataConverter.toString(data.getText("requestJson")));
    webAppAccess.getVariables().setXml("so_obtenerCategoriaCalledActionInputs", inputs);
}


/**
 * Generated Method [so_obtenerCategoriaExecute]
 */
public void so_obtenerCategoriaExecute(WebAppAccess webAppAccess)
{
    so_obtenerCategoriaInitInputs(webAppAccess);
    IXml inputs = webAppAccess.getVariables().getXml("so_obtenerCategoriaCalledActionInputs");
    IXml results = (IXml)webAppAccess.callMethod("ljo_comprasypagos.obtenerCategoria", new Object[] {
        inputs.getText("arg1")
    } );
    so_obtenerCategoriaSetResults(webAppAccess, results);
}


/**
 * Generated Method [so_obtenerCategoriaSetResults]
 */
public void so_obtenerCategoriaSetResults(WebAppAccess webAppAccess, IXml operationResults)
{
    IXml results = XmlUtil.create("comunResponseType");
    if (operationResults == null) {
        operationResults = XmlUtil.create("data");
    }
    XmlUtil.copyAttributes(operationResults,results,false);
    IXml data = operationResults;
    results.copyContent(data);
    webAppAccess.getVariables().setXml("so_obtenerCategoriaResults", results);
}


/**
 * Generated Method [so_obtenerCategoriasXproductoInitInputs]
 */
public void so_obtenerCategoriasXproductoInitInputs(WebAppAccess webAppAccess)
{
    IXml inputs = webAppAccess.getVariables().getXml("so_obtenerCategoriasXproductoTargetInputStructure").cloneElement();
    IXml data = webAppAccess.getVariables().getXml("so_obtenerCategoriasXproductoInputs");
    if (data == null) {
        data = XmlUtil.create("inputRestRequest");
    }
    inputs.setText("arg1", DataConverter.toString(data.getText("requestJson")));
    webAppAccess.getVariables().setXml("so_obtenerCategoriasXproductoCalledActionInputs", inputs);
}


/**
 * Generated Method [so_obtenerCategoriasXproductoExecute]
 */
public void so_obtenerCategoriasXproductoExecute(WebAppAccess webAppAccess)
{
    so_obtenerCategoriasXproductoInitInputs(webAppAccess);
    IXml inputs = webAppAccess.getVariables().getXml("so_obtenerCategoriasXproductoCalledActionInputs");
    IXml results = (IXml)webAppAccess.callMethod("ljo_comprasypagos.obtenerCategoriasXproducto", new Object[] {
        inputs.getText("arg1")
    } );
    so_obtenerCategoriasXproductoSetResults(webAppAccess, results);
}


/**
 * Generated Method [so_obtenerCategoriasXproductoSetResults]
 */
public void so_obtenerCategoriasXproductoSetResults(WebAppAccess webAppAccess, IXml operationResults)
{
    IXml results = XmlUtil.create("comunResponseType");
    if (operationResults == null) {
        operationResults = XmlUtil.create("data");
    }
    XmlUtil.copyAttributes(operationResults,results,false);
    IXml data = operationResults;
    results.copyContent(data);
    webAppAccess.getVariables().setXml("so_obtenerCategoriasXproductoResults", results);
}


/**
 * Generated Method [so_obtenerMetodosdePagoInitInputs]
 */
public void so_obtenerMetodosdePagoInitInputs(WebAppAccess webAppAccess)
{
    IXml inputs = webAppAccess.getVariables().getXml("so_obtenerMetodosdePagoTargetInputStructure").cloneElement();
    IXml data = webAppAccess.getVariables().getXml("so_obtenerMetodosdePagoInputs");
    if (data == null) {
        data = XmlUtil.create("inputRestRequest");
    }
    inputs.setText("arg1", DataConverter.toString(data.getText("requestJson")));
    webAppAccess.getVariables().setXml("so_obtenerMetodosdePagoCalledActionInputs", inputs);
}


/**
 * Generated Method [so_obtenerMetodosdePagoExecute]
 */
public void so_obtenerMetodosdePagoExecute(WebAppAccess webAppAccess)
{
    so_obtenerMetodosdePagoInitInputs(webAppAccess);
    IXml inputs = webAppAccess.getVariables().getXml("so_obtenerMetodosdePagoCalledActionInputs");
    IXml results = (IXml)webAppAccess.callMethod("ljo_comprasypagos.obtenerMetodosdePago", new Object[] {
        inputs.getText("arg1")
    } );
    so_obtenerMetodosdePagoSetResults(webAppAccess, results);
}


/**
 * Generated Method [so_obtenerMetodosdePagoSetResults]
 */
public void so_obtenerMetodosdePagoSetResults(WebAppAccess webAppAccess, IXml operationResults)
{
    IXml results = XmlUtil.create("comunResponseType");
    if (operationResults == null) {
        operationResults = XmlUtil.create("data");
    }
    XmlUtil.copyAttributes(operationResults,results,false);
    IXml data = operationResults;
    results.copyContent(data);
    webAppAccess.getVariables().setXml("so_obtenerMetodosdePagoResults", results);
}


/**
 * Generated Method [so_obtenerOfertasxCategoriaInitInputs]
 */
public void so_obtenerOfertasxCategoriaInitInputs(WebAppAccess webAppAccess)
{
    IXml inputs = webAppAccess.getVariables().getXml("so_obtenerOfertasxCategoriaTargetInputStructure").cloneElement();
    IXml data = webAppAccess.getVariables().getXml("so_obtenerOfertasxCategoriaInputs");
    if (data == null) {
        data = XmlUtil.create("inputRestRequest");
    }
    inputs.setText("arg1", DataConverter.toString(data.getText("requestJson")));
    webAppAccess.getVariables().setXml("so_obtenerOfertasxCategoriaCalledActionInputs", inputs);
}


/**
 * Generated Method [so_obtenerOfertasxCategoriaExecute]
 */
public void so_obtenerOfertasxCategoriaExecute(WebAppAccess webAppAccess)
{
    so_obtenerOfertasxCategoriaInitInputs(webAppAccess);
    IXml inputs = webAppAccess.getVariables().getXml("so_obtenerOfertasxCategoriaCalledActionInputs");
    IXml results = (IXml)webAppAccess.callMethod("ljo_comprasypagos.obtenerOfertasxCategoria", new Object[] {
        inputs.getText("arg1")
    } );
    so_obtenerOfertasxCategoriaSetResults(webAppAccess, results);
}


/**
 * Generated Method [so_obtenerOfertasxCategoriaSetResults]
 */
public void so_obtenerOfertasxCategoriaSetResults(WebAppAccess webAppAccess, IXml operationResults)
{
    IXml results = XmlUtil.create("comunResponseType");
    if (operationResults == null) {
        operationResults = XmlUtil.create("data");
    }
    XmlUtil.copyAttributes(operationResults,results,false);
    IXml data = operationResults;
    results.copyContent(data);
    webAppAccess.getVariables().setXml("so_obtenerOfertasxCategoriaResults", results);
}


/**
 * Generated Method [so_pagarProductoCompraInitInputs]
 */
public void so_pagarProductoCompraInitInputs(WebAppAccess webAppAccess)
{
    IXml inputs = webAppAccess.getVariables().getXml("so_pagarProductoCompraTargetInputStructure").cloneElement();
    IXml data = webAppAccess.getVariables().getXml("so_pagarProductoCompraInputs");
    if (data == null) {
        data = XmlUtil.create("inputRestRequest");
    }
    inputs.setText("arg1", DataConverter.toString(data.getText("requestJson")));
    webAppAccess.getVariables().setXml("so_pagarProductoCompraCalledActionInputs", inputs);
}


/**
 * Generated Method [so_pagarProductoCompraExecute]
 */
public void so_pagarProductoCompraExecute(WebAppAccess webAppAccess)
{
    so_pagarProductoCompraInitInputs(webAppAccess);
    IXml inputs = webAppAccess.getVariables().getXml("so_pagarProductoCompraCalledActionInputs");
    IXml results = (IXml)webAppAccess.callMethod("ljo_comprasypagos.pagarProductoCompra", new Object[] {
        inputs.getText("arg1")
    } );
    so_pagarProductoCompraSetResults(webAppAccess, results);
}


/**
 * Generated Method [so_pagarProductoCompraSetResults]
 */
public void so_pagarProductoCompraSetResults(WebAppAccess webAppAccess, IXml operationResults)
{
    IXml results = XmlUtil.create("comunResponseType");
    if (operationResults == null) {
        operationResults = XmlUtil.create("data");
    }
    XmlUtil.copyAttributes(operationResults,results,false);
    IXml data = operationResults;
    results.copyContent(data);
    webAppAccess.getVariables().setXml("so_pagarProductoCompraResults", results);
}


/**
 * Generated Method [so_regInicioTransaccionPagoTCInitInputs]
 */
public void so_regInicioTransaccionPagoTCInitInputs(WebAppAccess webAppAccess)
{
    IXml inputs = webAppAccess.getVariables().getXml("so_regInicioTransaccionPagoTCTargetInputStructure").cloneElement();
    IXml data = webAppAccess.getVariables().getXml("so_regInicioTransaccionPagoTCInputs");
    if (data == null) {
        data = XmlUtil.create("inputRestRequest");
    }
    inputs.setText("arg1", DataConverter.toString(data.getText("requestJson")));
    webAppAccess.getVariables().setXml("so_regInicioTransaccionPagoTCCalledActionInputs", inputs);
}


/**
 * Generated Method [so_regInicioTransaccionPagoTCExecute]
 */
public void so_regInicioTransaccionPagoTCExecute(WebAppAccess webAppAccess)
{
    so_regInicioTransaccionPagoTCInitInputs(webAppAccess);
    IXml inputs = webAppAccess.getVariables().getXml("so_regInicioTransaccionPagoTCCalledActionInputs");
    IXml results = (IXml)webAppAccess.callMethod("ljo_comprasypagos.regInicioTransaccionPagoTC", new Object[] {
        inputs.getText("arg1")
    } );
    so_regInicioTransaccionPagoTCSetResults(webAppAccess, results);
}


/**
 * Generated Method [so_regInicioTransaccionPagoTCSetResults]
 */
public void so_regInicioTransaccionPagoTCSetResults(WebAppAccess webAppAccess, IXml operationResults)
{
    IXml results = XmlUtil.create("comunResponseType");
    if (operationResults == null) {
        operationResults = XmlUtil.create("data");
    }
    XmlUtil.copyAttributes(operationResults,results,false);
    IXml data = operationResults;
    results.copyContent(data);
    webAppAccess.getVariables().setXml("so_regInicioTransaccionPagoTCResults", results);
}


/**
 * Generated Method [so_regFinTransaccionPagoTCInitInputs]
 */
public void so_regFinTransaccionPagoTCInitInputs(WebAppAccess webAppAccess)
{
    IXml inputs = webAppAccess.getVariables().getXml("so_regFinTransaccionPagoTCTargetInputStructure").cloneElement();
    IXml data = webAppAccess.getVariables().getXml("so_regFinTransaccionPagoTCInputs");
    if (data == null) {
        data = XmlUtil.create("inputRestRequest");
    }
    inputs.setText("arg1", DataConverter.toString(data.getText("requestJson")));
    webAppAccess.getVariables().setXml("so_regFinTransaccionPagoTCCalledActionInputs", inputs);
}


/**
 * Generated Method [so_regFinTransaccionPagoTCExecute]
 */
public void so_regFinTransaccionPagoTCExecute(WebAppAccess webAppAccess)
{
    so_regFinTransaccionPagoTCInitInputs(webAppAccess);
    IXml inputs = webAppAccess.getVariables().getXml("so_regFinTransaccionPagoTCCalledActionInputs");
    IXml results = (IXml)webAppAccess.callMethod("ljo_comprasypagos.regFinTransaccionPagoTC", new Object[] {
        inputs.getText("arg1")
    } );
    so_regFinTransaccionPagoTCSetResults(webAppAccess, results);
}


/**
 * Generated Method [so_regFinTransaccionPagoTCSetResults]
 */
public void so_regFinTransaccionPagoTCSetResults(WebAppAccess webAppAccess, IXml operationResults)
{
    IXml results = XmlUtil.create("comunResponseType");
    if (operationResults == null) {
        operationResults = XmlUtil.create("data");
    }
    XmlUtil.copyAttributes(operationResults,results,false);
    IXml data = operationResults;
    results.copyContent(data);
    webAppAccess.getVariables().setXml("so_regFinTransaccionPagoTCResults", results);
}


/**
 * Generated Method [so_obtenerCreditoSaldoProductoInitInputs]
 */
public void so_obtenerCreditoSaldoProductoInitInputs(WebAppAccess webAppAccess)
{
    IXml inputs = webAppAccess.getVariables().getXml("so_obtenerCreditoSaldoProductoTargetInputStructure").cloneElement();
    IXml data = webAppAccess.getVariables().getXml("so_obtenerCreditoSaldoProductoInputs");
    if (data == null) {
        data = XmlUtil.create("inputRestRequest");
    }
    inputs.setText("arg1", DataConverter.toString(data.getText("requestJson")));
    webAppAccess.getVariables().setXml("so_obtenerCreditoSaldoProductoCalledActionInputs", inputs);
}


/**
 * Generated Method [so_obtenerCreditoSaldoProductoExecute]
 */
public void so_obtenerCreditoSaldoProductoExecute(WebAppAccess webAppAccess)
{
    so_obtenerCreditoSaldoProductoInitInputs(webAppAccess);
    IXml inputs = webAppAccess.getVariables().getXml("so_obtenerCreditoSaldoProductoCalledActionInputs");
    IXml results = (IXml)webAppAccess.callMethod("ljo_comprasypagos.obtenerCreditoSaldoProducto", new Object[] {
        inputs.getText("arg1")
    } );
    so_obtenerCreditoSaldoProductoSetResults(webAppAccess, results);
}


/**
 * Generated Method [so_obtenerCreditoSaldoProductoSetResults]
 */
public void so_obtenerCreditoSaldoProductoSetResults(WebAppAccess webAppAccess, IXml operationResults)
{
    IXml results = XmlUtil.create("comunResponseType");
    if (operationResults == null) {
        operationResults = XmlUtil.create("data");
    }
    XmlUtil.copyAttributes(operationResults,results,false);
    IXml data = operationResults;
    results.copyContent(data);
    webAppAccess.getVariables().setXml("so_obtenerCreditoSaldoProductoResults", results);
}


/**
 * Generated Method [so_enviarTokenxSMSInitInputs]
 */
public void so_enviarTokenxSMSInitInputs(WebAppAccess webAppAccess)
{
    IXml inputs = webAppAccess.getVariables().getXml("so_enviarTokenxSMSTargetInputStructure").cloneElement();
    IXml data = webAppAccess.getVariables().getXml("so_enviarTokenxSMSInputs");
    if (data == null) {
        data = XmlUtil.create("inputRestRequest");
    }
    inputs.setText("arg1", DataConverter.toString(data.getText("requestJson")));
    webAppAccess.getVariables().setXml("so_enviarTokenxSMSCalledActionInputs", inputs);
}


/**
 * Generated Method [so_enviarTokenxSMSExecute]
 */
public void so_enviarTokenxSMSExecute(WebAppAccess webAppAccess)
{
    so_enviarTokenxSMSInitInputs(webAppAccess);
    IXml inputs = webAppAccess.getVariables().getXml("so_enviarTokenxSMSCalledActionInputs");
    IXml results = (IXml)webAppAccess.callMethod("ljo_comprasypagos.enviarTokenxSMS", new Object[] {
        inputs.getText("arg1")
    } );
    so_enviarTokenxSMSSetResults(webAppAccess, results);
}


/**
 * Generated Method [so_enviarTokenxSMSSetResults]
 */
public void so_enviarTokenxSMSSetResults(WebAppAccess webAppAccess, IXml operationResults)
{
    IXml results = XmlUtil.create("comunResponseType");
    if (operationResults == null) {
        operationResults = XmlUtil.create("data");
    }
    XmlUtil.copyAttributes(operationResults,results,false);
    IXml data = operationResults;
    results.copyContent(data);
    webAppAccess.getVariables().setXml("so_enviarTokenxSMSResults", results);
}


/**
 * Generated Method [so_validarTokenIngresadoInitInputs]
 */
public void so_validarTokenIngresadoInitInputs(WebAppAccess webAppAccess)
{
    IXml inputs = webAppAccess.getVariables().getXml("so_validarTokenIngresadoTargetInputStructure").cloneElement();
    IXml data = webAppAccess.getVariables().getXml("so_validarTokenIngresadoInputs");
    if (data == null) {
        data = XmlUtil.create("inputRestRequest");
    }
    inputs.setText("arg1", DataConverter.toString(data.getText("requestJson")));
    webAppAccess.getVariables().setXml("so_validarTokenIngresadoCalledActionInputs", inputs);
}


/**
 * Generated Method [so_validarTokenIngresadoExecute]
 */
public void so_validarTokenIngresadoExecute(WebAppAccess webAppAccess)
{
    so_validarTokenIngresadoInitInputs(webAppAccess);
    IXml inputs = webAppAccess.getVariables().getXml("so_validarTokenIngresadoCalledActionInputs");
    IXml results = (IXml)webAppAccess.callMethod("ljo_comprasypagos.validarTokenIngresado", new Object[] {
        inputs.getText("arg1")
    } );
    so_validarTokenIngresadoSetResults(webAppAccess, results);
}


/**
 * Generated Method [so_validarTokenIngresadoSetResults]
 */
public void so_validarTokenIngresadoSetResults(WebAppAccess webAppAccess, IXml operationResults)
{
    IXml results = XmlUtil.create("comunResponseType");
    if (operationResults == null) {
        operationResults = XmlUtil.create("data");
    }
    XmlUtil.copyAttributes(operationResults,results,false);
    IXml data = operationResults;
    results.copyContent(data);
    webAppAccess.getVariables().setXml("so_validarTokenIngresadoResults", results);
}


/**
 * Generated Method [so_validarUsuarioLDAPInitInputs]
 */
public void so_validarUsuarioLDAPInitInputs(WebAppAccess webAppAccess)
{
    IXml inputs = webAppAccess.getVariables().getXml("so_validarUsuarioLDAPTargetInputStructure").cloneElement();
    IXml data = webAppAccess.getVariables().getXml("so_validarUsuarioLDAPInputs");
    if (data == null) {
        data = XmlUtil.create("inputRestRequest");
    }
    inputs.setText("arg1", DataConverter.toString(data.getText("requestJson")));
    webAppAccess.getVariables().setXml("so_validarUsuarioLDAPCalledActionInputs", inputs);
}


/**
 * Generated Method [so_validarUsuarioLDAPExecute]
 */
public void so_validarUsuarioLDAPExecute(WebAppAccess webAppAccess)
{
    so_validarUsuarioLDAPInitInputs(webAppAccess);
    IXml inputs = webAppAccess.getVariables().getXml("so_validarUsuarioLDAPCalledActionInputs");
    IXml results = (IXml)webAppAccess.callMethod("ljo_comprasypagos.validarUsuarioLDAP", new Object[] {
        inputs.getText("arg1")
    } );
    so_validarUsuarioLDAPSetResults(webAppAccess, results);
}


/**
 * Generated Method [so_validarUsuarioLDAPSetResults]
 */
public void so_validarUsuarioLDAPSetResults(WebAppAccess webAppAccess, IXml operationResults)
{
    IXml results = XmlUtil.create("comunResponseType");
    if (operationResults == null) {
        operationResults = XmlUtil.create("data");
    }
    XmlUtil.copyAttributes(operationResults,results,false);
    IXml data = operationResults;
    results.copyContent(data);
    webAppAccess.getVariables().setXml("so_validarUsuarioLDAPResults", results);
}


/**
 * Generated Method [so_validarProductoCompraInitInputs]
 */
public void so_validarProductoCompraInitInputs(WebAppAccess webAppAccess)
{
    IXml inputs = webAppAccess.getVariables().getXml("so_validarProductoCompraTargetInputStructure").cloneElement();
    IXml data = webAppAccess.getVariables().getXml("so_validarProductoCompraInputs");
    if (data == null) {
        data = XmlUtil.create("inputRestRequest");
    }
    inputs.setText("arg1", DataConverter.toString(data.getText("requestJson")));
    webAppAccess.getVariables().setXml("so_validarProductoCompraCalledActionInputs", inputs);
}


/**
 * Generated Method [so_validarProductoCompraExecute]
 */
public void so_validarProductoCompraExecute(WebAppAccess webAppAccess)
{
    so_validarProductoCompraInitInputs(webAppAccess);
    IXml inputs = webAppAccess.getVariables().getXml("so_validarProductoCompraCalledActionInputs");
    IXml results = (IXml)webAppAccess.callMethod("ljo_comprasypagos.validarProductoCompra", new Object[] {
        inputs.getText("arg1")
    } );
    so_validarProductoCompraSetResults(webAppAccess, results);
}


/**
 * Generated Method [so_validarProductoCompraSetResults]
 */
public void so_validarProductoCompraSetResults(WebAppAccess webAppAccess, IXml operationResults)
{
    IXml results = XmlUtil.create("comunResponseType");
    if (operationResults == null) {
        operationResults = XmlUtil.create("data");
    }
    XmlUtil.copyAttributes(operationResults,results,false);
    IXml data = operationResults;
    results.copyContent(data);
    webAppAccess.getVariables().setXml("so_validarProductoCompraResults", results);
}


/**
 * Generated Method [so_validarRoamingActivoInitInputs]
 */
public void so_validarRoamingActivoInitInputs(WebAppAccess webAppAccess)
{
    IXml inputs = webAppAccess.getVariables().getXml("so_validarRoamingActivoTargetInputStructure").cloneElement();
    IXml data = webAppAccess.getVariables().getXml("so_validarRoamingActivoInputs");
    if (data == null) {
        data = XmlUtil.create("inputRestRequest");
    }
    inputs.setText("arg1", DataConverter.toString(data.getText("requestJson")));
    webAppAccess.getVariables().setXml("so_validarRoamingActivoCalledActionInputs", inputs);
}


/**
 * Generated Method [so_validarRoamingActivoExecute]
 */
public void so_validarRoamingActivoExecute(WebAppAccess webAppAccess)
{
    so_validarRoamingActivoInitInputs(webAppAccess);
    IXml inputs = webAppAccess.getVariables().getXml("so_validarRoamingActivoCalledActionInputs");
    IXml results = (IXml)webAppAccess.callMethod("ljo_consultascompras.validarRomingActivo", new Object[] {
        inputs.getText("arg1")
    } );
    so_validarRoamingActivoSetResults(webAppAccess, results);
}


/**
 * Generated Method [so_validarRoamingActivoSetResults]
 */
public void so_validarRoamingActivoSetResults(WebAppAccess webAppAccess, IXml operationResults)
{
    IXml results = XmlUtil.create("comunResponseType");
    if (operationResults == null) {
        operationResults = XmlUtil.create("data");
    }
    XmlUtil.copyAttributes(operationResults,results,false);
    IXml data = operationResults;
    results.copyContent(data);
    webAppAccess.getVariables().setXml("so_validarRoamingActivoResults", results);
}


/**
 * Generated Method [so_obtenerTipoClienteNoAutenticadoInitInputs]
 */
public void so_obtenerTipoClienteNoAutenticadoInitInputs(WebAppAccess webAppAccess)
{
    IXml inputs = webAppAccess.getVariables().getXml("so_obtenerTipoClienteNoAutenticadoTargetInputStructure").cloneElement();
    IXml data = webAppAccess.getVariables().getXml("so_obtenerTipoClienteNoAutenticadoInputs");
    if (data == null) {
        data = XmlUtil.create("inputRestRequest");
    }
    inputs.setText("arg1", DataConverter.toString(data.getText("requestJson")));
    webAppAccess.getVariables().setXml("so_obtenerTipoClienteNoAutenticadoCalledActionInputs", inputs);
}


/**
 * Generated Method [so_obtenerTipoClienteNoAutenticadoExecute]
 */
public void so_obtenerTipoClienteNoAutenticadoExecute(WebAppAccess webAppAccess)
{
    so_obtenerTipoClienteNoAutenticadoInitInputs(webAppAccess);
    IXml inputs = webAppAccess.getVariables().getXml("so_obtenerTipoClienteNoAutenticadoCalledActionInputs");
    IXml results = (IXml)webAppAccess.callMethod("ljo_comprasypagos.obtenerTipoClienteNoAutenticado", new Object[] {
        inputs.getText("arg1")
    } );
    so_obtenerTipoClienteNoAutenticadoSetResults(webAppAccess, results);
}


/**
 * Generated Method [so_obtenerTipoClienteNoAutenticadoSetResults]
 */
public void so_obtenerTipoClienteNoAutenticadoSetResults(WebAppAccess webAppAccess, IXml operationResults)
{
    IXml results = XmlUtil.create("comunResponseType");
    if (operationResults == null) {
        operationResults = XmlUtil.create("data");
    }
    XmlUtil.copyAttributes(operationResults,results,false);
    IXml data = operationResults;
    results.copyContent(data);
    webAppAccess.getVariables().setXml("so_obtenerTipoClienteNoAutenticadoResults", results);
}


/**
 * Generated Method [so_enviarNotificacionesInitInputs]
 */
public void so_enviarNotificacionesInitInputs(WebAppAccess webAppAccess)
{
    IXml inputs = webAppAccess.getVariables().getXml("so_enviarNotificacionesTargetInputStructure").cloneElement();
    IXml data = webAppAccess.getVariables().getXml("so_enviarNotificacionesInputs");
    if (data == null) {
        data = XmlUtil.create("inputRestRequest");
    }
    inputs.setText("arg1", DataConverter.toString(data.getText("requestJson")));
    webAppAccess.getVariables().setXml("so_enviarNotificacionesCalledActionInputs", inputs);
}


/**
 * Generated Method [so_enviarNotificacionesExecute]
 */
public void so_enviarNotificacionesExecute(WebAppAccess webAppAccess)
{
    so_enviarNotificacionesInitInputs(webAppAccess);
    IXml inputs = webAppAccess.getVariables().getXml("so_enviarNotificacionesCalledActionInputs");
    IXml results = (IXml)webAppAccess.callMethod("ljo_notificacionescompras.enviarNotificacion", new Object[] {
        inputs.getText("arg1")
    } );
    so_enviarNotificacionesSetResults(webAppAccess, results);
}


/**
 * Generated Method [so_enviarNotificacionesSetResults]
 */
public void so_enviarNotificacionesSetResults(WebAppAccess webAppAccess, IXml operationResults)
{
    IXml results = XmlUtil.create("comunResponseType");
    if (operationResults == null) {
        operationResults = XmlUtil.create("data");
    }
    XmlUtil.copyAttributes(operationResults,results,false);
    IXml data = operationResults;
    results.copyContent(data);
    webAppAccess.getVariables().setXml("so_enviarNotificacionesResults", results);
}


/**
 * Generated Method [so_obtenerPaquetesSugeridosInitInputs]
 */
public void so_obtenerPaquetesSugeridosInitInputs(WebAppAccess webAppAccess)
{
    IXml inputs = webAppAccess.getVariables().getXml("so_obtenerPaquetesSugeridosTargetInputStructure").cloneElement();
    IXml data = webAppAccess.getVariables().getXml("so_obtenerPaquetesSugeridosInputs");
    if (data == null) {
        data = XmlUtil.create("inputRestRequest");
    }
    inputs.setText("arg1", DataConverter.toString(data.getText("requestJson")));
    webAppAccess.getVariables().setXml("so_obtenerPaquetesSugeridosCalledActionInputs", inputs);
}


/**
 * Generated Method [so_obtenerPaquetesSugeridosExecute]
 */
public void so_obtenerPaquetesSugeridosExecute(WebAppAccess webAppAccess)
{
    so_obtenerPaquetesSugeridosInitInputs(webAppAccess);
    IXml inputs = webAppAccess.getVariables().getXml("so_obtenerPaquetesSugeridosCalledActionInputs");
    IXml results = (IXml)webAppAccess.callMethod("ljo_consultascompras.obtenerPaquetesSugeridos", new Object[] {
        inputs.getText("arg1")
    } );
    so_obtenerPaquetesSugeridosSetResults(webAppAccess, results);
}


/**
 * Generated Method [so_obtenerPaquetesSugeridosSetResults]
 */
public void so_obtenerPaquetesSugeridosSetResults(WebAppAccess webAppAccess, IXml operationResults)
{
    IXml results = XmlUtil.create("comunResponseType");
    if (operationResults == null) {
        operationResults = XmlUtil.create("data");
    }
    XmlUtil.copyAttributes(operationResults,results,false);
    IXml data = operationResults;
    results.copyContent(data);
    webAppAccess.getVariables().setXml("so_obtenerPaquetesSugeridosResults", results);
}


/**
 * Generated Method [so_obetenerSessionExecute]
 */
public void so_obetenerSessionExecute(WebAppAccess webAppAccess)
{
    IXml results = (IXml)webAppAccess.callMethod("ljo_sessiones.obtenerVariablesSession");
    so_obetenerSessionSetResults(webAppAccess, results);
}


/**
 * Generated Method [so_obetenerSessionSetResults]
 */
public void so_obetenerSessionSetResults(WebAppAccess webAppAccess, IXml operationResults)
{
    IXml results = XmlUtil.create("comunResponseType");
    if (operationResults == null) {
        operationResults = XmlUtil.create("data");
    }
    XmlUtil.copyAttributes(operationResults,results,false);
    IXml data = operationResults;
    results.copyContent(data);
    webAppAccess.getVariables().setXml("so_obetenerSessionResults", results);
}


/**
 * Generated Method [so_confirmarAdelantoInitInputs]
 */
public void so_confirmarAdelantoInitInputs(WebAppAccess webAppAccess)
{
    IXml inputs = webAppAccess.getVariables().getXml("so_confirmarAdelantoTargetInputStructure").cloneElement();
    IXml data = webAppAccess.getVariables().getXml("so_confirmarAdelantoInputs");
    if (data == null) {
        data = XmlUtil.create("inputRestRequest");
    }
    inputs.setText("arg1", DataConverter.toString(data.getText("requestJson")));
    webAppAccess.getVariables().setXml("so_confirmarAdelantoCalledActionInputs", inputs);
}


/**
 * Generated Method [so_confirmarAdelantoExecute]
 */
public void so_confirmarAdelantoExecute(WebAppAccess webAppAccess)
{
    so_confirmarAdelantoInitInputs(webAppAccess);
    IXml inputs = webAppAccess.getVariables().getXml("so_confirmarAdelantoCalledActionInputs");
    IXml results = (IXml)webAppAccess.callMethod("ljo_validaciones.confirmarAdelanto", new Object[] {
        inputs.getText("arg1")
    } );
    so_confirmarAdelantoSetResults(webAppAccess, results);
}


/**
 * Generated Method [so_confirmarAdelantoSetResults]
 */
public void so_confirmarAdelantoSetResults(WebAppAccess webAppAccess, IXml operationResults)
{
    IXml results = XmlUtil.create("comunResponseType");
    if (operationResults == null) {
        operationResults = XmlUtil.create("data");
    }
    XmlUtil.copyAttributes(operationResults,results,false);
    IXml data = operationResults;
    results.copyContent(data);
    webAppAccess.getVariables().setXml("so_confirmarAdelantoResults", results);
}


/**
 * Generated Method [so_onComprasPagosRequestExecute]
 */
public void so_onComprasPagosRequestExecute(WebAppAccess webAppAccess)
{
    webAppAccess.callMethod("ljo_comprasypagos.onComprasPagosRequest");
}


/**
 * Generated Method [so_mantenimientoFavoritosInitInputs]
 */
public void so_mantenimientoFavoritosInitInputs(WebAppAccess webAppAccess)
{
    IXml inputs = webAppAccess.getVariables().getXml("so_mantenimientoFavoritosTargetInputStructure").cloneElement();
    IXml data = webAppAccess.getVariables().getXml("so_mantenimientoFavoritosInputs");
    if (data == null) {
        data = XmlUtil.create("inputRestRequest");
    }
    inputs.setText("arg1", DataConverter.toString(data.getText("requestJson")));
    webAppAccess.getVariables().setXml("so_mantenimientoFavoritosCalledActionInputs", inputs);
}


/**
 * Generated Method [so_mantenimientoFavoritosExecute]
 */
public void so_mantenimientoFavoritosExecute(WebAppAccess webAppAccess)
{
    so_mantenimientoFavoritosInitInputs(webAppAccess);
    IXml inputs = webAppAccess.getVariables().getXml("so_mantenimientoFavoritosCalledActionInputs");
    IXml results = (IXml)webAppAccess.callMethod("ljo_comprasypagos.mantenimientoFavoritos", new Object[] {
        inputs.getText("arg1")
    } );
    so_mantenimientoFavoritosSetResults(webAppAccess, results);
}


/**
 * Generated Method [so_mantenimientoFavoritosSetResults]
 */
public void so_mantenimientoFavoritosSetResults(WebAppAccess webAppAccess, IXml operationResults)
{
    IXml results = XmlUtil.create("comunResponseType");
    if (operationResults == null) {
        operationResults = XmlUtil.create("data");
    }
    XmlUtil.copyAttributes(operationResults,results,false);
    IXml data = operationResults;
    results.copyContent(data);
    webAppAccess.getVariables().setXml("so_mantenimientoFavoritosResults", results);
}


/**
 * Generated Method [so_registrarLogSPInitInputs]
 */
public void so_registrarLogSPInitInputs(WebAppAccess webAppAccess)
{
    IXml inputs = webAppAccess.getVariables().getXml("so_registrarLogSPTargetInputStructure").cloneElement();
    IXml data = webAppAccess.getVariables().getXml("so_registrarLogSPInputs");
    if (data == null) {
        data = XmlUtil.create("inputRestRequest");
    }
    inputs.setText("arg1", DataConverter.toString(data.getText("requestJson")));
    inputs.setText("arg2", DataConverter.toString(data.getText("comentario")));
    webAppAccess.getVariables().setXml("so_registrarLogSPCalledActionInputs", inputs);
}


/**
 * Generated Method [so_registrarLogSPExecute]
 */
public void so_registrarLogSPExecute(WebAppAccess webAppAccess)
{
    so_registrarLogSPInitInputs(webAppAccess);
    IXml inputs = webAppAccess.getVariables().getXml("so_registrarLogSPCalledActionInputs");
    IXml results = (IXml)webAppAccess.callMethod("ljo_comprasypagos.registrarLogSP", new Object[] {
        inputs.getText("arg1")
    } );
    so_registrarLogSPSetResults(webAppAccess, results);
}


/**
 * Generated Method [so_registrarLogSPSetResults]
 */
public void so_registrarLogSPSetResults(WebAppAccess webAppAccess, IXml operationResults)
{
    IXml results = XmlUtil.create("comunResponseType");
    if (operationResults == null) {
        operationResults = XmlUtil.create("data");
    }
    XmlUtil.copyAttributes(operationResults,results,false);
    IXml data = operationResults;
    results.copyContent(data);
    webAppAccess.getVariables().setXml("so_registrarLogSPResults", results);
}


/**
 * Generated Method [so_registrarRecargaTCInitInputs]
 */
public void so_registrarRecargaTCInitInputs(WebAppAccess webAppAccess)
{
    IXml inputs = webAppAccess.getVariables().getXml("so_registrarRecargaTCTargetInputStructure").cloneElement();
    IXml data = webAppAccess.getVariables().getXml("so_registrarRecargaTCInputs");
    if (data == null) {
        data = XmlUtil.create("inputRestRequest");
    }
    inputs.setText("arg1", DataConverter.toString(data.getText("requestJson")));
    webAppAccess.getVariables().setXml("so_registrarRecargaTCCalledActionInputs", inputs);
}


/**
 * Generated Method [so_registrarRecargaTCExecute]
 */
public void so_registrarRecargaTCExecute(WebAppAccess webAppAccess)
{
    so_registrarRecargaTCInitInputs(webAppAccess);
    IXml inputs = webAppAccess.getVariables().getXml("so_registrarRecargaTCCalledActionInputs");
    IXml results = (IXml)webAppAccess.callMethod("ljo_comprasypagos.registrarRecargaTC", new Object[] {
        inputs.getText("arg1")
    } );
    so_registrarRecargaTCSetResults(webAppAccess, results);
}


/**
 * Generated Method [so_registrarRecargaTCSetResults]
 */
public void so_registrarRecargaTCSetResults(WebAppAccess webAppAccess, IXml operationResults)
{
    IXml results = XmlUtil.create("comunResponseType");
    if (operationResults == null) {
        operationResults = XmlUtil.create("data");
    }
    XmlUtil.copyAttributes(operationResults,results,false);
    IXml data = operationResults;
    results.copyContent(data);
    webAppAccess.getVariables().setXml("so_registrarRecargaTCResults", results);
}


/**
 * Generated Method [so_finalizarRecargaTCInitInputs]
 */
public void so_finalizarRecargaTCInitInputs(WebAppAccess webAppAccess)
{
    IXml inputs = webAppAccess.getVariables().getXml("so_finalizarRecargaTCTargetInputStructure").cloneElement();
    IXml data = webAppAccess.getVariables().getXml("so_finalizarRecargaTCInputs");
    if (data == null) {
        data = XmlUtil.create("inputRestRequest");
    }
    inputs.setText("arg1", DataConverter.toString(data.getText("requestJson")));
    webAppAccess.getVariables().setXml("so_finalizarRecargaTCCalledActionInputs", inputs);
}


/**
 * Generated Method [so_finalizarRecargaTCExecute]
 */
public void so_finalizarRecargaTCExecute(WebAppAccess webAppAccess)
{
    so_finalizarRecargaTCInitInputs(webAppAccess);
    IXml inputs = webAppAccess.getVariables().getXml("so_finalizarRecargaTCCalledActionInputs");
    IXml results = (IXml)webAppAccess.callMethod("ljo_comprasypagos.finalizarRecargaTC", new Object[] {
        inputs.getText("arg1")
    } );
    so_finalizarRecargaTCSetResults(webAppAccess, results);
}


/**
 * Generated Method [so_finalizarRecargaTCSetResults]
 */
public void so_finalizarRecargaTCSetResults(WebAppAccess webAppAccess, IXml operationResults)
{
    IXml results = XmlUtil.create("comunResponseType");
    if (operationResults == null) {
        operationResults = XmlUtil.create("data");
    }
    XmlUtil.copyAttributes(operationResults,results,false);
    IXml data = operationResults;
    results.copyContent(data);
    webAppAccess.getVariables().setXml("so_finalizarRecargaTCResults", results);
}


/**
 * Generated Method [so_validarDegradacionInitInputs]
 */
public void so_validarDegradacionInitInputs(WebAppAccess webAppAccess)
{
    IXml inputs = webAppAccess.getVariables().getXml("so_validarDegradacionTargetInputStructure").cloneElement();
    IXml data = webAppAccess.getVariables().getXml("so_validarDegradacionInputs");
    if (data == null) {
        data = XmlUtil.create("inputRestRequest");
    }
    inputs.setText("arg1", DataConverter.toString(data.getText("requestJson")));
    webAppAccess.getVariables().setXml("so_validarDegradacionCalledActionInputs", inputs);
}


/**
 * Generated Method [so_validarDegradacionExecute]
 */
public void so_validarDegradacionExecute(WebAppAccess webAppAccess)
{
    so_validarDegradacionInitInputs(webAppAccess);
    IXml inputs = webAppAccess.getVariables().getXml("so_validarDegradacionCalledActionInputs");
    IXml results = (IXml)webAppAccess.callMethod("ljo_comprasypagos.validarDegradacion", new Object[] {
        inputs.getText("arg1")
    } );
    so_validarDegradacionSetResults(webAppAccess, results);
}


/**
 * Generated Method [so_validarDegradacionSetResults]
 */
public void so_validarDegradacionSetResults(WebAppAccess webAppAccess, IXml operationResults)
{
    IXml results = XmlUtil.create("comunResponseType");
    if (operationResults == null) {
        operationResults = XmlUtil.create("data");
    }
    XmlUtil.copyAttributes(operationResults,results,false);
    IXml data = operationResults;
    results.copyContent(data);
    webAppAccess.getVariables().setXml("so_validarDegradacionResults", results);
}


/**
 * Generated Method [so_obtenerSaldoInitInputs]
 */
public void so_obtenerSaldoInitInputs(WebAppAccess webAppAccess)
{
    IXml inputs = webAppAccess.getVariables().getXml("so_obtenerSaldoTargetInputStructure").cloneElement();
    IXml data = webAppAccess.getVariables().getXml("so_obtenerSaldoInputs");
    if (data == null) {
        data = XmlUtil.create("inputRestRequest");
    }
    inputs.setText("arg1", DataConverter.toString(data.getText("requestJson")));
    webAppAccess.getVariables().setXml("so_obtenerSaldoCalledActionInputs", inputs);
}


/**
 * Generated Method [so_obtenerSaldoExecute]
 */
public void so_obtenerSaldoExecute(WebAppAccess webAppAccess)
{
    so_obtenerSaldoInitInputs(webAppAccess);
    IXml inputs = webAppAccess.getVariables().getXml("so_obtenerSaldoCalledActionInputs");
    IXml results = (IXml)webAppAccess.callMethod("ljo_comprasypagos.obtenerSaldo", new Object[] {
        inputs.getText("arg1")
    } );
    so_obtenerSaldoSetResults(webAppAccess, results);
}


/**
 * Generated Method [so_obtenerSaldoSetResults]
 */
public void so_obtenerSaldoSetResults(WebAppAccess webAppAccess, IXml operationResults)
{
    IXml results = XmlUtil.create("comunResponseType");
    if (operationResults == null) {
        operationResults = XmlUtil.create("data");
    }
    XmlUtil.copyAttributes(operationResults,results,false);
    IXml data = operationResults;
    results.copyContent(data);
    webAppAccess.getVariables().setXml("so_obtenerSaldoResults", results);
}


/**
 * Generated Method [shd_variableSesion_createHelper]
 */
public Object shd_variableSesion_createHelper(WebAppAccess webAppAccess)
{
    com.bowstreet.builders.webapp.methods.SharedVariable helper = new com.bowstreet.builders.webapp.methods.SharedVariable();
    helper.setName("shd_variableSesion");
    return helper;
}

/**
 * Generated Method [shd_varibleSessionTemp_createHelper]
 */
public Object shd_varibleSessionTemp_createHelper(WebAppAccess webAppAccess)
{
    com.bowstreet.builders.webapp.methods.SharedVariable helper = new com.bowstreet.builders.webapp.methods.SharedVariable();
    helper.setName("shd_varibleSessionTemp");
    return helper;
}

/**
 * Generated Method [shd_variableContadorRequest_createHelper]
 */
public Object shd_variableContadorRequest_createHelper(WebAppAccess webAppAccess)
{
    com.bowstreet.builders.webapp.methods.SharedVariable helper = new com.bowstreet.builders.webapp.methods.SharedVariable();
    helper.setName("shd_variableContadorRequest");
    return helper;
}


}
