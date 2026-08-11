 package com.batutemizer.galerist.exception;

import lombok.Getter;

@Getter
public enum MessageType {

    NO_RECORD_EXIST("1004", "kayıt bulunamadı"),
    GENERAL_EXCEPTION("9999", "genel hata oluştu"),
    USER_NOT_FOUND("1006","username bulunamadı"),
    USERNAME_OR_PASSWORD_INVALID("1007","kullanıcı adı veya şifre hatalı"),
    REFRESH_TOKEN_NOT_FOUND("1008","REFRESH TOKEN KULLANILAMIYOR "),
    REFRESH_TOKEN_EXPIRED("1009","REFRESH TOKEN SÜRESİ DOLMUŞTUR"),
    CURRENCY_RATES_IS_OCCURED("1010","Döviz kuru alınamadı"),
    CUSTOMER_AMOUNT_IS_NOT_ENOUGH("1011","Müşteri parası yeterli değil"),
    CAR_IS_SALED("1012","Araba satılmış durumda !");


    private String code;
    private String message;

    MessageType(String code, String message) {
        this.code = code;
        this.message = message;
    }
}

