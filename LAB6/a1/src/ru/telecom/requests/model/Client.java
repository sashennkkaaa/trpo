package ru.telecom.requests.model;

/** Клиент (из потока «Данные о клиентах и объектах»). */
public record Client(long id, String fullName, String phone, String email) { }
