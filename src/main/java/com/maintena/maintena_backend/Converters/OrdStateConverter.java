package com.maintena.maintena_backend.Converters;

import java.util.stream.Stream;

import com.maintena.maintena_backend.Enums.OrdState;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter (autoApply = true)
public class OrdStateConverter implements AttributeConverter<OrdState, String>{

  @Override
  public String convertToDatabaseColumn(OrdState state) {
    if(state == null) {
      return null;
    }

    return state.getCode();
  }

  @Override
  public OrdState convertToEntityAttribute(String code) {
    if(code == null) {
      return null;
    }

    return Stream.of(OrdState.values()).
    filter(e ->
      e.getCode().equals(code)
    )
    .findFirst()
    .orElseThrow(
      () -> new IllegalArgumentException("Unknown state" + code)
    );
  }

}
