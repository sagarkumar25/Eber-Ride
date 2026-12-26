package com.EberRide.EberRide.Backend.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.EberRide.EberRide.Backend.Model.ChatMessage;

import java.util.List;
import java.util.UUID;

public interface ChatMessageRepository extends JpaRepository<ChatMessage, UUID> {
    List<ChatMessage> findByChatRoom_IdOrderBySentAtAsc(UUID chatRoomId);
}
