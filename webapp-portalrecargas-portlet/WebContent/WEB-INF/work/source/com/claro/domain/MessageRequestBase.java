package com.claro.domain;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MessageRequestBase {

  private HeaderRequest headerRequest;

  private BodyRequest bodyRequest;

  @JsonProperty("Header")
  public HeaderRequest getHeaderRequest() {
    return headerRequest;
  }

  @JsonProperty("Header")
  public void setHeaderRequest(HeaderRequest headerRequest) {
    this.headerRequest = headerRequest;
  }

  @JsonProperty("Body")
  public BodyRequest getBodyRequest() {
    return bodyRequest;
  }

  @JsonProperty("Body")
  public void setBodyRequest(BodyRequest bodyRequest) {
    this.bodyRequest = bodyRequest;
  }

}
