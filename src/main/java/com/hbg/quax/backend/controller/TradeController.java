package com.hbg.quax.backend.controller;

import com.hbg.quax.common.Trade;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/trades")
public class TradeController {

    @PostMapping
    public void saveTrade(@RequestBody Trade trade) {
        System.out.println("Received trade: " + trade);
    }
}
