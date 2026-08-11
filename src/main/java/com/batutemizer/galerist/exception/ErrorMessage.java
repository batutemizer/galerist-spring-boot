package com.batutemizer.galerist.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ErrorMessage {

    private String ofStatic;

    private MessageType messageType;

    public String prepareErrorMessage() {

        StringBuilder stringBuilder = new StringBuilder();

        stringBuilder.append(messageType.getMessage());

        if (this.ofStatic != null) {
            stringBuilder.append(" : " + this.ofStatic);
        }

        return stringBuilder.toString();
    }
}

