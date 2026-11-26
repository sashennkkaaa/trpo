package ru.telecom.requests.model;

/** Статус заявки. В рамках блока A1 используется только NEW. */
public enum RequestStatus {
    NEW,        // зарегистрирована
    PRIORITIZED,
    ASSIGNED,
    IN_PROGRESS,
    CLOSED
}
