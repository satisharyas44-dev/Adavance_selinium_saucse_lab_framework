package Helper_Attribute;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class Depends_upon {

	
	@Test
	private void create_account() {
		Reporter.log("Account create",true);
		

	}
	
	@Test(dependsOnMethods = "create_account")
	private void edit_account() {
		Reporter.log("Account create",true);
		

	}


	

	}


