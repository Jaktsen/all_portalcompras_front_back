package com.claro.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize.Inclusion;

@JsonSerialize(include = Inclusion.NON_NULL)
public class HeaderDefaultResponse {
  private HeaderValueResponse headerValueResponse;

  @JsonProperty("HeaderResponse")
  public HeaderValueResponse getHeaderValueResponse() {
    return headerValueResponse;
  }

  @JsonProperty("HeaderResponse")
  public void setHeaderValueResponse(HeaderValueResponse headerValueResponse) {
    this.headerValueResponse = headerValueResponse;
  }
}
