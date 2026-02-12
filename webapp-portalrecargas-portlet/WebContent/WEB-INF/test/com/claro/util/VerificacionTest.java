package com.claro.util;

import static org.mockito.Mockito.when;

import java.awt.Color;
import java.awt.Font;
import java.awt.font.TextAttribute;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import junit.framework.Assert;

import org.apache.log4j.Logger;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.MockitoJUnitRunner;

import com.bowstreet.util.IXml;
import com.bowstreet.util.XmlUtil;
import com.bowstreet.webapp.Variables;
import com.bowstreet.webapp.WebAppAccess;
import com.claro.util.Verificacion;

import nl.captcha.Captcha;
import nl.captcha.text.renderer.DefaultWordRenderer;

@RunWith(MockitoJUnitRunner.class)
public class VerificacionTest {

  Logger log = Logger.getLogger(VerificacionTest.class);

  @Mock
  WebAppAccess webAppAccess;

  @Mock
  Variables variables;

  @Mock
  Verificacion ver;

  @Spy
  IXml elementCaptcha;
  @Spy
  IXml datosSesionElement;
  @Spy
  IXml lineaActualElement;

  @Mock
  HttpServletRequest req;
  @Mock
  HttpSession session;

  @Spy
  IXml datosSesion;
  @Spy
  IXml element;
  Verificacion verss;
  @Spy
  IXml captcha;

  @Before
  public void init() {
    verss = new Verificacion();
  }

  @Test
  public void verificarCaptcha() {
    // Espaciado
    Map<TextAttribute, Object> attributes = new HashMap<TextAttribute, Object>();
    attributes.put(TextAttribute.TRACKING, 0.3);
    attributes.put(TextAttribute.JUSTIFICATION,
        TextAttribute.JUSTIFICATION_FULL);
    attributes.put(TextAttribute.KERNING, TextAttribute.KERNING_ON);

    List<java.awt.Color> textColors = Arrays.asList(Color.BLACK, Color.RED);
    List<java.awt.Font> textFonts = Arrays.asList(new Font("Monospaced",
        Font.BOLD, 30).deriveFont(attributes), new Font(null, Font.BOLD, 30)
        .deriveFont(attributes));

    when(webAppAccess.getHttpServletRequest()).thenReturn(req);

    Captcha captcha = new Captcha.Builder(120, 35)
        .addText(new DefaultWordRenderer(textColors, textFonts))
        .addBackground().addNoise().build();
    log.info(captcha.getAnswer());

    when(req.getSession()).thenReturn(session);
    when(req.getSession().getAttribute(Captcha.NAME)).thenReturn(captcha);

    Captcha captchass = (Captcha) req.getSession().getAttribute(Captcha.NAME);
    log.info(captchass.getAnswer());

    boolean valor = verss.verificarCaptcha(webAppAccess, captchass.getAnswer());
    Assert.assertEquals(true, valor);
  }

  @Test
  public void generarCaptcha() throws IOException {
    Captcha captcha = verss.generarCaptcha();
    log.info(captcha.getAnswer());
    Assert.assertNotNull(captcha.getAnswer());

  }

}
