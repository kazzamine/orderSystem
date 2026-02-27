package org.sm.springtutoadvanced.domain;

public enum OrderStatus {
    PENDING,
    CONFIRMED,
    SHIPPED,
    COMPLETED,
    CANCELLED;

    public Boolean canTransitionTo(OrderStatus status) {
        return switch (this){
            case PENDING -> status == CONFIRMED;
            case CONFIRMED -> status == SHIPPED;
            case SHIPPED -> status == COMPLETED;
            case COMPLETED -> status == CANCELLED;
            case CANCELLED -> false;
        };
    }

}
