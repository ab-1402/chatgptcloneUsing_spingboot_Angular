package com.chatgpt.backend.controller;

import com.chatgpt.backend.dto.ChatRequest;
import com.chatgpt.backend.model.Chat;
import com.chatgpt.backend.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/chat")
@CrossOrigin
public class ChatController {

    @Autowired
    private ChatService chatService;

    @PostMapping("/send")
    public Chat send(@RequestBody ChatRequest request) {
        return chatService.processChat(
                request.getUserId(),
                request.getMessage(),
                request.getSessionId()
        );
    }

    @GetMapping("/history/{userId}/{sessionId}")
    public List<Chat> history(@PathVariable Long userId,
                              @PathVariable String sessionId) {
        return chatService.getHistory(userId, sessionId);
    }

    @GetMapping("/sessions/{userId}")
    public List<Chat> sessions(@PathVariable Long userId) {
        return chatService.getAllSessions(userId);
    }

    @DeleteMapping("/delete/{sessionId}")
    public String delete(@PathVariable String sessionId) {
        chatService.deleteSession(sessionId);
        return "Deleted";
    }
}