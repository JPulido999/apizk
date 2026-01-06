package com.zkteco.apizk.controller;


import com.zkteco.apizk.service.AccTransactionService;
import org.springframework.web.bind.annotation.*;

import com.zkteco.apizk.dto.AccTransactionDTO;
import com.zkteco.apizk.entity.AccTransaction;


import java.time.LocalDateTime;
import org.springframework.format.annotation.DateTimeFormat;

import org.springframework.data.domain.Page;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = "*")
public class AccTransactionController {

    private final AccTransactionService service;

    public AccTransactionController(AccTransactionService service) {
        this.service = service;
    }

    /*@GetMapping
    public Page<AccTransaction> buscar(
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime startTime,

            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime endTime,

            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "50") int size
    ) {
        return service.buscar(startTime, endTime, page, size);
    }*/

    @GetMapping
    public Page<AccTransactionDTO> getTransactions(
            @RequestParam LocalDateTime  startDate,
            @RequestParam LocalDateTime  endDate,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        return service.getTransactions(startDate, endDate, page, size);
    }


}

