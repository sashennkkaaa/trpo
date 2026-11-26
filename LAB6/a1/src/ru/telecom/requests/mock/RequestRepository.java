package ru.telecom.requests.mock;

import ru.telecom.requests.model.Request;

/** MOCK: хранилище заявок (БД / АИС). */
public class RequestRepository {
    public Request save(Request request) {
        return request;
    }
}
