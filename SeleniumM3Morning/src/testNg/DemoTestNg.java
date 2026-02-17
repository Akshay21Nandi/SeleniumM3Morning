package testNg;

import org.testng.annotations.Test;

public class DemoTestNg {
  @Test(priority = 0)
  public void smoke()
  {
	  System.out.println("Smoke TC Exceuted");
  }
  @Test(priority = 1)
  public void function()
  {
	  System.out.println("function TC Excuted");
  }
  @Test(priority = 2)
  public void regression() {
	  System.out.println("regression TC Excuted");
  }
  
}
