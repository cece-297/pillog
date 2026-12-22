package com.pillog.backend.member.model.service;

import com.pillog.backend.member.model.dto.ChatDto;

public interface ChatService {
	ChatDto.Response processChat(int memberId, ChatDto.Request request);
}
