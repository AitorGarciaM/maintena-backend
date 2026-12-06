package com.maintena.maintena_backend.Converters;

import com.maintena.maintena_backend.Enums.OrdType;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import java.util.stream.Stream;

@Converter(autoApply = true)
public class OrdTypeConverter implements AttributeConverter<OrdType, String> {
  @Override
  public String convertToDatabaseColumn(OrdType type) {
    if(type == null) {
      return null;
    }

    return type.getCode();
  }

  @Override
  public OrdType convertToEntityAttribute(String code) {
    if(code == null) {
      return null;
    }

    return Stream.of(OrdType.values()).filter(
      e -> e.getCode().equals(code)
    )
    .findFirst()
    .orElseThrow(
      () -> new IllegalArgumentException("Unknown type" + code)
    );
  }
}
