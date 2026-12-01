package SeleniumJava.SeleniumJava;

import org.testng.annotations.Test;

public class firsttestcase {

	public static void main(String[] args) {
	
		System.out.println("Hello");
	}
	
	@Test(priority=3)
	void login() {
		
		System.out.println("logging in ");
		
		
	}
	@Test(priority=1)
void search() {
		
		System.out.println("searching stuff ");
		
		
	}
	@Test(priority=2)
void logout() {
	
	System.out.println("logging out ");
	
	
}
	
	
	
			

}


