package com.pillog.backend.member.model.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MemberDto {
	
	private Integer memberId;
	private String providerId;
	private String provider;
	private String nickname;
	private String email;
	private LocalDateTime regDate;
	private String profileImage;
	private LocalDateTime birth;
	private Integer height;
	private Integer weight;
	private String gender;
	
}
