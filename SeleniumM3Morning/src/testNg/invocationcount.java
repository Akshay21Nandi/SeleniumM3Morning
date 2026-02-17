package testNg;

import org.testng.annotations.Test;

public class invocationcount {
	  @Test(priority = 0,invocationCount = 2)
	  public void smoke()
	  {
		  System.out.println("Smoke TC Exceuted");
	  }
	  @Test(priority = 1,invocationCount = 3)
	  public void functional()
	  {
		  System.out.println("functional TC Excuted");
	  }
	  @Test(priority = 2,invocationCount = 4)
	  public void regression() {
		  System.out.println("regression TC Excuted");
	  }
}
