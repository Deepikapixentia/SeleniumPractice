package testngprac;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestNGDemo1 {

	@BeforeMethod
	public void browserLaunch() {
		System.out.println("browser launched successfully");
	}

	@Test(priority = 1)
	public void logIn() {

		assertEquals(true, true);// Wontedly failing this test case
		System.out.println("login successfull");
	}

	@Test(priority = 2)
	public void register() {
		System.out.println("register successfully");
	}

	@Test(priority = 3, dependsOnMethods = "logIn")
	public void forgotPassword() {
		System.out.println("forgot password email sent successfully");
	}

	@Test(priority = 4, enabled = false)
	public void changepassword() {
		System.out.println("password changed successfully");
	}

	@AfterMethod
	public void tearDown() {
		System.out.println("logged out successfully");
	}
}
