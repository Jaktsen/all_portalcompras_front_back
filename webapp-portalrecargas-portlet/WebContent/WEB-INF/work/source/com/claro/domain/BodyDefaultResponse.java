package com.claro.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize.Inclusion;

@JsonSerialize(include = Inclusion.NON_NULL)
public class BodyDefaultResponse {

  private BodyValueResponse bodyValueResponse;

  public BodyValueResponse getBodyValueResponse() {
    return bodyValueResponse;
  }

  @JsonProperty("defaultServiceResponse")
  public void setBodyValueResponse(BodyValueResponse bodyValueResponse) {
    this.bodyValueResponse = bodyValueResponse;
  }

}
