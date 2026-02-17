package testNg;

import static org.testng.Assert.fail;

import org.testng.annotations.Test;

public class dependsOnMethod1 {
	  @Test(priority = 0)
	  public void smoke()
	  {
		  fail();
		  System.out.println("Smoke TC Exceuted");
	  }
	  @Test(priority = 1,dependsOnMethods="smoke")
	  public void functional()
	  {
		  System.out.println("functional TC Excuted");
	  }
	  @Test(priority = 2,dependsOnMethods={"functional","smoke"})
	  public void regression() {
		  System.out.println("regression TC Excuted");
	  }
}
