package com.bank.platform.config;

import org.springframework.boot.jackson.JacksonComponent;
import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.ValueSerializer;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@JacksonComponent
public class InstantJsonSerializer extends ValueSerializer<Instant> {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_OFFSET_DATE_TIME.withZone(ZoneId.of("Europe/Istanbul"));

    @Override
    public void serialize(Instant value, JsonGenerator gen, SerializationContext context) {
        gen.writeString(FORMATTER.format(value));
    }
}