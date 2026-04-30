package com.pnc.gamestore.model.enums;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class ClassificationConverter implements AttributeConverter<Classification, String> {

    @Override
    public String convertToDatabaseColumn(Classification attribute) {
        return attribute == null ? null : attribute.getValue();
    }

    @Override
    public Classification convertToEntityAttribute(String dbData) {
        return dbData == null ? null : Classification.fromValue(dbData);
    }
}
