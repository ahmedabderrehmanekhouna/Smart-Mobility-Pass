package sn.smp.mobilitypassservice.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public record ApiMessage(@JsonProperty("status_code") int statusCode, String message) {}
