package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class MyHooks 
{

	@Before
	public void setUp(Scenario scen) 
	{System.out.println("++ Browser get opened for scenario - "+ scen.getName() );}
	
	@After
	public void tearDown(Scenario scen) 
	{System.out.println("++ Browser get closed for scenario - "+ scen.getName());}
	
	@Before("@smoke")
	public void setUp1() 
	{System.out.println("Browser get opened for scenaio with @smoke tag");}
	
	@After("@smoke")
	public void tearDown1() 
	{System.out.println("Browser get closed for scenaio with @smoke tag");}
}
