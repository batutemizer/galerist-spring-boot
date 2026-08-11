package com.batutemizer.galerist.service.impl;

import com.batutemizer.galerist.dto.CurrencyRatesResponse;
import com.batutemizer.galerist.exception.BaseException;
import com.batutemizer.galerist.exception.ErrorMessage;
import com.batutemizer.galerist.exception.MessageType;
import com.batutemizer.galerist.service.ICurrenctRatesService;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


@Service
public class CurrenctRatesService implements ICurrenctRatesService {


    // https://evds3.tcmb.gov.tr/igmevdsms-dis/series=TP.DK.USD.A&startDate=10-08-2026&endDate=10-08-2026&type=json


    @Override
    public CurrencyRatesResponse getCurrenciesRates(String startDate, String endDate) {
        String rootURL = "https://evds3.tcmb.gov.tr/igmevdsms-dis/";
        String series = "TP.DK.USD.A";
        String type = "json";

        String endpoint = rootURL+"series="+series+"&startDate="+startDate+"&endDate="+endDate+"&type="+type;

        HttpHeaders headers = new HttpHeaders();
        String evdsApiKey = System.getenv("EVDS_API_KEY");

        headers.add("key", evdsApiKey);


        HttpEntity<?> entity = new HttpEntity<>(headers);

        RestTemplate restTemplate = new RestTemplate();

        try {
            ResponseEntity<CurrencyRatesResponse> response = restTemplate.exchange(endpoint, HttpMethod.GET, entity, new ParameterizedTypeReference<CurrencyRatesResponse>() {
            });
            return response.getBody();

        } catch (Exception e) {
            throw new BaseException(new ErrorMessage(e.getMessage(), MessageType.CURRENCY_RATES_IS_OCCURED));
        }






    }
}
