package com.maintena.maintena_backend.Enums;

public enum OrdType {
  PREVENTIVE("PREVENTIVE"),
  CORRECTIVE("CORRECTIVE");

  private final String code;

  OrdType(String code) {
    this.code = code;
  }

  public String getCode() {
    return code;
  }
}
