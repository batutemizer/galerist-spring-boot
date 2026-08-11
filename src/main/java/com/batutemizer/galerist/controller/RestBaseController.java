package com.batutemizer.galerist.controller;

public class RestBaseController <T> {

    public <T>RootEntitiy<T> ok(T payload){
        return RootEntitiy.ok(payload);

    }

    public <T>RootEntitiy<T> error(String errorMessage){
        return RootEntitiy.error(errorMessage);

    }
}
