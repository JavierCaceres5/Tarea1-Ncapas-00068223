package com.pnc.gamestore.exception;

public class BusinessRuleException extends RuntimeException {
    public BusinessRuleException() {
        super();
    }

    public BusinessRuleException(String message) {
        super(message);
    }
}
