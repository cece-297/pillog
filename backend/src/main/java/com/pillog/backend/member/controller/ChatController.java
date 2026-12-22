package com.pillog.backend.member.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.pillog.backend.member.model.dto.ChatDto;
import com.pillog.backend.member.model.service.ChatService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @PostMapping
    public ResponseEntity<ChatDto.Response> sendMessage(
            @AuthenticationPrincipal Integer memberId,
            @RequestBody ChatDto.Request request) {

        ChatDto.Response response = chatService.processChat(memberId, request);
        return ResponseEntity.ok(response);
    }
}