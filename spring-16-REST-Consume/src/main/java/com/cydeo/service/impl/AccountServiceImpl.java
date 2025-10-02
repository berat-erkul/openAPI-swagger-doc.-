package com.cydeo.service.impl;

import com.cydeo.client.CurrencyApiClient;
import com.cydeo.dto.AccountDTO;
import com.cydeo.dto.UserDTO;
import com.cydeo.dto.response.AllCurrencyResponse;
import com.cydeo.dto.response.CurrencyResponse;
import com.cydeo.entity.Account;
import com.cydeo.entity.User;
import com.cydeo.repository.AccountRepository;
import com.cydeo.service.AccountService;
import com.cydeo.service.UserService;
import com.cydeo.util.MapperUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AccountServiceImpl implements AccountService {

    @Value("${app.id}")
    private String appId;
    private final AccountRepository accountRepository;
    private final UserService userService;
    private final MapperUtil mapperUtil;
    private final CurrencyApiClient currencyApiClient;
    private final RestTemplate restTemplate;

    public AccountServiceImpl(AccountRepository accountRepository, UserService userService, MapperUtil mapperUtil, CurrencyApiClient currencyApiClient, RestTemplate restTemplate) {
        this.accountRepository = accountRepository;
        this.userService = userService;
        this.mapperUtil = mapperUtil;
        this.currencyApiClient = currencyApiClient;
        this.restTemplate = restTemplate;
    }

    /**
     * Retrieves all accounts for a user specified by the username.
     *
     * @param username The username of the user.
     * @return List of AccountDTO representing the user's accounts.
     */
    @Override
    public List<AccountDTO> findAllByUsername(String username) {
        // Fetch all accounts for the user by username and convert each to an AccountDTO.
        return accountRepository.findAllByUser_Username(username).stream()
                .map(account -> {
                    // Convert each Account to an AccountDTO and set the username.
                    AccountDTO accountDTO = mapperUtil.convert(account, new AccountDTO());
                    accountDTO.setUsername(username);
                    //add currency information
//                    example other currency
//                    Map<String, BigDecimal> otherCurrencies = new LinkedHashMap<>();
//                    otherCurrencies.put("EUR",new BigDecimal(3000));
//                    otherCurrencies.put("CAD",new BigDecimal(5000));

                    accountDTO.setOtherCurrencies(getAllCurrenciesByBalance(accountDTO.getBalance()));
                    return accountDTO;
                })
                .collect(Collectors.toList());
    }

    private Map<String, BigDecimal> getAllCurrenciesByBalance(BigDecimal balance) {
        //we need to send request to cydeoDev api to get currency exchange rates
//        1.FeignClient
        //AllCurrencyResponse allCurrencies = currencyApiClient.getAllCurrencies();
//        2.RestTemplate
        String baseUrl = "http://www.cydeodev.com";
//        String URI =  baseUrl +"/api/v1/currency/all";
//        AllCurrencyResponse allCurrencies = restTemplate.getForObject(URI, AllCurrencyResponse.class);
//       3.RestClient
        RestClient restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .build();

        AllCurrencyResponse allCurrencies = restClient.get()
                .uri("/api/v1/currency/all")
                .retrieve()
                .body(AllCurrencyResponse.class);


        List<CurrencyResponse> currencyResponseList = allCurrencies.getData();
        //creating empty map to set the values
        Map<String,BigDecimal> otherCurrencies = new LinkedHashMap<>();

        //calculate new balance for each currency code and assign balance values
        currencyResponseList.forEach(eachCurrency -> {
            BigDecimal currencyBalance = balance.multiply(eachCurrency.getUsdExchangeRate()).setScale(2, RoundingMode.HALF_UP);
            otherCurrencies.put(eachCurrency.getCurrencyCode(),currencyBalance);
        });

        //return otherCurrencies
        return otherCurrencies;
    }

    /**
     * Generates a random account number.
     *
     * @return The randomly generated account number.
     */
    private Long generateAccountNumber() {
        return (long) (Math.random() * 1000000000000L);
    }

    /**
     * Creates a new account for the user specified in the accountDTO.
     *
     * @param accountDTO The AccountDTO containing account information.
     * @return The created AccountDTO.
     */
    @Override
    public AccountDTO create(AccountDTO accountDTO) {
        // Find the user by username using the UserService.
        UserDTO user = userService.findByUsername(accountDTO.getUsername());

        // Convert the AccountDTO to an Account entity for database storage.
        Account accountToSave = mapperUtil.convert(accountDTO, new Account());

        // Set the user of the account by converting the UserDTO to a User entity.
        accountToSave.setUser(mapperUtil.convert(user, new User()));

        // Generate a random account number for the new account.
        accountToSave.setAccountNumber(generateAccountNumber());

        // Save the newly created account to the database.
        Account newAccount = accountRepository.save(accountToSave);

        // Convert the saved Account entity back to an AccountDTO for response.
        AccountDTO accountToReturn = mapperUtil.convert(newAccount, new AccountDTO());

        // Set the username in the returned AccountDTO for consistency.
        accountToReturn.setUsername(user.getUsername());

        // Return the created AccountDTO.
        return accountToReturn;
    }

    @Override
    public List<AccountDTO> findAllByUsernameAndCurrencyList(String username, List<String> currencyList) {
        // Fetch all accounts for the user by username and convert each to an AccountDTO.
        return accountRepository.findAllByUser_Username(username).stream()
                .map(account -> {
                    // Convert each Account to an AccountDTO and set the username.
                    AccountDTO accountDTO = mapperUtil.convert(account, new AccountDTO());
                    accountDTO.setUsername(username);
                    //add currency information

                    accountDTO.setOtherCurrencies(getListOfCurrenciesByBalanceSecure(accountDTO.getBalance(),currencyList));
                    return accountDTO;
                })
                .collect(Collectors.toList());
    }

    private Map<String, BigDecimal> getListOfCurrenciesByBalance(BigDecimal balance, List<String> currencyList) {
        //we need to send request to cydeoDev api to get currency exchange rates
//        1.FeignClient
        //AllCurrencyResponse allCurrencies = currencyApiClient.getAllCurrencies();
//        2.RestTemplate
        String baseUrl = "http://www.cydeodev.com";
        String URI =  baseUrl +"/api/v1/currency/list";
//
//        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(URI)
//                .queryParam("currencies",String.join(",",currencyList));
//
//        AllCurrencyResponse allCurrencies = restTemplate.getForObject(builder.toUriString(), AllCurrencyResponse.class);
//      3.RestClient

        RestClient restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .build();

        AllCurrencyResponse allCurrencies = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .queryParam("currencies", currencyList)
                        .path("/api/v1/currency/list").build())
                .retrieve()
                .body(AllCurrencyResponse.class);

        List<CurrencyResponse> currencyResponseList = allCurrencies.getData();
        //creating empty map to set the values
        Map<String,BigDecimal> otherCurrencies = new LinkedHashMap<>();

        //calculate new balance for each currency code and assign balance values
        currencyResponseList.forEach(eachCurrency -> {
            BigDecimal currencyBalance = balance.multiply(eachCurrency.getUsdExchangeRate()).setScale(2, RoundingMode.HALF_UP);
            otherCurrencies.put(eachCurrency.getCurrencyCode(),currencyBalance);
        });

        //return otherCurrencies
        return otherCurrencies;
    }


    private Map<String, BigDecimal> getListOfCurrenciesByBalanceSecure(BigDecimal balance, List<String> currencyList) {
        //we need to send request to cydeoDev api to get currency exchange rates
//          1.FeignClient
//        AllCurrencyResponse allCurrencies = currencyApiClient.getListOfCurrenciesSecure(currencyList,appId);
        //        2.RestTemplate
        String baseUrl = "http://www.cydeodev.com";
//        String URI =  baseUrl +"/api/v1/currency/list";
//        //query parameter
//        UriComponentsBuilder builder = UriComponentsBuilder.fromUriString(URI)
//                .queryParam("currencies",String.join(",",currencyList));
//
//        //Adding headers
//        HttpHeaders headers = new HttpHeaders();
//        //we want to get json response body
//        headers.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
//        //how to pass app-id with request header
//        headers.set("app-id",appId);
//
//        HttpEntity<String> entity = new HttpEntity<>(headers);
//
//        ResponseEntity<AllCurrencyResponse> allCurrencies = restTemplate.exchange(
//                builder.toUriString(),
//                HttpMethod.GET,
//                entity,
//                AllCurrencyResponse.class
//        );
//      3.RestClient
        RestClient restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .build();

        AllCurrencyResponse allCurrencies = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .queryParam("currencies", currencyList)
                        .path("/api/v1/currency/list").build())
                .header("app-id",appId)
                .retrieve()
                .body(AllCurrencyResponse.class);


        List<CurrencyResponse> currencyResponseList = allCurrencies.getData();
        //creating empty map to set the values
        Map<String,BigDecimal> otherCurrencies = new LinkedHashMap<>();

        //calculate new balance for each currency code and assign balance values
        currencyResponseList.forEach(eachCurrency -> {
            BigDecimal currencyBalance = balance.multiply(eachCurrency.getUsdExchangeRate()).setScale(2, RoundingMode.HALF_UP);
            otherCurrencies.put(eachCurrency.getCurrencyCode(),currencyBalance);
        });

        //return otherCurrencies
        return otherCurrencies;
    }


}
