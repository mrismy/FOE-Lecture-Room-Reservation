package com.rismy.FoE_RoomReservation.service.interfac;

import com.rismy.FoE_RoomReservation.dto.ChangePasswordDto;
import com.rismy.FoE_RoomReservation.dto.LoginDto;
import com.rismy.FoE_RoomReservation.dto.ResponseDto;
import com.rismy.FoE_RoomReservation.model.User;

public interface UserService {
		
	ResponseDto register(User user);

	ResponseDto getAllUsers();

	ResponseDto login(LoginDto loginDto);

	ResponseDto getUserById(long userId);

	ResponseDto deleteUser(long userId);

	ResponseDto getUserBookings(long userId);

	ResponseDto changePassword(ChangePasswordDto request);

	ResponseDto getUserbyFullName(String fullName);
}
