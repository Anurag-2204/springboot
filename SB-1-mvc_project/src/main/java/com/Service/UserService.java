package com.Service;

import java.util.List;

import com.DTO.dtoInfo;
import com.Entity.User;

public interface UserService {

	void register(User user);

	dtoInfo login(String name, String pass);

	List<User> adminLog(String un, String ps);

	List<User> deleteUserById(int uid);

	User getUserByIdInService(int uid);

	List<User> updateUserSer(User user);

}
