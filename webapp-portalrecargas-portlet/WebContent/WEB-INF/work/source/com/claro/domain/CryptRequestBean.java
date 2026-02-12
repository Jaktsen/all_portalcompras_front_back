package com.claro.domain;

public class CryptRequestBean {

  private CryptMethods type;
  private String textoOscuro;
  private String key;

  public CryptMethods getType() {
    return type;
  }

  public void setType(CryptMethods type) {
    this.type = type;
  }

  public String getTextoOscuro() {
    return textoOscuro;
  }

  public void setTextoOscuro(String textoOscuro) {
    this.textoOscuro = textoOscuro;
  }

  public String getKey() {
    return key;
  }

  public void setKey(String key) {
    this.key = key;
  }

  @Override
  public String toString() {
    return "CryptRequestBean [type=" + type + ", textoOscuro=" + textoOscuro
        + ", key=" + key + "]";
  }

}
