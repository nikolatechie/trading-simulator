package com.nikolagrujic.tradingsimulator.service;

import com.nikolagrujic.tradingsimulator.dto.StocksListResponse;
import com.nikolagrujic.tradingsimulator.model.StockInfo;
import com.nikolagrujic.tradingsimulator.repository.StockHoldingRepository;
import com.nikolagrujic.tradingsimulator.repository.StockInfoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import java.lang.reflect.Field;
import java.util.Collections;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StockServiceTest {

    @Mock TransactionService transactionService;
    @Mock StockInfoRepository stockInfoRepository;
    @Mock StockHoldingRepository stockHoldingRepository;
    @Mock RestTemplate restTemplate; // will replace the private final field

    StockService stockService;

    @BeforeEach
    void setUp() throws Exception {
        stockService = new StockService(transactionService, stockInfoRepository, stockHoldingRepository);

        // set @Value fields
        Field apiKeyField = StockService.class.getDeclaredField("apiKey");
        apiKeyField.setAccessible(true);
        apiKeyField.set(stockService, "dummy-key");

        Field apiHostField = StockService.class.getDeclaredField("apiHost");
        apiHostField.setAccessible(true);
        apiHostField.set(stockService, "dummy-host");

        // replace the private final restTemplate with our mock
        Field restField = StockService.class.getDeclaredField("restTemplate");
        restField.setAccessible(true);
        restField.set(stockService, restTemplate);
    }

    @Test
    void startRetrievingStocks_savesNewStockInfo() {
        // prepare a sample stock returned by the external API
        StockInfo s = new StockInfo();
        s.setSymbol("ABC");
        s.setCountry(" US ");
        s.setName(" Acme ");
        s.setCurrency("usd");
        s.setExchange("NYSE");
        s.setMicCode("XNAS");

        StocksListResponse body = new StocksListResponse();
        body.setData(Collections.singletonList(s));
        ResponseEntity<StocksListResponse> resp = new ResponseEntity<>(body, HttpStatus.OK);

        when(restTemplate.exchange(any(RequestEntity.class), eq(StocksListResponse.class))).thenReturn(resp);
        when(stockInfoRepository.existsBySymbol("ABC")).thenReturn(false);
        when(stockInfoRepository.save(any(StockInfo.class))).thenAnswer(inv -> inv.getArgument(0));

        // call the method under test (direct call, avoids scheduling proxy)
        stockService.startRetrievingStocks();

        // verify save was attempted
        verify(stockInfoRepository, atLeastOnce()).save(argThat(si -> "ABC".equals(si.getSymbol())));
    }
}