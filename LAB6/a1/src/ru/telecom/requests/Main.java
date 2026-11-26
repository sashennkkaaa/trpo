package ru.telecom.requests;

import ru.telecom.requests.dto.NewRequestData;
import ru.telecom.requests.dto.RegistrationResult;
import ru.telecom.requests.mock.*;
import ru.telecom.requests.model.RequestChannel;
import ru.telecom.requests.service.RequestRegistrationService;

public class Main {
    public static void main(String[] args) {
        RequestRegistrationService service = new RequestRegistrationService(
                new ClientRepository(), new ServiceObjectRepository(), new RequestRepository(),
                new NotificationService(), new RegulationsChecker());

        RegistrationResult result = service.register(
                new NewRequestData(1, 10, "Нет интернета", "Не горит индикатор на роутере",
                        RequestChannel.WEB));

        System.out.println(result.success() + ": " + result.message());
    }
}
