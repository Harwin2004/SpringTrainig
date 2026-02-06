package com.example.trialInSpringSecurity.hibernate;

import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.cfg.Environment;
import org.hibernate.service.ServiceRegistry;

import com.example.trialInSpringSecurity.model.User;

public class Main {
	public static void main(String[] args) {
		Configuration config = new Configuration();

		Properties settings = new Properties();
		settings.put(Environment.DRIVER, "com.mysql.cj.jdbc.Driver");
		settings.put(Environment.URL, "jdbc:mysql://localhost:3306/security");
		settings.put(Environment.USER, "root");
		settings.put(Environment.PASS, "pcplayer24");
		settings.put(Environment.HBM2DDL_AUTO, "create");
		settings.put(Environment.SHOW_SQL, "true");

		config.setProperties(settings);
		config.addAnnotatedClass(User.class);
		ServiceRegistry registry = new StandardServiceRegistryBuilder().applySettings(config.getProperties()).build();
		SessionFactory factory = config.buildSessionFactory(registry);
		
		List<User> users = new ArrayList<>();

		users.add(new User(1, "harwin", "pass123"));
        users.add(new User(2, "alice", "alice456"));
        users.add(new User(3, "bob", "bob789"));
        users.add(new User(4, "admin", "admin123"));
		
		
		Session session = factory.openSession();
		Transaction transaction = session.beginTransaction();
		
		
		for(User user:users) {
			session.persist(user);
		}
		
		
		transaction.commit();
		session.close();
	}
}
