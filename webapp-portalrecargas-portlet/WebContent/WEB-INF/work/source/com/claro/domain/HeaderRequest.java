package com.claro.domain;

import com.fasterxml.jackson.annotation.JsonProperty;

public class HeaderRequest {

  private HeaderRequestBean headerRequestBean;

  @JsonProperty("HeaderRequest")
  public HeaderRequestBean getHeaderRequestBean() {
    return headerRequestBean;
  }

  @JsonProperty("HeaderRequest")
  public void setHeaderRequestBean(HeaderRequestBean headerRequestBean) {
    this.headerRequestBean = headerRequestBean;
  }

}
