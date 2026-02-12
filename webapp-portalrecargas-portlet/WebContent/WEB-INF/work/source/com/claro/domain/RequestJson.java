package com.claro.domain;

import com.fasterxml.jackson.annotation.JsonProperty;

public class RequestJson {

  private ValueRequestJson valueRequestJson;

  public ValueRequestJson getValueRequestJson() {
    return valueRequestJson;
  }

  @JsonProperty("requestJson")
  public void setValueRequestJson(ValueRequestJson valueRequestJson) {
    this.valueRequestJson = valueRequestJson;
  }

}
