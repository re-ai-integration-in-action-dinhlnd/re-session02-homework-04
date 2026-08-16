package com.re;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/ai")
public class ChatController {

    private final ChatModel chatModel;

    public ChatController(ChatModel chatModel) {
        this.chatModel = chatModel;
    }

    // 1. Dùng qua GET: /api/ai/chat?message=Xin chào
    @GetMapping("/chat")
    public Map<String, String> chatGet(@RequestParam(defaultValue = "Xin chào!") String message) {
        String response = chatModel.call(message);
        return Map.of("response", response);
    }

    // 2. Dùng qua POST: /api/ai/chat với Body JSON: {"message": "Xin chào"}
    @PostMapping("/chat")
    public Map<String, String> chatPost(@RequestBody Map<String, String> payload) {
        String message = payload.getOrDefault("message", "Xin chào!");
        String response = chatModel.call(message);
        return Map.of("response", response);
    }
}
