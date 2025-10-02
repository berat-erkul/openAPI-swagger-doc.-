package com.cydeo.client;


import com.cydeo.dto.response.AllCurrencyResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(url = "http://www.cydeodev.com",name = "currency-service")
public interface CurrencyApiClient {

    //http://www.cydeodev.com -->baseUrl
    // /api/v1/currency/all

    @GetMapping("/api/v1/currency/all")
    AllCurrencyResponse getAllCurrencies();

    //http://www.cydeodev.com/ --> baseUrl
    // api/v1/currency/list --> endpoint
    // ?currencies=CAD&currencies=GBP --> Query Parameter
    @GetMapping("/api/v1/currency/list")
    AllCurrencyResponse getListOfCurrencies(@RequestParam("currencies")List<String> currencies);


//    http://www.cydeodev.com -->baseUrl
//    /api/v1/currency/secure/list --> endpoint
//    ?currencies=EUR&currencies=GBP --> Query paraemter
//     Header --> app-id  Cydeo-123
    @GetMapping("/api/v1/currency/secure/list")
    AllCurrencyResponse getListOfCurrenciesSecure(@RequestParam("currencies")List<String> currencies,
                                                  @RequestHeader("app-id") String appId);














}
