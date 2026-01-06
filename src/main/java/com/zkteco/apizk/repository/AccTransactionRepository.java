package com.zkteco.apizk.repository;

import com.zkteco.apizk.dto.AccTransactionDTO;
import com.zkteco.apizk.entity.AccTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface AccTransactionRepository
        extends JpaRepository<AccTransaction, String> {

    Page<AccTransaction> findAllByOrderByEventTimeDesc(Pageable pageable);

    Page<AccTransaction> findByEventTimeGreaterThanEqualOrderByEventTimeDesc(
            LocalDateTime startTime,
            Pageable pageable
    );

    Page<AccTransaction> findByEventTimeLessThanEqualOrderByEventTimeDesc(
            LocalDateTime endTime,
            Pageable pageable
    );

    Page<AccTransaction> findByEventTimeBetweenOrderByEventTimeDesc(
            LocalDateTime startTime,
            LocalDateTime endTime,
            Pageable pageable
    );

    @Query(
        value = """
            SELECT
                t.id               AS id,
                t.event_time       AS eventTime,
                t.event_name       AS eventName,
                t.dev_alias        AS devAlias,
                t.reader_name      AS readerName,
                t.verify_mode_name AS verifyModeName,
                p.name             AS personName,
                d.name             AS departmentName
            FROM acc_transaction t
            LEFT JOIN pers_person p ON p.pin = t.pin
            LEFT JOIN auth_department d ON d.id = p.auth_dept_id
            WHERE t.event_time BETWEEN CAST(:startDate AS timestamp)
                                AND CAST(:endDate   AS timestamp)
            ORDER BY t.event_time DESC
            """,
        countQuery = """
            SELECT COUNT(*)
            FROM acc_transaction t
            WHERE t.event_time BETWEEN CAST(:startDate AS timestamp)
                                AND CAST(:endDate   AS timestamp)
            """,
        nativeQuery = true
    )
    Page<AccTransactionDTO> findTransactionsByDateRange(
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate,
            Pageable pageable
    );

}


