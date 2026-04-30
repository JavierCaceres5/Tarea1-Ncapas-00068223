package com.pnc.gamestore.model.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum Classification {
    E, E_PLUS_10, T, M;

    @JsonValue
    public String getValue() {
        return this == E_PLUS_10 ? "E+10" : this.name();
    }

    @JsonCreator
    public static Classification fromValue(String value) {
        if ("E+10".equals(value)) return E_PLUS_10;
        return Classification.valueOf(value);
    }
}
