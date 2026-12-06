package com.maintena.maintena_backend.Enums;

public enum OrdState {
  PENDING("PENDING"),
  IN_PROGRESS("IN_PROGRESS"),
  COMPLETED("COMPLETED"),
  CANCELED("CANCELED");

  private final String code;

  OrdState(String code) {
    this.code = code;
  }

  public String getCode() {
    return code;
  }
}