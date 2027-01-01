package com.mofood.domain.exception;

public class InvalidStateTransitionException extends DomainException {
    public InvalidStateTransitionException(String currentState, String attemptedAction) {
        super(String.format("Action '%s' is not allowed while order is in '%s' state.", attemptedAction, currentState));
    }
}