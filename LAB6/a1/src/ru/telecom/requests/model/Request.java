package ru.telecom.requests.model;

import java.time.LocalDateTime;

/** Заявка клиента. */
public class Request {
    private Long id;
    private final long clientId;
    private final long objectId;
    private final String faultType;
    private final String description;
    private final RequestChannel channel;
    private RequestStatus status;
    private final LocalDateTime createdAt;

    public Request(long clientId, long objectId, String faultType, String description,
                   RequestChannel channel) {
        this.clientId = clientId;
        this.objectId = objectId;
        this.faultType = faultType;
        this.description = description;
        this.channel = channel;
        this.status = RequestStatus.NEW;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public long getClientId() { return clientId; }
    public long getObjectId() { return objectId; }
    public String getFaultType() { return faultType; }
    public String getDescription() { return description; }
    public RequestChannel getChannel() { return channel; }
    public RequestStatus getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    @Override
    public String toString() {
        return "Заявка №" + id + " [клиент=" + clientId + ", объект=" + objectId
                + ", тип=" + faultType + ", канал=" + channel + ", статус=" + status + "]";
    }
}
