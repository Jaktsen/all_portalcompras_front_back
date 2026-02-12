package com.claro.domain;

import com.fasterxml.jackson.annotation.JsonProperty;

public class BodyResponse {

  private HeaderDefaultResponse headerDefaultResponse;
  private BodyDefaultResponse bodyDefaultResponse;

  @JsonProperty("Body")
  public BodyDefaultResponse getBodyDefaultResponse() {
    return bodyDefaultResponse;
  }

  @JsonProperty("Body")
  public void setBodyDefaultResponse(BodyDefaultResponse bodyDefaultResponse) {
    this.bodyDefaultResponse = bodyDefaultResponse;
  }

  @JsonProperty("Header")
  public HeaderDefaultResponse getHeaderDefaultResponse() {
    return headerDefaultResponse;
  }

  @JsonProperty("Header")
  public void setHeaderDefaultResponse(
      HeaderDefaultResponse headerDefaultResponse) {
    this.headerDefaultResponse = headerDefaultResponse;
  }

}
