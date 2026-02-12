package com.claro.domain;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize.Inclusion;

@JsonSerialize(include = Inclusion.NON_NULL)
public class VarArg {

  private List<Arg> arg = new ArrayList();

  public List<Arg> getArg() {
    return arg;
  }

  public void setArg(List<Arg> arg) {
    this.arg = arg;
  }

}
