package com.claro.util;

import java.io.Serializable;

import org.apache.log4j.Logger;

import com.bowstreet.util.IXml;
import com.bowstreet.webapp.WebAppAccess;

public class Sessiones implements Serializable {

  /**
	 * 
	 */
  private static final long serialVersionUID = 1L;
  private static final Logger LOGGER = Logger.getLogger(Sessiones.class);

  public IXml obtenerVariablesSession(WebAppAccess webAppAccess) {
    LOGGER.debug("userAgent:::");
    return null;
  }
}
