package com.EberRide.EberRide.Backend.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.EberRide.EberRide.Backend.Model.ChatRoom;

import java.util.Optional;
import java.util.UUID;

public interface ChatRoomRepository extends JpaRepository<ChatRoom, UUID> {
    Optional<ChatRoom> findByBooking_Id(UUID bookingId);
}
