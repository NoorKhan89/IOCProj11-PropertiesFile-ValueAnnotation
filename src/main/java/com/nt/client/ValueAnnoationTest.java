package com.nt.client;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.env.Environment;

import com.nt.sbeans.PersonalInfo;


public class ValueAnnoationTest 
{
	public static void main(String[] args) {
		ClassPathXmlApplicationContext ctx = new 
				ClassPathXmlApplicationContext("com/nt/cfgs/applicationContext.xml");
		
		//get Spring  bean class cfgs obj ref
		
		PersonalInfo info = ctx.getBean("pInfo",PersonalInfo.class);
		System.out.println(info);
		
		Environment env = ctx .getEnvironment();
		System.out.println("OsName ::"+env.getProperty("os.name"));
		
		
		
	}
}
