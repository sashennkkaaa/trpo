package ru.telecom.requests.mock;

import ru.telecom.requests.dto.NewRequestData;

/** MOCK: проверка «Нормативных требований» (управляющее воздействие на блок A1). */
public class RegulationsChecker {
    public boolean isCompliant(NewRequestData data) {
        return true;
    }
}
