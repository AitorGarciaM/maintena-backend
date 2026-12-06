package com.maintena.maintena_backend.DTOs.Responses;

import java.sql.Timestamp;

import com.maintena.maintena_backend.Entities.Equipment;
import com.maintena.maintena_backend.Entities.Orders;
import com.maintena.maintena_backend.Enums.OrdPriority;
import com.maintena.maintena_backend.Enums.OrdState;
import com.maintena.maintena_backend.Enums.OrdType;

public record OrderResponse(
  Long id,
  String description,
  OrdType type,
  OrdPriority priority,
  OrdState state,
  Timestamp createdAt,
  Timestamp completionDate,
  Timestamp cancelationDate,
  String cancelationReason,
  EquipmentSummary equipment
) {
  public record EquipmentSummary(
    Long id,
    String internalId,
    String name
  ) {}

  public static OrderResponse fromEntity(Orders order) {
    Equipment equipment = order.getEquipment();

    EquipmentSummary equipmentSummary = equipment != null
            ? new EquipmentSummary(equipment.getId(), equipment.getInternalId(), equipment.getName())
            : null;

    return new OrderResponse(
      order.getId(),
      order.getDescription(),
      order.getType(),
      order.getPriority(),
      order.getState(),
      order.getCreatedAt(),
      order.getCompletionDate(),
      order.getCancelationDate(),
      order.getCancelationReason(),
      equipmentSummary
    );
  }
}
