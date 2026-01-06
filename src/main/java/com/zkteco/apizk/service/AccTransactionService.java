package com.zkteco.apizk.service;

import com.zkteco.apizk.dto.AccTransactionDTO;
import com.zkteco.apizk.entity.AccTransaction;

import com.zkteco.apizk.repository.AccTransactionRepository;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
@Transactional(readOnly = true)
public class AccTransactionService {

    private final AccTransactionRepository repository;

    public AccTransactionService(AccTransactionRepository repository) {
        this.repository = repository;
    }

    public Page<AccTransaction> buscar(
        LocalDateTime startTime,
        LocalDateTime endTime,
        int page,
        int size
    ) {
        Pageable pageable = PageRequest.of(page, size);

        if (startTime != null && endTime != null) {
            return repository.findByEventTimeBetweenOrderByEventTimeDesc(
                    startTime, endTime, pageable
            );
        }

        if (startTime != null) {
            return repository.findByEventTimeGreaterThanEqualOrderByEventTimeDesc(
                    startTime, pageable
            );
        }

        if (endTime != null) {
            return repository.findByEventTimeLessThanEqualOrderByEventTimeDesc(
                    endTime, pageable
            );
        }

        return repository.findAllByOrderByEventTimeDesc(pageable);
    }

   
    
    public Page<AccTransactionDTO> getTransactions(
            LocalDateTime  startDate,
            LocalDateTime  endDate,
            int page,
            int size
    ) {

        // límite defensivo (seguridad)
        if (size > 100) {
            size = 100;
        }

        PageRequest pageable = PageRequest.of(page, size);

        return repository.findTransactionsByDateRange(
                startDate,
                endDate,
                pageable
        );
    }

}
