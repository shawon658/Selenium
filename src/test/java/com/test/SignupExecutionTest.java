package com.test;

import org.junit.Test;

public class SignupExecutionTest extends BaseClass {
	@Test
	public void signupTest() throws InterruptedException {
		SignupUserData s = new SignupUserData();
		s.setUsername("Mohamed@gmail.com");
		s.setFirstname("Mohamed");
		s.setLastname("Shawon");
		s.setPhone("8623462467");
		s.setPassword("Sa48fhihfi");
		
		SignUpPageAndPageObjects a = new SignUpPageAndPageObjects(driver);
		a.signupPageObjects(s.getUsername(), s.getFirstname(), s.getLastname(), s.getPhone(), s.getPassword());
	}
	@Test
	public void Categories() throws InterruptedException {
		Categories cat = new Categories(driver);
		cat.menSection();
	}
	@Test
	public void Deals() throws InterruptedException {
		Deals deal = new Deals(driver);
		deal.verifyDeals();
	}
	
}
