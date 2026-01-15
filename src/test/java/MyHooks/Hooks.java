package MyHooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
	@Before(order=2)
	public void start()
	{
		System.out.println("from before hook");
	}
	@Before(order=1)
	public void starttwo()
	{
		System.out.println("from before hook second");
	}
	@After
	public void stop()
	{
		System.out.println("from after hook");
	}

}
