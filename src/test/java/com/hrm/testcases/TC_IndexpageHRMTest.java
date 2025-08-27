package com.hrm.testcases;

import org.testng.annotations.*;

import com.hrm.pageobject.indexhrmpage;

public class TC_IndexpageHRMTest extends Baseclasshrm {
	
	@Test
               public void verifypage() {
          
				   driver.get(url);
				   indexhrmpage pg=new indexhrmpage(driver);
            	   pg.entername("Admin");
            	   pg.enterpass("admin123");
            	   pg.clickbut();
               }
}
