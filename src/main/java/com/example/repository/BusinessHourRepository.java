
package com.example.repository;

import com.example.model.BusinessHour;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface BusinessHourRepository extends ReactiveCrudRepository<BusinessHour, Long> {
    Mono<BusinessHour> findByDayOfWeekAndTimezone(int dayOfWeek, String timezone);
}
