/**
 * Title:        _ComprasyPagos
 *
 * Licensed Materials - Property of IBM
 * 5724-O03
 * Copyright 2006, 2007. IBM Corp. All rights reserved.
 * US Government Users Restricted Rights - Use, duplication or disclosure restricted by GSA ADP Schedule Contract with IBM Corp.
 * See Web Experience Factory ( product id 5724-O03 ) product license for terms and conditions of use.
 *
 * Description:  Generated methods class for IBM Web Experience Factory application.
 *
 * This code was automatically generated at 05:03:29 PM on mar 29, 2022
 * by the IBM Web Experience Factory -- do not edit manually.
 * Generated using the following Profiles - Sin perfil.
 *
 */
package genjava;


/* begin method imports */
import com.bowstreet.builders.webapp.methods.SharedVariable;
import com.bowstreet.builders.webapp.methods.WebAppAccessConsumer;
import com.bowstreet.builders.webapp.ServiceConsumer2DataHelper;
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
public class _ComprasyPagos  implements IExemplar
{

/**
 * Creates a new instance of this class
 */
public Object newInstance()
{
   return new _ComprasyPagos();
}

/*begin*/
/**
 * Generated Method [main]
 */
public void main(WebAppAccess webAppAccess)
{
    Object returnValue = null;

    // Line 1: ip_main
    returnValue = webAppAccess.processAction("ip_main");
}


/**
 * Generated Method [sc_CompasyPagosSo_obtenerTipoCliente]
 */
public IXml sc_CompasyPagosSo_obtenerTipoCliente(WebAppAccess webAppAccess)
{
//	The following webapp variables should be populated prior to invoking this method.
//	sc_CompasyPagosSo_obtenerTipoClienteInputs

	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_obtenerTipoCliente", Boolean.FALSE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_obtenerTipoClienteWithArgs]
 */
public IXml sc_CompasyPagosSo_obtenerTipoClienteWithArgs(WebAppAccess webAppAccess, String arg1)
{
	com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_obtenerTipoClienteInputs/inputRestRequest/requestJson", arg1, false );
	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_obtenerTipoCliente", Boolean.TRUE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_obtenerCaptcha]
 */
public IXml sc_CompasyPagosSo_obtenerCaptcha(WebAppAccess webAppAccess)
{
	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_obtenerCaptcha", Boolean.FALSE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_obtenerCategoria]
 */
public IXml sc_CompasyPagosSo_obtenerCategoria(WebAppAccess webAppAccess)
{
//	The following webapp variables should be populated prior to invoking this method.
//	sc_CompasyPagosSo_obtenerCategoriaInputs

	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_obtenerCategoria", Boolean.FALSE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_obtenerCategoriaWithArgs]
 */
public IXml sc_CompasyPagosSo_obtenerCategoriaWithArgs(WebAppAccess webAppAccess, String arg1)
{
	com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_obtenerCategoriaInputs/inputRestRequest/requestJson", arg1, false );
	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_obtenerCategoria", Boolean.TRUE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_obtenerOfertasxCategoria]
 */
public IXml sc_CompasyPagosSo_obtenerOfertasxCategoria(WebAppAccess webAppAccess)
{
//	The following webapp variables should be populated prior to invoking this method.
//	sc_CompasyPagosSo_obtenerOfertasxCategoriaInputs

	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_obtenerOfertasxCategoria", Boolean.FALSE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_obtenerOfertasxCategoriaWithArgs]
 */
public IXml sc_CompasyPagosSo_obtenerOfertasxCategoriaWithArgs(WebAppAccess webAppAccess, String arg1)
{
	com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_obtenerOfertasxCategoriaInputs/inputRestRequest/requestJson", arg1, false );
	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_obtenerOfertasxCategoria", Boolean.TRUE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_obtenerMetodosdePago]
 */
public IXml sc_CompasyPagosSo_obtenerMetodosdePago(WebAppAccess webAppAccess)
{
//	The following webapp variables should be populated prior to invoking this method.
//	sc_CompasyPagosSo_obtenerMetodosdePagoInputs

	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_obtenerMetodosdePago", Boolean.FALSE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_obtenerMetodosdePagoWithArgs]
 */
public IXml sc_CompasyPagosSo_obtenerMetodosdePagoWithArgs(WebAppAccess webAppAccess, String arg1)
{
	com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_obtenerMetodosdePagoInputs/inputRestRequest/requestJson", arg1, false );
	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_obtenerMetodosdePago", Boolean.TRUE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_pagarProductoCompra]
 */
public IXml sc_CompasyPagosSo_pagarProductoCompra(WebAppAccess webAppAccess)
{
//	The following webapp variables should be populated prior to invoking this method.
//	sc_CompasyPagosSo_pagarProductoCompraInputs

	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_pagarProductoCompra", Boolean.FALSE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_pagarProductoCompraWithArgs]
 */
public IXml sc_CompasyPagosSo_pagarProductoCompraWithArgs(WebAppAccess webAppAccess, String arg1)
{
	com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_pagarProductoCompraInputs/inputRestRequest/requestJson", arg1, false );
	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_pagarProductoCompra", Boolean.TRUE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_regFinTransaccionPagoTC]
 */
public IXml sc_CompasyPagosSo_regFinTransaccionPagoTC(WebAppAccess webAppAccess)
{
//	The following webapp variables should be populated prior to invoking this method.
//	sc_CompasyPagosSo_regFinTransaccionPagoTCInputs

	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_regFinTransaccionPagoTC", Boolean.FALSE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_regFinTransaccionPagoTCWithArgs]
 */
public IXml sc_CompasyPagosSo_regFinTransaccionPagoTCWithArgs(WebAppAccess webAppAccess, String arg1)
{
	com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_regFinTransaccionPagoTCInputs/inputRestRequest/requestJson", arg1, false );
	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_regFinTransaccionPagoTC", Boolean.TRUE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_regInicioTransaccionPagoTC]
 */
public IXml sc_CompasyPagosSo_regInicioTransaccionPagoTC(WebAppAccess webAppAccess)
{
//	The following webapp variables should be populated prior to invoking this method.
//	sc_CompasyPagosSo_regInicioTransaccionPagoTCInputs

	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_regInicioTransaccionPagoTC", Boolean.FALSE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_regInicioTransaccionPagoTCWithArgs]
 */
public IXml sc_CompasyPagosSo_regInicioTransaccionPagoTCWithArgs(WebAppAccess webAppAccess, String arg1)
{
	com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_regInicioTransaccionPagoTCInputs/inputRestRequest/requestJson", arg1, false );
	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_regInicioTransaccionPagoTC", Boolean.TRUE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_validarProductoCompra]
 */
public IXml sc_CompasyPagosSo_validarProductoCompra(WebAppAccess webAppAccess)
{
//	The following webapp variables should be populated prior to invoking this method.
//	sc_CompasyPagosSo_validarProductoCompraInputs

	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_validarProductoCompra", Boolean.FALSE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_validarProductoCompraWithArgs]
 */
public IXml sc_CompasyPagosSo_validarProductoCompraWithArgs(WebAppAccess webAppAccess, String arg1)
{
	com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_validarProductoCompraInputs/inputRestRequest/requestJson", arg1, false );
	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_validarProductoCompra", Boolean.TRUE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_obtenerCreditoSaldoProducto]
 */
public IXml sc_CompasyPagosSo_obtenerCreditoSaldoProducto(WebAppAccess webAppAccess)
{
//	The following webapp variables should be populated prior to invoking this method.
//	sc_CompasyPagosSo_obtenerCreditoSaldoProductoInputs

	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_obtenerCreditoSaldoProducto", Boolean.FALSE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_obtenerCreditoSaldoProductoWithArgs]
 */
public IXml sc_CompasyPagosSo_obtenerCreditoSaldoProductoWithArgs(WebAppAccess webAppAccess, String arg1)
{
	com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_obtenerCreditoSaldoProductoInputs/inputRestRequest/requestJson", arg1, false );
	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_obtenerCreditoSaldoProducto", Boolean.TRUE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_enviarTokenxSMS]
 */
public IXml sc_CompasyPagosSo_enviarTokenxSMS(WebAppAccess webAppAccess)
{
//	The following webapp variables should be populated prior to invoking this method.
//	sc_CompasyPagosSo_enviarTokenxSMSInputs

	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_enviarTokenxSMS", Boolean.FALSE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_enviarTokenxSMSWithArgs]
 */
public IXml sc_CompasyPagosSo_enviarTokenxSMSWithArgs(WebAppAccess webAppAccess, String arg1)
{
	com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_enviarTokenxSMSInputs/inputRestRequest/requestJson", arg1, false );
	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_enviarTokenxSMS", Boolean.TRUE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_validarTokenIngresado]
 */
public IXml sc_CompasyPagosSo_validarTokenIngresado(WebAppAccess webAppAccess)
{
//	The following webapp variables should be populated prior to invoking this method.
//	sc_CompasyPagosSo_validarTokenIngresadoInputs

	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_validarTokenIngresado", Boolean.FALSE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_validarTokenIngresadoWithArgs]
 */
public IXml sc_CompasyPagosSo_validarTokenIngresadoWithArgs(WebAppAccess webAppAccess, String arg1)
{
	com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_validarTokenIngresadoInputs/inputRestRequest/requestJson", arg1, false );
	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_validarTokenIngresado", Boolean.TRUE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_validarUsuarioLDAP]
 */
public IXml sc_CompasyPagosSo_validarUsuarioLDAP(WebAppAccess webAppAccess)
{
//	The following webapp variables should be populated prior to invoking this method.
//	sc_CompasyPagosSo_validarUsuarioLDAPInputs

	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_validarUsuarioLDAP", Boolean.FALSE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_validarUsuarioLDAPWithArgs]
 */
public IXml sc_CompasyPagosSo_validarUsuarioLDAPWithArgs(WebAppAccess webAppAccess, String arg1)
{
	com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_validarUsuarioLDAPInputs/inputRestRequest/requestJson", arg1, false );
	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_validarUsuarioLDAP", Boolean.TRUE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_enviarNotificaciones]
 */
public IXml sc_CompasyPagosSo_enviarNotificaciones(WebAppAccess webAppAccess)
{
//	The following webapp variables should be populated prior to invoking this method.
//	sc_CompasyPagosSo_enviarNotificacionesInputs

	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_enviarNotificaciones", Boolean.FALSE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_enviarNotificacionesWithArgs]
 */
public IXml sc_CompasyPagosSo_enviarNotificacionesWithArgs(WebAppAccess webAppAccess, String arg1)
{
	com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_enviarNotificacionesInputs/inputRestRequest/requestJson", arg1, false );
	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_enviarNotificaciones", Boolean.TRUE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_validarRoamingActivo]
 */
public IXml sc_CompasyPagosSo_validarRoamingActivo(WebAppAccess webAppAccess)
{
//	The following webapp variables should be populated prior to invoking this method.
//	sc_CompasyPagosSo_validarRoamingActivoInputs

	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_validarRoamingActivo", Boolean.FALSE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_validarRoamingActivoWithArgs]
 */
public IXml sc_CompasyPagosSo_validarRoamingActivoWithArgs(WebAppAccess webAppAccess, String arg1)
{
	com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_validarRoamingActivoInputs/inputRestRequest/requestJson", arg1, false );
	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_validarRoamingActivo", Boolean.TRUE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_obtenerTipoClienteNoAutenticado]
 */
public IXml sc_CompasyPagosSo_obtenerTipoClienteNoAutenticado(WebAppAccess webAppAccess)
{
//	The following webapp variables should be populated prior to invoking this method.
//	sc_CompasyPagosSo_obtenerTipoClienteNoAutenticadoInputs

	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_obtenerTipoClienteNoAutenticado", Boolean.FALSE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_obtenerTipoClienteNoAutenticadoWithArgs]
 */
public IXml sc_CompasyPagosSo_obtenerTipoClienteNoAutenticadoWithArgs(WebAppAccess webAppAccess, String arg1)
{
	com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_obtenerTipoClienteNoAutenticadoInputs/inputRestRequest/requestJson", arg1, false );
	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_obtenerTipoClienteNoAutenticado", Boolean.TRUE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_obtenerPaquetesSugeridos]
 */
public IXml sc_CompasyPagosSo_obtenerPaquetesSugeridos(WebAppAccess webAppAccess)
{
//	The following webapp variables should be populated prior to invoking this method.
//	sc_CompasyPagosSo_obtenerPaquetesSugeridosInputs

	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_obtenerPaquetesSugeridos", Boolean.FALSE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_obtenerPaquetesSugeridosWithArgs]
 */
public IXml sc_CompasyPagosSo_obtenerPaquetesSugeridosWithArgs(WebAppAccess webAppAccess, String arg1)
{
	com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_obtenerPaquetesSugeridosInputs/inputRestRequest/requestJson", arg1, false );
	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_obtenerPaquetesSugeridos", Boolean.TRUE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_confirmarAdelanto]
 */
public IXml sc_CompasyPagosSo_confirmarAdelanto(WebAppAccess webAppAccess)
{
//	The following webapp variables should be populated prior to invoking this method.
//	sc_CompasyPagosSo_confirmarAdelantoInputs

	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_confirmarAdelanto", Boolean.FALSE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_confirmarAdelantoWithArgs]
 */
public IXml sc_CompasyPagosSo_confirmarAdelantoWithArgs(WebAppAccess webAppAccess, String arg1)
{
	com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_confirmarAdelantoInputs/inputRestRequest/requestJson", arg1, false );
	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_confirmarAdelanto", Boolean.TRUE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_onComprasPagosRequest]
 */
public void sc_CompasyPagosSo_onComprasPagosRequest(WebAppAccess webAppAccess)
{
	webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_onComprasPagosRequest", Boolean.FALSE );
}


/**
 * Generated Method [sc_CompasyPagosSo_mantenimientoFavoritos]
 */
public IXml sc_CompasyPagosSo_mantenimientoFavoritos(WebAppAccess webAppAccess)
{
//	The following webapp variables should be populated prior to invoking this method.
//	sc_CompasyPagosSo_mantenimientoFavoritosInputs

	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_mantenimientoFavoritos", Boolean.FALSE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_mantenimientoFavoritosWithArgs]
 */
public IXml sc_CompasyPagosSo_mantenimientoFavoritosWithArgs(WebAppAccess webAppAccess, String arg1)
{
	com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_mantenimientoFavoritosInputs/inputRestRequest/requestJson", arg1, false );
	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_mantenimientoFavoritos", Boolean.TRUE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_registrarLogSP]
 */
public IXml sc_CompasyPagosSo_registrarLogSP(WebAppAccess webAppAccess)
{
//	The following webapp variables should be populated prior to invoking this method.
//	sc_CompasyPagosSo_registrarLogSPInputs

	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_registrarLogSP", Boolean.FALSE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_registrarLogSPWithArgs]
 */
public IXml sc_CompasyPagosSo_registrarLogSPWithArgs(WebAppAccess webAppAccess, String arg1)
{
	com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_registrarLogSPInputs/inputRestRequest/requestJson", arg1, false );
	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_registrarLogSP", Boolean.TRUE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_finalizarRecargaTC]
 */
public IXml sc_CompasyPagosSo_finalizarRecargaTC(WebAppAccess webAppAccess)
{
//	The following webapp variables should be populated prior to invoking this method.
//	sc_CompasyPagosSo_finalizarRecargaTCInputs

	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_finalizarRecargaTC", Boolean.FALSE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_finalizarRecargaTCWithArgs]
 */
public IXml sc_CompasyPagosSo_finalizarRecargaTCWithArgs(WebAppAccess webAppAccess, String arg1)
{
	com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_finalizarRecargaTCInputs/inputRestRequest/requestJson", arg1, false );
	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_finalizarRecargaTC", Boolean.TRUE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_registrarRecargaTC]
 */
public IXml sc_CompasyPagosSo_registrarRecargaTC(WebAppAccess webAppAccess)
{
//	The following webapp variables should be populated prior to invoking this method.
//	sc_CompasyPagosSo_registrarRecargaTCInputs

	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_registrarRecargaTC", Boolean.FALSE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_registrarRecargaTCWithArgs]
 */
public IXml sc_CompasyPagosSo_registrarRecargaTCWithArgs(WebAppAccess webAppAccess, String arg1)
{
	com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_registrarRecargaTCInputs/inputRestRequest/requestJson", arg1, false );
	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_registrarRecargaTC", Boolean.TRUE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_obtenerCategoriasXproducto]
 */
public IXml sc_CompasyPagosSo_obtenerCategoriasXproducto(WebAppAccess webAppAccess)
{
//	The following webapp variables should be populated prior to invoking this method.
//	sc_CompasyPagosSo_obtenerCategoriasXproductoInputs

	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_obtenerCategoriasXproducto", Boolean.FALSE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_obtenerCategoriasXproductoWithArgs]
 */
public IXml sc_CompasyPagosSo_obtenerCategoriasXproductoWithArgs(WebAppAccess webAppAccess, String arg1)
{
	com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_obtenerCategoriasXproductoInputs/inputRestRequest/requestJson", arg1, false );
	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_obtenerCategoriasXproducto", Boolean.TRUE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_validarDegradacion]
 */
public IXml sc_CompasyPagosSo_validarDegradacion(WebAppAccess webAppAccess)
{
//	The following webapp variables should be populated prior to invoking this method.
//	sc_CompasyPagosSo_validarDegradacionInputs

	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_validarDegradacion", Boolean.FALSE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_validarDegradacionWithArgs]
 */
public IXml sc_CompasyPagosSo_validarDegradacionWithArgs(WebAppAccess webAppAccess, String arg1)
{
	com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_validarDegradacionInputs/inputRestRequest/requestJson", arg1, false );
	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_validarDegradacion", Boolean.TRUE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_obtenerSaldo]
 */
public IXml sc_CompasyPagosSo_obtenerSaldo(WebAppAccess webAppAccess)
{
//	The following webapp variables should be populated prior to invoking this method.
//	sc_CompasyPagosSo_obtenerSaldoInputs

	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_obtenerSaldo", Boolean.FALSE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagosSo_obtenerSaldoWithArgs]
 */
public IXml sc_CompasyPagosSo_obtenerSaldoWithArgs(WebAppAccess webAppAccess, String arg1)
{
	com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_obtenerSaldoInputs/inputRestRequest/requestJson", arg1, false );
	Object result = webAppAccess.callMethod("sc_CompasyPagos.executeOperation", "so_obtenerSaldo", Boolean.TRUE );
	if (result instanceof WebAppAccessConsumer) {
		((WebAppAccessConsumer)result).setWebAppAccess(webAppAccess);
	}
	return (IXml)result;
}


/**
 * Generated Method [sc_CompasyPagos_createHelper]
 */
public Object sc_CompasyPagos_createHelper(WebAppAccess webAppAccess)
{
    com.bowstreet.builders.webapp.ServiceConsumer2DataHelper helper = new com.bowstreet.builders.webapp.ServiceConsumer2DataHelper();
    helper.setName("sc_CompasyPagos");
    return helper;
}

/**
 * Generated Method [so_obtenerTipoClienteRest]
 */
public String so_obtenerTipoClienteRest(WebAppAccess webAppAccess)
{
    webAppAccess.getHttpServletResponse().setContentType("application/json");
    RequestInputs inputs = webAppAccess.getRequestInputs();
    com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_obtenerTipoClienteInputs", "inputRestRequest/requestJson", inputs.getInputValue("requestJson"), false);
    webAppAccess.callMethod("sc_CompasyPagosSo_obtenerTipoCliente");
    IXml result = webAppAccess.getVariables().getXml("sc_CompasyPagosSo_obtenerTipoClienteResults");
    webAppAccess.getVariables().setXml("sc_CompasyPagosSo_obtenerTipoClienteResults", null);
    String json = com.bowstreet.util.JSONUtil.xml2JSON(result, false);
    return json;
}


/**
 * Generated Method [so_obtenerTipoClienteGenerateRestUrl]
 */
public String so_obtenerTipoClienteGenerateRestUrl(WebAppAccess webAppAccess)
{
    return webAppAccess.getRequestData().getServerURL() + webAppAccess.getBackchannelActionURL("so_obtenerTipoClienteRest", false);
}


/**
 * Generated Method [so_obtenerCaptchaRest]
 */
public String so_obtenerCaptchaRest(WebAppAccess webAppAccess)
{
    webAppAccess.getHttpServletResponse().setContentType("application/json");
    webAppAccess.callMethod("sc_CompasyPagosSo_obtenerCaptcha");
    IXml result = webAppAccess.getVariables().getXml("sc_CompasyPagosSo_obtenerCaptchaResults");
    webAppAccess.getVariables().setXml("sc_CompasyPagosSo_obtenerCaptchaResults", null);
    String json = com.bowstreet.util.JSONUtil.xml2JSON(result, false);
    return json;
}


/**
 * Generated Method [so_obtenerCaptchaGenerateRestUrl]
 */
public String so_obtenerCaptchaGenerateRestUrl(WebAppAccess webAppAccess)
{
    return webAppAccess.getRequestData().getServerURL() + webAppAccess.getBackchannelActionURL("so_obtenerCaptchaRest", false);
}


/**
 * Generated Method [so_obtenerCategoriaRest]
 */
public String so_obtenerCategoriaRest(WebAppAccess webAppAccess)
{
    webAppAccess.getHttpServletResponse().setContentType("application/json");
    RequestInputs inputs = webAppAccess.getRequestInputs();
    com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_obtenerCategoriaInputs", "inputRestRequest/requestJson", inputs.getInputValue("requestJson"), false);
    webAppAccess.callMethod("sc_CompasyPagosSo_obtenerCategoria");
    IXml result = webAppAccess.getVariables().getXml("sc_CompasyPagosSo_obtenerCategoriaResults");
    webAppAccess.getVariables().setXml("sc_CompasyPagosSo_obtenerCategoriaResults", null);
    String json = com.bowstreet.util.JSONUtil.xml2JSON(result, false);
    return json;
}


/**
 * Generated Method [so_obtenerCategoriaGenerateRestUrl]
 */
public String so_obtenerCategoriaGenerateRestUrl(WebAppAccess webAppAccess)
{
    return webAppAccess.getRequestData().getServerURL() + webAppAccess.getBackchannelActionURL("so_obtenerCategoriaRest", false);
}


/**
 * Generated Method [so_obtenerOfertasxCategoriaRest]
 */
public String so_obtenerOfertasxCategoriaRest(WebAppAccess webAppAccess)
{
    webAppAccess.getHttpServletResponse().setContentType("application/json");
    RequestInputs inputs = webAppAccess.getRequestInputs();
    com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_obtenerOfertasxCategoriaInputs", "inputRestRequest/requestJson", inputs.getInputValue("requestJson"), false);
    webAppAccess.callMethod("sc_CompasyPagosSo_obtenerOfertasxCategoria");
    IXml result = webAppAccess.getVariables().getXml("sc_CompasyPagosSo_obtenerOfertasxCategoriaResults");
    webAppAccess.getVariables().setXml("sc_CompasyPagosSo_obtenerOfertasxCategoriaResults", null);
    String json = com.bowstreet.util.JSONUtil.xml2JSON(result, false);
    return json;
}


/**
 * Generated Method [so_obtenerOfertasxCategoriaGenerateRestUrl]
 */
public String so_obtenerOfertasxCategoriaGenerateRestUrl(WebAppAccess webAppAccess)
{
    return webAppAccess.getRequestData().getServerURL() + webAppAccess.getBackchannelActionURL("so_obtenerOfertasxCategoriaRest", false);
}


/**
 * Generated Method [so_obtenerMetodosdePagoRest]
 */
public String so_obtenerMetodosdePagoRest(WebAppAccess webAppAccess)
{
    webAppAccess.getHttpServletResponse().setContentType("application/json");
    RequestInputs inputs = webAppAccess.getRequestInputs();
    com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_obtenerMetodosdePagoInputs", "inputRestRequest/requestJson", inputs.getInputValue("requestJson"), false);
    webAppAccess.callMethod("sc_CompasyPagosSo_obtenerMetodosdePago");
    IXml result = webAppAccess.getVariables().getXml("sc_CompasyPagosSo_obtenerMetodosdePagoResults");
    webAppAccess.getVariables().setXml("sc_CompasyPagosSo_obtenerMetodosdePagoResults", null);
    String json = com.bowstreet.util.JSONUtil.xml2JSON(result, false);
    return json;
}


/**
 * Generated Method [so_obtenerMetodosdePagoGenerateRestUrl]
 */
public String so_obtenerMetodosdePagoGenerateRestUrl(WebAppAccess webAppAccess)
{
    return webAppAccess.getRequestData().getServerURL() + webAppAccess.getBackchannelActionURL("so_obtenerMetodosdePagoRest", false);
}


/**
 * Generated Method [so_pagarProductoCompraRest]
 */
public String so_pagarProductoCompraRest(WebAppAccess webAppAccess)
{
    webAppAccess.getHttpServletResponse().setContentType("application/json");
    RequestInputs inputs = webAppAccess.getRequestInputs();
    com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_pagarProductoCompraInputs", "inputRestRequest/requestJson", inputs.getInputValue("requestJson"), false);
    webAppAccess.callMethod("sc_CompasyPagosSo_pagarProductoCompra");
    IXml result = webAppAccess.getVariables().getXml("sc_CompasyPagosSo_pagarProductoCompraResults");
    webAppAccess.getVariables().setXml("sc_CompasyPagosSo_pagarProductoCompraResults", null);
    String json = com.bowstreet.util.JSONUtil.xml2JSON(result, false);
    return json;
}


/**
 * Generated Method [so_pagarProductoCompraGenerateRestUrl]
 */
public String so_pagarProductoCompraGenerateRestUrl(WebAppAccess webAppAccess)
{
    return webAppAccess.getRequestData().getServerURL() + webAppAccess.getBackchannelActionURL("so_pagarProductoCompraRest", false);
}


/**
 * Generated Method [so_regFinTransaccionPagoTCRest]
 */
public String so_regFinTransaccionPagoTCRest(WebAppAccess webAppAccess)
{
    webAppAccess.getHttpServletResponse().setContentType("application/json");
    RequestInputs inputs = webAppAccess.getRequestInputs();
    com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_regFinTransaccionPagoTCInputs", "inputRestRequest/requestJson", inputs.getInputValue("requestJson"), false);
    webAppAccess.callMethod("sc_CompasyPagosSo_regFinTransaccionPagoTC");
    IXml result = webAppAccess.getVariables().getXml("sc_CompasyPagosSo_regFinTransaccionPagoTCResults");
    webAppAccess.getVariables().setXml("sc_CompasyPagosSo_regFinTransaccionPagoTCResults", null);
    String json = com.bowstreet.util.JSONUtil.xml2JSON(result, false);
    return json;
}


/**
 * Generated Method [so_regFinTransaccionPagoTCGenerateRestUrl]
 */
public String so_regFinTransaccionPagoTCGenerateRestUrl(WebAppAccess webAppAccess)
{
    return webAppAccess.getRequestData().getServerURL() + webAppAccess.getBackchannelActionURL("so_regFinTransaccionPagoTCRest", false);
}


/**
 * Generated Method [so_regInicioTransaccionPagoTCRest]
 */
public String so_regInicioTransaccionPagoTCRest(WebAppAccess webAppAccess)
{
    webAppAccess.getHttpServletResponse().setContentType("application/json");
    RequestInputs inputs = webAppAccess.getRequestInputs();
    com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_regInicioTransaccionPagoTCInputs", "inputRestRequest/requestJson", inputs.getInputValue("requestJson"), false);
    webAppAccess.callMethod("sc_CompasyPagosSo_regInicioTransaccionPagoTC");
    IXml result = webAppAccess.getVariables().getXml("sc_CompasyPagosSo_regInicioTransaccionPagoTCResults");
    webAppAccess.getVariables().setXml("sc_CompasyPagosSo_regInicioTransaccionPagoTCResults", null);
    String json = com.bowstreet.util.JSONUtil.xml2JSON(result, false);
    return json;
}


/**
 * Generated Method [so_regInicioTransaccionPagoTCGenerateRestUrl]
 */
public String so_regInicioTransaccionPagoTCGenerateRestUrl(WebAppAccess webAppAccess)
{
    return webAppAccess.getRequestData().getServerURL() + webAppAccess.getBackchannelActionURL("so_regInicioTransaccionPagoTCRest", false);
}


/**
 * Generated Method [so_validarProductoCompraRest]
 */
public String so_validarProductoCompraRest(WebAppAccess webAppAccess)
{
    webAppAccess.getHttpServletResponse().setContentType("application/json");
    RequestInputs inputs = webAppAccess.getRequestInputs();
    com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_validarProductoCompraInputs", "inputRestRequest/requestJson", inputs.getInputValue("requestJson"), false);
    webAppAccess.callMethod("sc_CompasyPagosSo_validarProductoCompra");
    IXml result = webAppAccess.getVariables().getXml("sc_CompasyPagosSo_validarProductoCompraResults");
    webAppAccess.getVariables().setXml("sc_CompasyPagosSo_validarProductoCompraResults", null);
    String json = com.bowstreet.util.JSONUtil.xml2JSON(result, false);
    return json;
}


/**
 * Generated Method [so_validarProductoCompraGenerateRestUrl]
 */
public String so_validarProductoCompraGenerateRestUrl(WebAppAccess webAppAccess)
{
    return webAppAccess.getRequestData().getServerURL() + webAppAccess.getBackchannelActionURL("so_validarProductoCompraRest", false);
}


/**
 * Generated Method [so_obtenerCreditoSaldoProductoRest]
 */
public String so_obtenerCreditoSaldoProductoRest(WebAppAccess webAppAccess)
{
    webAppAccess.getHttpServletResponse().setContentType("application/json");
    RequestInputs inputs = webAppAccess.getRequestInputs();
    com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_obtenerCreditoSaldoProductoInputs", "inputRestRequest/requestJson", inputs.getInputValue("requestJson"), false);
    webAppAccess.callMethod("sc_CompasyPagosSo_obtenerCreditoSaldoProducto");
    IXml result = webAppAccess.getVariables().getXml("sc_CompasyPagosSo_obtenerCreditoSaldoProductoResults");
    webAppAccess.getVariables().setXml("sc_CompasyPagosSo_obtenerCreditoSaldoProductoResults", null);
    String json = com.bowstreet.util.JSONUtil.xml2JSON(result, false);
    return json;
}


/**
 * Generated Method [so_obtenerCreditoSaldoProductoGenerateRestUrl]
 */
public String so_obtenerCreditoSaldoProductoGenerateRestUrl(WebAppAccess webAppAccess)
{
    return webAppAccess.getRequestData().getServerURL() + webAppAccess.getBackchannelActionURL("so_obtenerCreditoSaldoProductoRest", false);
}


/**
 * Generated Method [so_enviarTokenxSMSRest]
 */
public String so_enviarTokenxSMSRest(WebAppAccess webAppAccess)
{
    webAppAccess.getHttpServletResponse().setContentType("application/json");
    RequestInputs inputs = webAppAccess.getRequestInputs();
    com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_enviarTokenxSMSInputs", "inputRestRequest/requestJson", inputs.getInputValue("requestJson"), false);
    webAppAccess.callMethod("sc_CompasyPagosSo_enviarTokenxSMS");
    IXml result = webAppAccess.getVariables().getXml("sc_CompasyPagosSo_enviarTokenxSMSResults");
    webAppAccess.getVariables().setXml("sc_CompasyPagosSo_enviarTokenxSMSResults", null);
    String json = com.bowstreet.util.JSONUtil.xml2JSON(result, false);
    return json;
}


/**
 * Generated Method [so_enviarTokenxSMSGenerateRestUrl]
 */
public String so_enviarTokenxSMSGenerateRestUrl(WebAppAccess webAppAccess)
{
    return webAppAccess.getRequestData().getServerURL() + webAppAccess.getBackchannelActionURL("so_enviarTokenxSMSRest", false);
}


/**
 * Generated Method [so_validarTokenIngresadoRest]
 */
public String so_validarTokenIngresadoRest(WebAppAccess webAppAccess)
{
    webAppAccess.getHttpServletResponse().setContentType("application/json");
    RequestInputs inputs = webAppAccess.getRequestInputs();
    com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_validarTokenIngresadoInputs", "inputRestRequest/requestJson", inputs.getInputValue("requestJson"), false);
    webAppAccess.callMethod("sc_CompasyPagosSo_validarTokenIngresado");
    IXml result = webAppAccess.getVariables().getXml("sc_CompasyPagosSo_validarTokenIngresadoResults");
    webAppAccess.getVariables().setXml("sc_CompasyPagosSo_validarTokenIngresadoResults", null);
    String json = com.bowstreet.util.JSONUtil.xml2JSON(result, false);
    return json;
}


/**
 * Generated Method [so_validarTokenIngresadoGenerateRestUrl]
 */
public String so_validarTokenIngresadoGenerateRestUrl(WebAppAccess webAppAccess)
{
    return webAppAccess.getRequestData().getServerURL() + webAppAccess.getBackchannelActionURL("so_validarTokenIngresadoRest", false);
}


/**
 * Generated Method [so_validarUsuarioLDAPRest]
 */
public String so_validarUsuarioLDAPRest(WebAppAccess webAppAccess)
{
    webAppAccess.getHttpServletResponse().setContentType("application/json");
    RequestInputs inputs = webAppAccess.getRequestInputs();
    com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_validarUsuarioLDAPInputs", "inputRestRequest/requestJson", inputs.getInputValue("requestJson"), false);
    webAppAccess.callMethod("sc_CompasyPagosSo_validarUsuarioLDAP");
    IXml result = webAppAccess.getVariables().getXml("sc_CompasyPagosSo_validarUsuarioLDAPResults");
    webAppAccess.getVariables().setXml("sc_CompasyPagosSo_validarUsuarioLDAPResults", null);
    String json = com.bowstreet.util.JSONUtil.xml2JSON(result, false);
    return json;
}


/**
 * Generated Method [so_validarUsuarioLDAPGenerateRestUrl]
 */
public String so_validarUsuarioLDAPGenerateRestUrl(WebAppAccess webAppAccess)
{
    return webAppAccess.getRequestData().getServerURL() + webAppAccess.getBackchannelActionURL("so_validarUsuarioLDAPRest", false);
}


/**
 * Generated Method [so_enviarNotificacionesRest]
 */
public String so_enviarNotificacionesRest(WebAppAccess webAppAccess)
{
    webAppAccess.getHttpServletResponse().setContentType("application/json");
    RequestInputs inputs = webAppAccess.getRequestInputs();
    com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_enviarNotificacionesInputs", "inputRestRequest/requestJson", inputs.getInputValue("requestJson"), false);
    webAppAccess.callMethod("sc_CompasyPagosSo_enviarNotificaciones");
    IXml result = webAppAccess.getVariables().getXml("sc_CompasyPagosSo_enviarNotificacionesResults");
    webAppAccess.getVariables().setXml("sc_CompasyPagosSo_enviarNotificacionesResults", null);
    String json = com.bowstreet.util.JSONUtil.xml2JSON(result, false);
    return json;
}


/**
 * Generated Method [so_enviarNotificacionesGenerateRestUrl]
 */
public String so_enviarNotificacionesGenerateRestUrl(WebAppAccess webAppAccess)
{
    return webAppAccess.getRequestData().getServerURL() + webAppAccess.getBackchannelActionURL("so_enviarNotificacionesRest", false);
}


/**
 * Generated Method [so_validarRoamingActivoRest]
 */
public String so_validarRoamingActivoRest(WebAppAccess webAppAccess)
{
    webAppAccess.getHttpServletResponse().setContentType("application/json");
    RequestInputs inputs = webAppAccess.getRequestInputs();
    com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_validarRoamingActivoInputs", "inputRestRequest/requestJson", inputs.getInputValue("requestJson"), false);
    webAppAccess.callMethod("sc_CompasyPagosSo_validarRoamingActivo");
    IXml result = webAppAccess.getVariables().getXml("sc_CompasyPagosSo_validarRoamingActivoResults");
    webAppAccess.getVariables().setXml("sc_CompasyPagosSo_validarRoamingActivoResults", null);
    String json = com.bowstreet.util.JSONUtil.xml2JSON(result, false);
    return json;
}


/**
 * Generated Method [so_validarRoamingActivoGenerateRestUrl]
 */
public String so_validarRoamingActivoGenerateRestUrl(WebAppAccess webAppAccess)
{
    return webAppAccess.getRequestData().getServerURL() + webAppAccess.getBackchannelActionURL("so_validarRoamingActivoRest", false);
}


/**
 * Generated Method [so_obtenerTipoClienteNoAutenticadoRest]
 */
public String so_obtenerTipoClienteNoAutenticadoRest(WebAppAccess webAppAccess)
{
    webAppAccess.getHttpServletResponse().setContentType("application/json");
    RequestInputs inputs = webAppAccess.getRequestInputs();
    com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_obtenerTipoClienteNoAutenticadoInputs", "inputRestRequest/requestJson", inputs.getInputValue("requestJson"), false);
    webAppAccess.callMethod("sc_CompasyPagosSo_obtenerTipoClienteNoAutenticado");
    IXml result = webAppAccess.getVariables().getXml("sc_CompasyPagosSo_obtenerTipoClienteNoAutenticadoResults");
    webAppAccess.getVariables().setXml("sc_CompasyPagosSo_obtenerTipoClienteNoAutenticadoResults", null);
    String json = com.bowstreet.util.JSONUtil.xml2JSON(result, false);
    return json;
}


/**
 * Generated Method [so_obtenerTipoClienteNoAutenticadoGenerateRestUrl]
 */
public String so_obtenerTipoClienteNoAutenticadoGenerateRestUrl(WebAppAccess webAppAccess)
{
    return webAppAccess.getRequestData().getServerURL() + webAppAccess.getBackchannelActionURL("so_obtenerTipoClienteNoAutenticadoRest", false);
}


/**
 * Generated Method [so_obtenerPaquetesSugeridosRest]
 */
public String so_obtenerPaquetesSugeridosRest(WebAppAccess webAppAccess)
{
    webAppAccess.getHttpServletResponse().setContentType("application/json");
    RequestInputs inputs = webAppAccess.getRequestInputs();
    com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_obtenerPaquetesSugeridosInputs", "inputRestRequest/requestJson", inputs.getInputValue("requestJson"), false);
    webAppAccess.callMethod("sc_CompasyPagosSo_obtenerPaquetesSugeridos");
    IXml result = webAppAccess.getVariables().getXml("sc_CompasyPagosSo_obtenerPaquetesSugeridosResults");
    webAppAccess.getVariables().setXml("sc_CompasyPagosSo_obtenerPaquetesSugeridosResults", null);
    String json = com.bowstreet.util.JSONUtil.xml2JSON(result, false);
    return json;
}


/**
 * Generated Method [so_obtenerPaquetesSugeridosGenerateRestUrl]
 */
public String so_obtenerPaquetesSugeridosGenerateRestUrl(WebAppAccess webAppAccess)
{
    return webAppAccess.getRequestData().getServerURL() + webAppAccess.getBackchannelActionURL("so_obtenerPaquetesSugeridosRest", false);
}


/**
 * Generated Method [so_confirmarAdelantoRest]
 */
public String so_confirmarAdelantoRest(WebAppAccess webAppAccess)
{
    webAppAccess.getHttpServletResponse().setContentType("application/json");
    RequestInputs inputs = webAppAccess.getRequestInputs();
    com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_confirmarAdelantoInputs", "inputRestRequest/requestJson", inputs.getInputValue("requestJson"), false);
    webAppAccess.callMethod("sc_CompasyPagosSo_confirmarAdelanto");
    IXml result = webAppAccess.getVariables().getXml("sc_CompasyPagosSo_confirmarAdelantoResults");
    webAppAccess.getVariables().setXml("sc_CompasyPagosSo_confirmarAdelantoResults", null);
    String json = com.bowstreet.util.JSONUtil.xml2JSON(result, false);
    return json;
}


/**
 * Generated Method [so_confirmarAdelantoGenerateRestUrl]
 */
public String so_confirmarAdelantoGenerateRestUrl(WebAppAccess webAppAccess)
{
    return webAppAccess.getRequestData().getServerURL() + webAppAccess.getBackchannelActionURL("so_confirmarAdelantoRest", false);
}


/**
 * Generated Method [so_onComprasPagosRequestRest]
 */
public String so_onComprasPagosRequestRest(WebAppAccess webAppAccess)
{
    webAppAccess.getHttpServletResponse().setContentType("application/json");
    webAppAccess.callMethod("sc_CompasyPagosSo_onComprasPagosRequest");
    IXml result = XmlUtil.create("NullResult");
    String json = com.bowstreet.util.JSONUtil.xml2JSON(result, false);
    return json;
}


/**
 * Generated Method [so_onComprasPagosRequestGenerateRestUrl]
 */
public String so_onComprasPagosRequestGenerateRestUrl(WebAppAccess webAppAccess)
{
    return webAppAccess.getRequestData().getServerURL() + webAppAccess.getBackchannelActionURL("so_onComprasPagosRequestRest", false);
}


/**
 * Generated Method [so_mantenimientoFavoritosRest]
 */
public String so_mantenimientoFavoritosRest(WebAppAccess webAppAccess)
{
    webAppAccess.getHttpServletResponse().setContentType("application/json");
    RequestInputs inputs = webAppAccess.getRequestInputs();
    com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_mantenimientoFavoritosInputs", "inputRestRequest/requestJson", inputs.getInputValue("requestJson"), false);
    webAppAccess.callMethod("sc_CompasyPagosSo_mantenimientoFavoritos");
    IXml result = webAppAccess.getVariables().getXml("sc_CompasyPagosSo_mantenimientoFavoritosResults");
    webAppAccess.getVariables().setXml("sc_CompasyPagosSo_mantenimientoFavoritosResults", null);
    String json = com.bowstreet.util.JSONUtil.xml2JSON(result, false);
    return json;
}


/**
 * Generated Method [so_mantenimientoFavoritosGenerateRestUrl]
 */
public String so_mantenimientoFavoritosGenerateRestUrl(WebAppAccess webAppAccess)
{
    return webAppAccess.getRequestData().getServerURL() + webAppAccess.getBackchannelActionURL("so_mantenimientoFavoritosRest", false);
}


/**
 * Generated Method [so_registrarLogSPRest]
 */
public String so_registrarLogSPRest(WebAppAccess webAppAccess)
{
    webAppAccess.getHttpServletResponse().setContentType("application/json");
    RequestInputs inputs = webAppAccess.getRequestInputs();
    com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_registrarLogSPInputs", "inputRestRequest/requestJson", inputs.getInputValue("requestJson"), false);
    webAppAccess.callMethod("sc_CompasyPagosSo_registrarLogSP");
    IXml result = webAppAccess.getVariables().getXml("sc_CompasyPagosSo_registrarLogSPResults");
    webAppAccess.getVariables().setXml("sc_CompasyPagosSo_registrarLogSPResults", null);
    String json = com.bowstreet.util.JSONUtil.xml2JSON(result, false);
    return json;
}


/**
 * Generated Method [so_registrarLogSPGenerateRestUrl]
 */
public String so_registrarLogSPGenerateRestUrl(WebAppAccess webAppAccess)
{
    return webAppAccess.getRequestData().getServerURL() + webAppAccess.getBackchannelActionURL("so_registrarLogSPRest", false);
}


/**
 * Generated Method [so_finalizarRecargaTCRest]
 */
public String so_finalizarRecargaTCRest(WebAppAccess webAppAccess)
{
    webAppAccess.getHttpServletResponse().setContentType("application/json");
    RequestInputs inputs = webAppAccess.getRequestInputs();
    com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_finalizarRecargaTCInputs", "inputRestRequest/requestJson", inputs.getInputValue("requestJson"), false);
    webAppAccess.callMethod("sc_CompasyPagosSo_finalizarRecargaTC");
    IXml result = webAppAccess.getVariables().getXml("sc_CompasyPagosSo_finalizarRecargaTCResults");
    webAppAccess.getVariables().setXml("sc_CompasyPagosSo_finalizarRecargaTCResults", null);
    String json = com.bowstreet.util.JSONUtil.xml2JSON(result, false);
    return json;
}


/**
 * Generated Method [so_finalizarRecargaTCGenerateRestUrl]
 */
public String so_finalizarRecargaTCGenerateRestUrl(WebAppAccess webAppAccess)
{
    return webAppAccess.getRequestData().getServerURL() + webAppAccess.getBackchannelActionURL("so_finalizarRecargaTCRest", false);
}


/**
 * Generated Method [so_registrarRecargaTCRest]
 */
public String so_registrarRecargaTCRest(WebAppAccess webAppAccess)
{
    webAppAccess.getHttpServletResponse().setContentType("application/json");
    RequestInputs inputs = webAppAccess.getRequestInputs();
    com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_registrarRecargaTCInputs", "inputRestRequest/requestJson", inputs.getInputValue("requestJson"), false);
    webAppAccess.callMethod("sc_CompasyPagosSo_registrarRecargaTC");
    IXml result = webAppAccess.getVariables().getXml("sc_CompasyPagosSo_registrarRecargaTCResults");
    webAppAccess.getVariables().setXml("sc_CompasyPagosSo_registrarRecargaTCResults", null);
    String json = com.bowstreet.util.JSONUtil.xml2JSON(result, false);
    return json;
}


/**
 * Generated Method [so_registrarRecargaTCGenerateRestUrl]
 */
public String so_registrarRecargaTCGenerateRestUrl(WebAppAccess webAppAccess)
{
    return webAppAccess.getRequestData().getServerURL() + webAppAccess.getBackchannelActionURL("so_registrarRecargaTCRest", false);
}


/**
 * Generated Method [so_obtenerCategoriasXproductoRest]
 */
public String so_obtenerCategoriasXproductoRest(WebAppAccess webAppAccess)
{
    webAppAccess.getHttpServletResponse().setContentType("application/json");
    RequestInputs inputs = webAppAccess.getRequestInputs();
    com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_obtenerCategoriasXproductoInputs", "inputRestRequest/requestJson", inputs.getInputValue("requestJson"), false);
    webAppAccess.callMethod("sc_CompasyPagosSo_obtenerCategoriasXproducto");
    IXml result = webAppAccess.getVariables().getXml("sc_CompasyPagosSo_obtenerCategoriasXproductoResults");
    webAppAccess.getVariables().setXml("sc_CompasyPagosSo_obtenerCategoriasXproductoResults", null);
    String json = com.bowstreet.util.JSONUtil.xml2JSON(result, false);
    return json;
}


/**
 * Generated Method [so_obtenerCategoriasXproductoGenerateRestUrl]
 */
public String so_obtenerCategoriasXproductoGenerateRestUrl(WebAppAccess webAppAccess)
{
    return webAppAccess.getRequestData().getServerURL() + webAppAccess.getBackchannelActionURL("so_obtenerCategoriasXproductoRest", false);
}


/**
 * Generated Method [so_validarDegradacionRest]
 */
public String so_validarDegradacionRest(WebAppAccess webAppAccess)
{
    webAppAccess.getHttpServletResponse().setContentType("application/json");
    RequestInputs inputs = webAppAccess.getRequestInputs();
    com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_validarDegradacionInputs", "inputRestRequest/requestJson", inputs.getInputValue("requestJson"), false);
    webAppAccess.callMethod("sc_CompasyPagosSo_validarDegradacion");
    IXml result = webAppAccess.getVariables().getXml("sc_CompasyPagosSo_validarDegradacionResults");
    webAppAccess.getVariables().setXml("sc_CompasyPagosSo_validarDegradacionResults", null);
    String json = com.bowstreet.util.JSONUtil.xml2JSON(result, false);
    return json;
}


/**
 * Generated Method [so_validarDegradacionGenerateRestUrl]
 */
public String so_validarDegradacionGenerateRestUrl(WebAppAccess webAppAccess)
{
    return webAppAccess.getRequestData().getServerURL() + webAppAccess.getBackchannelActionURL("so_validarDegradacionRest", false);
}


/**
 * Generated Method [so_obtenerSaldoRest]
 */
public String so_obtenerSaldoRest(WebAppAccess webAppAccess)
{
    webAppAccess.getHttpServletResponse().setContentType("application/json");
    RequestInputs inputs = webAppAccess.getRequestInputs();
    com.bowstreet.builderutilities.PageAutomationRuntime.assign(webAppAccess,"sc_CompasyPagosSo_obtenerSaldoInputs", "inputRestRequest/requestJson", inputs.getInputValue("requestJson"), false);
    webAppAccess.callMethod("sc_CompasyPagosSo_obtenerSaldo");
    IXml result = webAppAccess.getVariables().getXml("sc_CompasyPagosSo_obtenerSaldoResults");
    webAppAccess.getVariables().setXml("sc_CompasyPagosSo_obtenerSaldoResults", null);
    String json = com.bowstreet.util.JSONUtil.xml2JSON(result, false);
    return json;
}


/**
 * Generated Method [so_obtenerSaldoGenerateRestUrl]
 */
public String so_obtenerSaldoGenerateRestUrl(WebAppAccess webAppAccess)
{
    return webAppAccess.getRequestData().getServerURL() + webAppAccess.getBackchannelActionURL("so_obtenerSaldoRest", false);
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
