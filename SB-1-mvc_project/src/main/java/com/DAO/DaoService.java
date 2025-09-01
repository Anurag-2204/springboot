package com.DAO;

import java.util.List;

import com.DTO.dtoInfo;
import com.Entity.User;

public interface DaoService {

	void registerInDAO(User user);

	dtoInfo login(String name, String pass);

	List<User> adminLogDao(String un, String ps);

	List<User> deleteUserByIdInDao(int uid);

	User getUserByIdInDao(int uid);

	List<User> updateUserInDao(User user);

}
