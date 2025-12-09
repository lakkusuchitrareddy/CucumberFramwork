package stepDefination;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utility.BaseClass;

public class Hooks {

    BaseClass baseclass;

   @Before
   public void baseMethod() {
       baseclass = new BaseClass();
       baseclass.init();
   }
   @After
    public void afterMethod() {
       BaseClass.driver.quit();
   }

}
