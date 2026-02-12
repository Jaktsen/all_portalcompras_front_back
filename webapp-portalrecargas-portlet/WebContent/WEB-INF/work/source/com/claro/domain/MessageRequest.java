package com.claro.domain;

import com.fasterxml.jackson.annotation.JsonProperty;

public class MessageRequest {

  private MessageRequestBase messageRequestBase;

  @JsonProperty("MessageRequest")
  public MessageRequestBase getMessageRequestBase() {
    return messageRequestBase;
  }

  @JsonProperty("MessageRequest")
  public void setMessageRequestBase(MessageRequestBase messageRequestBase) {
    this.messageRequestBase = messageRequestBase;
  }

}
