package com.EberRide.EberRide.Backend.DTO;

import java.util.UUID;

public class ChatMessageRequestDTO {

    private UUID bookingId;
    private String message;

    public ChatMessageRequestDTO() {
    }

    public ChatMessageRequestDTO(UUID bookingId, String message) {
        this.bookingId = bookingId;
        this.message = message;
    }

    public UUID getBookingId() {
        return bookingId;
    }

    public void setBookingId(UUID bookingId) {
        this.bookingId = bookingId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
