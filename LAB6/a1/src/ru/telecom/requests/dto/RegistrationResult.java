package ru.telecom.requests.dto;

import ru.telecom.requests.model.Request;

/** Выходной поток блока A1: «Заявка зарегистрирована, клиент уведомлен». */
public record RegistrationResult(boolean success, Request request, String message) {

    public static RegistrationResult ok(Request request) {
        return new RegistrationResult(true, request, "Заявка зарегистрирована, клиент уведомлен");
    }

    public static RegistrationResult fail(String reason) {
        return new RegistrationResult(false, null, reason);
    }
}
