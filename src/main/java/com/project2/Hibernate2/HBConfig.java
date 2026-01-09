package com.project2.Hibernate2;

import java.util.Properties;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.cfg.Environment;

public class HBConfig {
	private static SessionFactory sf;
	public static SessionFactory getsf() {
		if(sf==null) {
			Configuration cfg=new Configuration();
			Properties p=new Properties();
			p.setProperty(Environment.DRIVER,"com.mysql.cj.jdbc.Driver");
			p.setProperty(Environment.URL,"jdbc:mysql://localhost:3306/ksrm");
			p.setProperty(Environment.USER,"root");
			p.setProperty(Environment.PASS,"root");
			p.setProperty(Environment.DIALECT,"org.hibernate.dialect.MySQL8Dialect");
			p.setProperty(Environment.HBM2DDL_AUTO,"update");
			p.setProperty(Environment.SHOW_SQL,"true");
			cfg.setProperties(p);
			cfg.addAnnotatedClass(Customer.class);
			sf=cfg.buildSessionFactory();
			
		}
		return sf;
	}

}

