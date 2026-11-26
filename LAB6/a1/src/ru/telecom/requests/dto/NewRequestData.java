package ru.telecom.requests.dto;

import ru.telecom.requests.model.RequestChannel;

/** Входной поток «Заявки клиентов» (форма на сайте или ввод диспетчером по звонку). */
public record NewRequestData(long clientId, long objectId, String faultType,
                             String description, RequestChannel channel) { }
