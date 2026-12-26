package com.EberRide.EberRide.Backend.Controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.EberRide.EberRide.Backend.DTO.ChatMessageResponseDTO;
import com.EberRide.EberRide.Backend.Model.User;
import com.EberRide.EberRide.Backend.Service.ChatService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = {
    "http://127.0.0.1:5500",
    "http://localhost:5173"
})
public class ChatRestController {

    private final ChatService chatService;

    // Constructor injection
    public ChatRestController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/history/{bookingId}")
    public List<ChatMessageResponseDTO> getChatHistory(
            @PathVariable UUID bookingId,
            @AuthenticationPrincipal User user) {

        return chatService.getChatHistory(bookingId, user);
    }
}
