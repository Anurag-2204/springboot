package com.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.DAO.DaoService;
import com.DTO.dtoInfo;
import com.Entity.User;

@Service
public class UserSerIMPL implements UserService {
	
	@Autowired
	private DaoService ds;

	@Override
	public void register(User user) {
		// TODO Auto-generated method stub
		System.out.println("i am in service layer");
		System.out.println(user);
		ds.registerInDAO(user);
	}

	@Override
	public dtoInfo login(String name, String pass) {
		
		System.out.println("i am in service layer");
		System.out.println(name +" "+ pass);
		return ds.login(name,pass);
		
	}

	@Override
	public List<User> adminLog(String un, String ps) {
		System.out.println("i am in service layer"+un+" "+ps);
		 List<User> uList=ds.adminLogDao(un,ps);
		 return uList;
	}

	@Override
	public List<User> deleteUserById(int uid) {
		System.out.println("i am in service layer"+uid);
		return ds.deleteUserByIdInDao(uid);
	}
	
	@Override
	public User getUserByIdInService(int uid) {
		System.out.println("i am in service layer"+uid);
		return ds.getUserByIdInDao(uid);
		
	}

	@Override
	public List<User> updateUserSer(User user) {
		System.out.println("i am in service layer");
		List<User> allUser= ds.updateUserInDao(user);
		return allUser;
	}

	

}
