package com.EberRide.EberRide.Backend.Service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import com.EberRide.EberRide.Backend.DTO.ChatMessageResponseDTO;
import com.EberRide.EberRide.Backend.Model.Booking;
import com.EberRide.EberRide.Backend.Model.ChatMessage;
import com.EberRide.EberRide.Backend.Model.ChatRoom;
import com.EberRide.EberRide.Backend.Model.User;
import com.EberRide.EberRide.Backend.Repository.BookingRepository;
import com.EberRide.EberRide.Backend.Repository.ChatMessageRepository;
import com.EberRide.EberRide.Backend.Repository.ChatRoomRepository;

import java.util.List;
import java.util.UUID;

@Service
public class ChatService {

    private final BookingRepository bookingRepo;
    private final ChatRoomRepository chatRoomRepo;
    private final ChatMessageRepository chatMessageRepo;

    // Manual constructor for dependency injection
    public ChatService(
            BookingRepository bookingRepo,
            ChatRoomRepository chatRoomRepo,
            ChatMessageRepository chatMessageRepo) {

        this.bookingRepo = bookingRepo;
        this.chatRoomRepo = chatRoomRepo;
        this.chatMessageRepo = chatMessageRepo;
    }

    @Transactional
    public ChatMessageResponseDTO sendMessage(
            UUID bookingId, User sender, String message) {

        Booking booking = bookingRepo.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        UUID passengerId = booking.getPassenger().getId();
        UUID driverId = booking.getRide().getDriver().getId();

        if (!sender.getId().equals(passengerId)
                && !sender.getId().equals(driverId)) {
            throw new RuntimeException("Unauthorized chat access");
        }

        ChatRoom chatRoom = chatRoomRepo.findByBooking_Id(bookingId)
                .orElseGet(() -> {
                    ChatRoom newRoom = new ChatRoom();
                    newRoom.setBooking(booking);
                    return chatRoomRepo.save(newRoom);
                });

        ChatMessage chatMessage = new ChatMessage();
        chatMessage.setChatRoom(chatRoom);
        chatMessage.setSender(sender);
        chatMessage.setMessage(message);
        chatMessage.setSentAt(java.time.LocalDateTime.now());

        chatMessageRepo.save(chatMessage);

        return new ChatMessageResponseDTO(
                chatMessage.getId(),
                sender.getId(),
                message,
                chatMessage.getSentAt());
    }

    @Transactional
    public List<ChatMessageResponseDTO> getChatHistory(
            UUID bookingId, User user) {

        Booking booking = bookingRepo.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        UUID passengerId = booking.getPassenger().getId();
        UUID driverId = booking.getRide().getDriver().getId();

        if (!user.getId().equals(passengerId)
                && !user.getId().equals(driverId)) {
            throw new RuntimeException("Unauthorized chat access");
        }

        ChatRoom chatRoom = chatRoomRepo.findByBooking_Id(bookingId)
                .orElse(null);

        if (chatRoom == null) {
            return List.of();
        }

        return chatMessageRepo
                .findByChatRoom_IdOrderBySentAtAsc(chatRoom.getId())
                .stream()
                .map(m -> new ChatMessageResponseDTO(
                        m.getId(),
                        m.getSender().getId(),
                        m.getMessage(),
                        m.getSentAt()))
                .toList();
    }
}
