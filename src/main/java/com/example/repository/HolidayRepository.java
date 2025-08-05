
package com.example.repository;

import com.example.model.Holiday;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDate;

public interface HolidayRepository extends ReactiveCrudRepository<Holiday, Long> {
    Flux<Holiday> findByDateBetween(LocalDate start, LocalDate end);
    Mono<Boolean> existsByDate(LocalDate date);
}
