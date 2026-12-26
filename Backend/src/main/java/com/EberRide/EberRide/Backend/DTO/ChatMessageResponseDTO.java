package com.EberRide.EberRide.Backend.DTO;

import java.time.LocalDateTime;
import java.util.UUID;

public class ChatMessageResponseDTO {

    private UUID messageId;
    private UUID senderId;
    private String message;
    private LocalDateTime sentAt;

    public ChatMessageResponseDTO() {
    }

    public ChatMessageResponseDTO(
            UUID messageId,
            UUID senderId,
            String message,
            LocalDateTime sentAt) {
        this.messageId = messageId;
        this.senderId = senderId;
        this.message = message;
        this.sentAt = sentAt;
    }

    public UUID getMessageId() {
        return messageId;
    }

    public void setMessageId(UUID messageId) {
        this.messageId = messageId;
    }

    public UUID getSenderId() {
        return senderId;
    }

    public void setSenderId(UUID senderId) {
        this.senderId = senderId;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getSentAt() {
        return sentAt;
    }

    public void setSentAt(LocalDateTime sentAt) {
        this.sentAt = sentAt;
    }
}
