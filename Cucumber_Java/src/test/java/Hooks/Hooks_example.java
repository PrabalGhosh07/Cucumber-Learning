package Hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks_example {
	@Before("@Smoke")
	public void beforeSmokeScenario() {
	    System.out.println("Runs only before Smoke scenarios");
	}

	@After("@Regression")
	public void afterRegressionScenario() {
	    System.out.println("Runs only after Regression scenarios");
	}


}
