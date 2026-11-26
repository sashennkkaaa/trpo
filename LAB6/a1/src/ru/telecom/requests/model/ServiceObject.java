package ru.telecom.requests.model;

/** Объект обслуживания клиента (адрес, где нужно выполнить работы). */
public record ServiceObject(long id, long clientId, String address) { }
