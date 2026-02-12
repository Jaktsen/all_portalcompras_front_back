package com.claro.domain;

public class MiClaroAppDataBean {
  // M movil F fijo
  private MiClaroAppLineTypes lineType;
  // para fijos es customerID, para móviles es su línea móvil
  private String identifier;
  // 1 está logueado en miclaroapp, 0 no está logueado en miclaroapp
  private boolean login;

  // 1 es admin de corporativo (se le muestra el portal), 0 no es admin de
  // corporativo (no deberia mostrarsele el portal)
  private String admin;

  public MiClaroAppLineTypes getLineType() {
    return lineType;
  }

  public void setLineType(MiClaroAppLineTypes lineType) {
    this.lineType = lineType;
  }

  public boolean isLogin() {
    return login;
  }

  public void setLogin(boolean login) {
    this.login = login;
  }

  public String getIdentifier() {
    return identifier;
  }

  public void setIdentifier(String identifier) {
    this.identifier = identifier;
  }

  public String getAdmin() {
    return admin;
  }

  public void setAdmin(String admin) {
    this.admin = admin;
  }

  @Override
  public String toString() {
    return "MiClaroAppDataBean [lineType=" + lineType + ", identifier="
        + identifier + ", login=" + login + ", admin=" + admin + "]";
  }

}
