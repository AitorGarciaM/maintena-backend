package com.maintena.maintena_backend.Enums;

public enum OrdPriority {
  LOW("LOW"),
  MEDIUM("MEDIUM"),
  HIGH("HIGH");

  private final String code;

  OrdPriority(String code) {
    this.code = code;
  }

  public String getCode() {
    return code;
  }
}
