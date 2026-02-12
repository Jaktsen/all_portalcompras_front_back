/**
 * Title:        _RESTProvider
 *
 * Licensed Materials - Property of IBM
 * 5724-O03
 * Copyright 2006, 2007. IBM Corp. All rights reserved.
 * US Government Users Restricted Rights - Use, duplication or disclosure restricted by GSA ADP Schedule Contract with IBM Corp.
 * See Web Experience Factory ( product id 5724-O03 ) product license for terms and conditions of use.
 *
 * Description:  Generated methods class for IBM Web Experience Factory application.
 *
 * This code was automatically generated at 11:45:17 PM on may 31, 2018
 * by the IBM Web Experience Factory -- do not edit manually.
 * Generated using the following Profiles - Sin perfil.
 *
 */
package genjava.services;


/* begin method imports */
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
public class _RESTProvider  implements IExemplar
{

/**
 * Creates a new instance of this class
 */
public Object newInstance()
{
   return new _RESTProvider();
}

/*begin*/
/**
 * Generated Method [getSampleData]
 * return schema sampleDataSchema/RowSet
 */
public IXml getSampleData(WebAppAccess webAppAccess)
{
    Object returnValue = null;

    // Line 1: ${Variables/sampleData}
    returnValue = webAppAccess.getVariables().getObject("sampleData");
    if (com.bowstreet.webapp.engine.MethodsGeneratorBase.alwaysTrue) // prevents "Unreachable Code" error
       return (IXml)returnValue;
    return (IXml)returnValue;
}


/**
 * Generated Method [getDataExecute]
 */
public void getDataExecute(WebAppAccess webAppAccess)
{
    IXml results = (IXml)webAppAccess.callMethod("getSampleData");
    getDataSetResults(webAppAccess, results);
}


/**
 * Generated Method [getDataSetResults]
 */
public void getDataSetResults(WebAppAccess webAppAccess, IXml operationResults)
{
    IXml results = operationResults;
    webAppAccess.getVariables().setXml("getDataResults", results);
}


/**
 * Generated Method [getDataRest]
 */
public IXml getDataRest(WebAppAccess webAppAccess)
{
    webAppAccess.getHttpServletResponse().setContentType("text/xml");
    webAppAccess.callMethod("getDataExecute");
    IXml result = webAppAccess.getVariables().getXml("getDataResults");
    webAppAccess.getHttpServletRequest().getSession().invalidate();
    return result;
}


/**
 * Generated ActionList [main]
 */
public Object main(WebAppAccess webAppAccess)
{
    Object returnValue = null;

    // Line 1: sdRestTestPage
    returnValue = webAppAccess.processAction("sdRestTestPage");
    return (Object)returnValue;
}



}
