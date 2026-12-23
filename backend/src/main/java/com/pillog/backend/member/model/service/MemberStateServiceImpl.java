package com.pillog.backend.member.model.service;

import java.util.List;
import java.util.Objects;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pillog.backend.member.exception.BusinessException;
import com.pillog.backend.member.model.dao.MemberStateDao;
import com.pillog.backend.member.model.dto.MemberStateDto;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MemberStateServiceImpl implements MemberStateService {
	
	private final MemberStateDao memberStateDao;
	
	@Override
	@Transactional
	public MemberStateDto.StatesResponse updateMemberStates(Integer memberId, List<Integer> states) {
		if (states.stream().anyMatch(Objects::isNull)) {
				throw new BusinessException(HttpStatus.BAD_REQUEST, "INVALID_STATE_ID", "유효하지 않은 상태 ID가 포함되어 있습니다.");
		}
		
		List<Integer> distinctStateIds = states.stream()
				.distinct()
				.toList();
		
		if (!distinctStateIds.isEmpty()) {
				int existingCount = memberStateDao.countExistingStates(distinctStateIds);
				if (existingCount != distinctStateIds.size()) {
					throw new BusinessException(HttpStatus.BAD_REQUEST, "INVALID_STATE_ID", "존재하지 않는 상태 ID가 포함되어 있습니다.");
				}
		}
		
		memberStateDao.deleteAllByMemberId(memberId);
		
		if (!distinctStateIds.isEmpty()) {
			memberStateDao.insertMemberStates(memberId, distinctStateIds);
		}
		
		return new MemberStateDto.StatesResponse(distinctStateIds);
	}

}
