package com.pillog.backend.model.dto;

import java.time.LocalDateTime;

public class MemberDto {
	
	public static class GoogleLoginRequest {
		private String providerId;
		private String email;
		private String nickname;
		private String profileImage;
		
		public String getProviderId() {
			return providerId;
		}
		public void setProviderId(String providerId) {
			this.providerId = providerId;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getNickname() {
			return nickname;
		}
		public void setNickname(String nickname) {
			this.nickname = nickname;
		}
		public String getProfileImage() {
			return profileImage;
		}
		public void setProfileImage(String profileImage) {
			this.profileImage = profileImage;
		}
		
	}
	public static class ProfileUpdateRequest {
		private String nickname;
		private LocalDateTime birth;
		private Integer height;
		private Integer weight;
		private String gender;
		
		public String getNickname() {
			return nickname;
		}
		public void setNickname(String nickname) {
			this.nickname = nickname;
		}
		public LocalDateTime getBirth() {
			return birth;
		}
		public void setBirth(LocalDateTime birth) {
			this.birth = birth;
		}
		public Integer getHeight() {
			return height;
		}
		public void setHeight(Integer height) {
			this.height = height;
		}
		public Integer getWeight() {
			return weight;
		}
		public void setWeight(Integer weight) {
			this.weight = weight;
		}
		public String getGender() {
			return gender;
		}
		public void setGender(String gender) {
			this.gender = gender;
		}
	}
	
	public static class StateUpdateRequest {
		private Integer stateId;
		private String stateName;
		
		public Integer getStateId() {
			return stateId;
		}
		public void setStateId(Integer stateId) {
			this.stateId = stateId;
		}
		public String getStateName() {
			return stateName;
		}
		public void setStateName(String stateName) {
			this.stateName = stateName;
		}
	}
	
	public static class StateResponse {
		private Integer stateId;
		private String stateName;
		public Integer getStateId() {
			return stateId;
		}
		public void setStateId(Integer stateId) {
			this.stateId = stateId;
		}
		public String getStateName() {
			return stateName;
		}
		public void setStateName(String stateName) {
			this.stateName = stateName;
		}
		
	}
}
