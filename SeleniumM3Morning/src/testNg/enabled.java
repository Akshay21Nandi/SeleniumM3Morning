package testNg;

import org.testng.annotations.Test;

public class enabled {
	  @Test(priority = 0,enabled=false)
	  public void smoke()
	  {
		  System.out.println("Smoke TC Exceuted");
	  }
	  @Test(priority = 1)
	  public void functional()
	  {
		  System.out.println("functional TC Excuted");
	  }
	  @Test(priority = 2)
	  public void regression() {
		  System.out.println("regression TC Excuted");
	  }
}
