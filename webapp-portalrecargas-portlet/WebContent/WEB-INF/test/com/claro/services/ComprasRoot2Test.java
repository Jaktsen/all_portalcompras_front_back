package com.claro.services;

import static org.junit.Assert.*;

import javax.naming.NamingException;
import javax.portlet.PortletRequest;
import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.BasicConfigurator;
import org.apache.log4j.Logger;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import com.bowstreet.webapp.WebAppAccess;
import com.claro.domain.MiClaroAppDataBean;

import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class ComprasRoot2Test {
  Logger log = Logger.getLogger(ComprasRoot2Test.class);

  @InjectMocks
  ComprasRoot comprasRoot;

  @Mock
  WebAppAccess webAppAccess;

  @Mock
  HttpServletRequest httpServletRequest;

  @Mock
  PortletRequest portletReq;

  @Test
  public void demo() {
    assertNotNull(comprasRoot);
    // comprasRoot.setMiclaroAppCryptKey("Ll@v3D3Encr1ptac1onPortalCompr@sCl@ro");
    String testEncryptionKey = "Ll@v3D3Encr1ptac1onPortalCompr@sCl@ro";
    MiClaroAppDataBean parsedData = comprasRoot.parseData(
        "H0jlkLXHyWXLAfrQIfjqsQ==", "3", testEncryptionKey);
    assertEquals("51974794467", parsedData.getIdentifier());
  }
  // @Test
  // public void demo2() throws NamingException{
  // comprasRoot.afterCompras(webAppAccess);
  // when(webAppAccess.getHttpServletRequest()).thenReturn(httpServletRequest);
  // when(httpServletRequest.getAttribute(Constants.PORTLET_REQUEST)).thenReturn(portletReq);
  //
  // }

}
