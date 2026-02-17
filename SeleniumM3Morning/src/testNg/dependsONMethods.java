package testNg;

import org.testng.annotations.Test;

public class dependsONMethods{
		  @Test(priority = 0)
		  public void smoke()
		  {
			  System.out.println("Smoke TC Exceuted");
		  }
		  @Test(priority = 1,dependsOnMethods="smoke")
		  public void functional()
		  {
			  System.out.println("functional TC Excuted");
		  }
		  @Test(priority = 2,dependsOnMethods="functional")
		  public void regression() {
			  System.out.println("regression TC Excuted");
		  }
}

