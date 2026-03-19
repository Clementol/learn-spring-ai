package com.github.Clementol.learn_spring_ai.dto;

import java.util.List;

public record BookingListResponse(
        List<BookingResponse> bookings, String message
) {
}
