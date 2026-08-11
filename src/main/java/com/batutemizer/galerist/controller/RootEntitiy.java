package com.batutemizer.galerist.controller;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonInclude(value = JsonInclude.Include.NON_NULL)
public class RootEntitiy<T> {

    private Integer status;
    private T payload;
    private String errorMessage;

    public static <T>RootEntitiy<T> ok(T payload){
        RootEntitiy<T> rootEntitiy = new RootEntitiy<T>();
        rootEntitiy.setStatus(200);
        rootEntitiy.errorMessage = "";
        rootEntitiy.setPayload(payload);
        return rootEntitiy;
    }

    public static <T>RootEntitiy<T> error(String errorMessage){
        RootEntitiy<T> rootEntitiy = new RootEntitiy<T>();
        rootEntitiy.setStatus(500);
        rootEntitiy.errorMessage =(errorMessage);
        rootEntitiy.setPayload(null);
        return rootEntitiy;
    }

}
