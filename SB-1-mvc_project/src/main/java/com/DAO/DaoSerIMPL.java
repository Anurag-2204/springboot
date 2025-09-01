package com.DAO;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.DTO.dtoInfo;
import com.Entity.User;

@Repository
public class DaoSerIMPL implements DaoService {
	
	@Autowired
	private SessionFactory sf;

	@Override
	public void registerInDAO(User user) {
		
		System.out.println("its dao layer");
		System.out.println(user);
		
		Session s = sf.openSession();
		s.save(user);
		s.beginTransaction().commit();
		System.out.println("user save");
	}
	
	dtoInfo dto = new dtoInfo();
	@Override
	public dtoInfo login(String un, String ps) {
		System.out.println("its dao layer");
		System.out.println(un+" "+ps);
		System.out.println("i am in DAO layer");
		Session s = sf.openSession();
		Query query = s.createQuery("select uName,uPassword,uAdd,age from User where uName =: name");
		query.setString("name", un);
		List<Object[]> resultList = query.getResultList();
		for (Object[] objects : resultList) {

			String name = (String) objects[0];
			System.out.println(name);
			dto.setName(name);

			String pass = (String) objects[1];
			System.out.println(pass);
			dto.setPassword(pass);

			String add = (String) objects[2];
			System.out.println(add);
			dto.setAddress(add);

			Integer age = (Integer) objects[3];
			System.out.println(age);
			dto.setAge(age);

		}
		System.out.println(dto);
		return dto;
	
		
	}
	@Override
	public List<User> adminLogDao(String un, String ps) {
		if(un.equals("admin") && ps.equals("admin123")) {
			Session s = sf.openSession();
			Query query = s.createQuery("from User");
			List<User> uList=query.getResultList();
			return uList;
		}
		return null;
	}
	@Override
	public List<User> deleteUserByIdInDao(int uid) {
		
		Session session = sf.openSession();
		User user = session.get(User.class, uid);

		if (user != null) {
			session.delete(user);
			session.beginTransaction().commit();
			System.out.println("User Deleted");
		}

		Query query = session.createQuery("from User");
		List allUsers = query.getResultList();

		return allUsers;
	}
	@Override
	public List<User> updateUserInDao(User user) {
		Session session = sf.openSession();
		session.update(user);
		session.beginTransaction().commit();
		Query query = session.createQuery("from User");
		List allUsers = query.getResultList();

		return allUsers;
	}
	@Override
	public User getUserByIdInDao(int uid) {
		Session session = sf.openSession();
		User user =  session.get(User.class, uid);

		
		return user ;

		
	}
	

}
