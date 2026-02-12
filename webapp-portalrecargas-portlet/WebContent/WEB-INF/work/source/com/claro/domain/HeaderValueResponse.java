package com.claro.domain;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize.Inclusion;

@JsonSerialize(include = Inclusion.NON_NULL)
public class HeaderValueResponse {
  private String varArg;
  private String consumer;
  private String pid;
  private HeaderStatusDefault status;
  private String timestamp;

  @JsonProperty("VarArg")
  public String getVarArg() {
    return varArg;
  }

  @JsonProperty("VarArg")
  public void setVarArg(String varArg) {
    this.varArg = varArg;
  }

  @JsonProperty("consumer")
  public String getConsumer() {
    return consumer;
  }

  @JsonProperty("consumer")
  public void setConsumer(String consumer) {
    this.consumer = consumer;
  }

  @JsonProperty("pid")
  public String getPid() {
    return pid;
  }

  @JsonProperty("pid")
  public void setPid(String pid) {
    this.pid = pid;
  }

  @JsonProperty("status")
  public HeaderStatusDefault getStatus() {
    return status;
  }

  @JsonProperty("status")
  public void setStatus(HeaderStatusDefault status) {
    this.status = status;
  }

  @JsonProperty("timestamp")
  public String getTimestamp() {
    return timestamp;
  }

  @JsonProperty("timestamp")
  public void setTimestamp(String timestamp) {
    this.timestamp = timestamp;
  }
}
