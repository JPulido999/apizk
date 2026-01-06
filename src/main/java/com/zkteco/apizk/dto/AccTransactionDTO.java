package com.zkteco.apizk.dto;

import java.time.LocalDateTime;

public interface AccTransactionDTO {

    String getId();

    LocalDateTime getEventTime();

    String getEventName();

    String getDevAlias();

    String getReaderName();

    String getVerifyModeName();

    String getPersonName();

    String getDepartmentName();
}
