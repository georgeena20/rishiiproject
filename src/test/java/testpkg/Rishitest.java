package testpkg;

import org.testng.annotations.Test;

import basepkg.BaseclassRishi;

public class Rishitest extends BaseclassRishi {
	@Test
	public void test()
	{
		login.allproductsClick();
	}

}
