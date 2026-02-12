package com.claro.util;

import java.awt.Color;
import java.awt.Font;
import java.awt.font.TextAttribute;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.imageio.ImageIO;
import javax.servlet.http.HttpServletRequest;

import nl.captcha.Captcha;
import nl.captcha.gimpy.StretchGimpyRenderer;
import nl.captcha.text.renderer.DefaultWordRenderer;

import org.apache.commons.codec.binary.Base64;
import org.apache.log4j.Logger;

import com.bowstreet.util.IXml;
import com.bowstreet.util.XmlUtil;
import com.bowstreet.webapp.WebAppAccess;
import com.claro.services.ComprasyPagos;
import com.claro.services.ConsultasCompras;

public class Verificacion {

  private static final Logger LOGGER = Logger.getLogger(Verificacion.class);

  public Verificacion() {

  }

  public boolean verificarCaptcha(WebAppAccess webAppAccess,
      String codigoCaptcha) {
    HttpServletRequest req = webAppAccess.getHttpServletRequest();
    Captcha captcha = (Captcha) req.getSession().getAttribute(Captcha.NAME);
    LOGGER.debug("comparando:" + captcha.getAnswer() + "-" + codigoCaptcha);
    return captcha.isCorrect(codigoCaptcha);
  }

  public IXml obtenerCaptcha(WebAppAccess webAppAccess) throws IOException {
    Captcha captcha = generarCaptcha();

    HttpServletRequest req = webAppAccess.getHttpServletRequest();
    req.getSession().setAttribute(Captcha.NAME, captcha);

    String fileEncode = convertirImagenAbase64(captcha.getImage());

    // IXml result = XmlUtil.create(Constantes.CONS_RESULT);
    IXml result = XmlUtil.create("result");
    result.addChildWithText("captcha", fileEncode);
    LOGGER.debug("result:" + result);
    return result;
  }

  public Captcha generarCaptcha() {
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

    Captcha captcha = new Captcha.Builder(120, 35)
        .addText(new DefaultWordRenderer(textColors, textFonts))
        .addBackground().addNoise().build();

    return captcha;
  }

  private String convertirImagenAbase64(BufferedImage image) throws IOException {
    ByteArrayOutputStream baos = new ByteArrayOutputStream();
    ImageIO.write(image, "png", baos);
    baos.flush();
    byte[] bytes = baos.toByteArray();
    baos.close();

    String fileEncode = new String(Base64.encodeBase64(bytes));
    return fileEncode;
  }
}