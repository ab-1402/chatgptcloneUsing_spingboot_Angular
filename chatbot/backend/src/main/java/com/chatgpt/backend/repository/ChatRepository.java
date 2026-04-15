package com.chatgpt.backend.repository;

import com.chatgpt.backend.model.Chat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChatRepository extends JpaRepository<Chat, Long> {

    List<Chat> findByUserId(Long userId);

    List<Chat> findByUserIdAndSessionId(Long userId, String sessionId); // ⭐ NEW
}