package com.batutemizer.galerist.service;

import com.batutemizer.galerist.dto.CurrencyRatesResponse;

public interface ICurrenctRatesService {

    public CurrencyRatesResponse  getCurrenciesRates(String startDate, String endDate );
}
