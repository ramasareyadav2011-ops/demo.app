package com.user.service.service;

import com.user.service.dto.ResponseDto;
import com.user.service.entity.User;

public interface UserService {
	User saveUser(User user);

	ResponseDto getUser(Long userId);
}