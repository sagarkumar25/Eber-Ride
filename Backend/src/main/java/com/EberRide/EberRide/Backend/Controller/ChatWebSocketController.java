package com.EberRide.EberRide.Backend.Controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import com.EberRide.EberRide.Backend.DTO.ChatMessageRequestDTO;
import com.EberRide.EberRide.Backend.DTO.ChatMessageResponseDTO;
import com.EberRide.EberRide.Backend.Model.User;
import com.EberRide.EberRide.Backend.Repository.UserRepository;
import com.EberRide.EberRide.Backend.Service.ChatService;

import java.security.Principal;

@Controller
public class ChatWebSocketController {

    private final ChatService chatService;
    private final SimpMessagingTemplate messagingTemplate;
    private final UserRepository userRepository;

    public ChatWebSocketController(
            ChatService chatService,
            SimpMessagingTemplate messagingTemplate,
            UserRepository userRepository) {

        this.chatService = chatService;
        this.messagingTemplate = messagingTemplate;
        this.userRepository = userRepository;
    }

    @MessageMapping("/chat.send")
    public void sendMessage(
            @Payload ChatMessageRequestDTO dto,
            Principal principal) {

        try {
            String userEmail = principal.getName();

            System.out.println("Chat message from: " + userEmail);

            User sender = userRepository.findByEmail(userEmail)
                    .orElseThrow(() -> new RuntimeException(
                            "User not found: " + userEmail));

            ChatMessageResponseDTO response = chatService.sendMessage(
                    dto.getBookingId(),
                    sender,
                    dto.getMessage());

            messagingTemplate.convertAndSend(
                    "/topic/chat/" + dto.getBookingId(),
                    response);

            System.out.println("Message sent successfully");

        } catch (Exception e) {
            System.err.println("Error sending message: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
