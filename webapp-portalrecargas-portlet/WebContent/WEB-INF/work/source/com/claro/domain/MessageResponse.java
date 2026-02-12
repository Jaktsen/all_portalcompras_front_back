package com.claro.domain;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MessageResponse {

  private BodyResponse bodyResponse;

  @JsonProperty("MessageResponse")
  public BodyResponse getBodyResponse() {
    return bodyResponse;
  }

  @JsonProperty("MessageResponse")
  public void setBodyResponse(BodyResponse bodyResponse) {
    this.bodyResponse = bodyResponse;
  }

}
