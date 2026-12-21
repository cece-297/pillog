package com.pillog.backend.model.service;

import com.pillog.backend.model.dto.ChatDto;

public interface ChatService {
	ChatDto.Response processChat(int memberId, ChatDto.Request request);
}
