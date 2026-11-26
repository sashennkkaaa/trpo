package ru.telecom.requests.mock;

import ru.telecom.requests.model.Client;
import java.util.Optional;

/** MOCK: хранилище клиентов («Данные о клиентах и объектах»). Реализуется в другом модуле. */
public class ClientRepository {
    public Optional<Client> findById(long clientId) {
        return Optional.of(new Client(clientId, "Тестовый клиент", "+70000000000", "client@example.com"));
    }
}
