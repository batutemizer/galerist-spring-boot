package com.batutemizer.galerist.controller;

import com.batutemizer.galerist.dto.CurrencyRatesResponse;
import com.batutemizer.galerist.service.ICurrenctRatesService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest/api")
public class RestCurrencyRatesController extends RestBaseController {

    private final ICurrenctRatesService currenciesRatesService;

    public RestCurrencyRatesController(ICurrenctRatesService currenciesRatesService) {
        this.currenciesRatesService = currenciesRatesService;
    }


    @GetMapping("/currency-rates")
    public RootEntitiy<CurrencyRatesResponse> getCurrenciesRates(
            @RequestParam String startDate,@RequestParam String endDate) {

        return ok(currenciesRatesService.getCurrenciesRates(startDate, endDate));
    }
}
