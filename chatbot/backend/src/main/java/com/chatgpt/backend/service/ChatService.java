package com.chatgpt.backend.service;

import com.chatgpt.backend.model.Chat;
import com.chatgpt.backend.repository.ChatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ChatService {

    @Autowired
    private ChatRepository chatRepo;

    @Autowired
    private GeminiService geminiService;

    public Chat processChat(Long userId, String message, String sessionId) {

        String response = geminiService.getResponse(message);

        Chat chat = new Chat();
        chat.setUserId(userId);
        chat.setSessionId(sessionId); // ⭐ NEW
        chat.setMessage(message);
        chat.setResponse(response);
        chat.setTimestamp(LocalDateTime.now());

        return chatRepo.save(chat);
    }

    public List<Chat> getHistory(Long userId, String sessionId) {
        return chatRepo.findByUserIdAndSessionId(userId, sessionId);
    }

    public List<Chat> getAllSessions(Long userId) {
        return chatRepo.findByUserId(userId);
    }

    public void deleteSession(String sessionId) {
        List<Chat> chats = chatRepo.findAll();
        chats.stream()
                .filter(c -> c.getSessionId().equals(sessionId))
                .forEach(chatRepo::delete);
    }
}