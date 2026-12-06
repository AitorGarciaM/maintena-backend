package com.maintena.maintena_backend.Exceptions;

public class EquipmentNotFoundException extends RuntimeException {
  public EquipmentNotFoundException(Long equipmentId) {
    super(equipmentId != null 
      ? "Equipment with id " + equipmentId + " not exists."
      : "Equipment does not exist.");
  }
}
