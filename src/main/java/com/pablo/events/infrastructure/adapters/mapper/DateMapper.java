package com.pablo.events.infrastructure.adapters.mapper;

import java.time.LocalDate;
import org.mapstruct.Named;

public class DateMapper {
    public LocalDate asLocalDate(java.time.LocalDate date) { return date; } // passthrough
    public java.time.LocalDate fromString(String date) { return date == null? null : java.time.LocalDate.parse(date); }
    public String asString(LocalDate date) { return date == null? null : date.toString(); } // ISO yyyy-MM-dd
}
