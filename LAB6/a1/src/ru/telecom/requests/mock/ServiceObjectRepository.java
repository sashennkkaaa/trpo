package ru.telecom.requests.mock;

import ru.telecom.requests.model.ServiceObject;
import java.util.Optional;

/** MOCK: хранилище объектов обслуживания. Объект всегда «принадлежит» запрошенному клиенту. */
public class ServiceObjectRepository {
    public Optional<ServiceObject> findById(long objectId) {
        return Optional.of(new ServiceObject(objectId, 1, "Тестовый адрес"));
    }
}
