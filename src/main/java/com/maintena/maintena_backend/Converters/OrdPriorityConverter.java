package com.maintena.maintena_backend.Converters;

import java.util.stream.Stream;

import com.maintena.maintena_backend.Enums.OrdPriority;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter (autoApply = true)
public class OrdPriorityConverter implements AttributeConverter<OrdPriority, String> {
  @Override
  public String convertToDatabaseColumn(OrdPriority priority) {
    if(priority == null) {
      return null;
    }

    return priority.getCode();
  }

  @Override
  public OrdPriority convertToEntityAttribute(String code) {
    if(code == null) {
      return null;
    }

    return Stream.of(OrdPriority.values())
    .filter(e->
      e.getCode().equals(code)
    )
    .findFirst()
    .orElseThrow(
      () -> new IllegalAccessError("Unknown priority" + code)
    );
  }
}
