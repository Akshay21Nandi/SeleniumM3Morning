package testNg;

import org.testng.annotations.Test;

public class TestCase extends TestBase{
   @Test(priority=1)
   public void title()
   {
	   System.out.println(" : Title : ");
	   System.out.println(driver.getTitle());
   }
   @Test(priority=2)
   public void url()
   {
	   System.out.println(" : Url :");
	   System.out.println(driver.getCurrentUrl());   
   }
   @Test(priority = 3)
   public void sc()
   {
	   System.out.println(" : sc : ");
	   System.out.println(driver.getPageSource());
   }
}
