package ru.telecom.requests.service;

import ru.telecom.requests.dto.NewRequestData;
import ru.telecom.requests.dto.RegistrationResult;
import ru.telecom.requests.mock.ClientRepository;
import ru.telecom.requests.mock.NotificationService;
import ru.telecom.requests.mock.RegulationsChecker;
import ru.telecom.requests.mock.RequestRepository;
import ru.telecom.requests.mock.ServiceObjectRepository;
import ru.telecom.requests.model.Client;
import ru.telecom.requests.model.Request;
import ru.telecom.requests.model.ServiceObject;

import java.util.Optional;

/**
 * Функциональный блок A1 «Принимать и регистрировать заявки».
 *
 * Вход:        Заявки клиентов, Данные о клиентах и объектах
 * Управление:  Нормативные требования
 * Механизмы:   АИС, Диспетчер
 * Выход:       Заявка зарегистрирована, клиент уведомлен
 */
public class RequestRegistrationService {

    private final ClientRepository clients;
    private final ServiceObjectRepository objects;
    private final RequestRepository requests;
    private final NotificationService notifications;
    private final RegulationsChecker regulations;

    public RequestRegistrationService(ClientRepository clients,
                                      ServiceObjectRepository objects,
                                      RequestRepository requests,
                                      NotificationService notifications,
                                      RegulationsChecker regulations) {
        this.clients = clients;
        this.objects = objects;
        this.requests = requests;
        this.notifications = notifications;
        this.regulations = regulations;
    }

    public RegistrationResult register(NewRequestData data) {
        // 1. Проверка полноты и корректности введённых данных
        String error = validate(data);
        if (error != null) {
            return RegistrationResult.fail(error);
        }

        // 2. Проверка по нормативным требованиям
        if (!regulations.isCompliant(data)) {
            return RegistrationResult.fail("Заявка не соответствует нормативным требованиям");
        }

        // 3. Поиск клиента и объекта обслуживания
        Optional<Client> client = clients.findById(data.clientId());
        if (client.isEmpty()) {
            return RegistrationResult.fail("Клиент не найден: " + data.clientId());
        }

        Optional<ServiceObject> object = objects.findById(data.objectId());
        if (object.isEmpty() || object.get().clientId() != data.clientId()) {
            return RegistrationResult.fail("Объект не найден или не принадлежит клиенту");
        }

        // 4. Создание и сохранение заявки (статус NEW)
        Request request = new Request(data.clientId(), data.objectId(), data.faultType(),
                data.description(), data.channel());
        Request saved = requests.save(request);

        // 5. Уведомление клиента
        notifications.notifyClient(client.get(), saved);

        return RegistrationResult.ok(saved);
    }

    private String validate(NewRequestData data) {
        if (data == null) {
            return "Пустая заявка";
        }
        if (data.faultType() == null || data.faultType().isBlank()) {
            return "Не указан тип неисправности";
        }
        if (data.description() == null || data.description().isBlank()) {
            return "Не заполнено описание проблемы";
        }
        if (data.channel() == null) {
            return "Не указан канал поступления заявки";
        }
        return null;
    }
}
