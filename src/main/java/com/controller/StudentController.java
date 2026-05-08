package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.model.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

@Controller
public class StudentController {
	EntityManagerFactory emf = Persistence.createEntityManagerFactory("jsp");
		@RequestMapping("/reg")
			public String insert() {
		return "register.jsp";
	}
	
	@RequestMapping("/save")
	public String save(Student s) {
		
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		em.persist(s);
		et.commit();
		return "save.jsp";
	}

}
