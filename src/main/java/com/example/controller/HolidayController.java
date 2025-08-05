
package com.example.controller;

import com.example.model.Holiday;
import com.example.model.BusinessHour;
import com.example.repository.HolidayRepository;
import com.example.repository.BusinessHourRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.*;

@RestController
@RequestMapping("/holidays")
public class HolidayController {

    @Autowired
    private HolidayRepository holidayRepository;

    @Autowired
    private BusinessHourRepository businessHourRepository;

    @GetMapping
    public Flux<Holiday> getHolidays(@RequestParam int year, @RequestParam(required = false) Integer month) {
        LocalDate start = (month != null) ? LocalDate.of(year, month, 1) : LocalDate.of(year, 1, 1);
        LocalDate end = (month != null) ? start.withDayOfMonth(start.lengthOfMonth()) : LocalDate.of(year, 12, 31);
        return holidayRepository.findByDateBetween(start, end);
    }

    @GetMapping("/is-holiday")
    public Mono<Boolean> isHoliday(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return holidayRepository.existsByDate(date);
    }

    @PostMapping("/business-hour")
    public Mono<Boolean> isBusinessHour(@RequestBody BusinessHourRequest request) {
        try {
            ZonedDateTime zdt = ZonedDateTime.of(request.getDateTime(), ZoneId.of(request.getTimeZone()));
            int day = zdt.getDayOfWeek().getValue();
            LocalTime time = zdt.toLocalTime();
            return businessHourRepository.findByDayOfWeekAndTimezone(day, request.getTimeZone())
                .map(bh -> !time.isBefore(bh.getStartTime()) && !time.isAfter(bh.getEndTime()))
                .defaultIfEmpty(false);
        } catch (Exception e) {
            return Mono.error(new IllegalArgumentException("Invalid timezone or datetime"));
        }
    }

    public static class BusinessHourRequest {
        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
        private LocalDateTime dateTime;
        private String timeZone;
        public LocalDateTime getDateTime() { return dateTime; }
        public void setDateTime(LocalDateTime dateTime) { this.dateTime = dateTime; }
        public String getTimeZone() { return timeZone; }
        public void setTimeZone(String timeZone) { this.timeZone = timeZone; }
    }
}
