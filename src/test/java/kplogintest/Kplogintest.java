package kplogintest;

import org.testng.annotations.Test;

import basepkg.Baseclass;
import kplogin.Kploginclass;

public class Kplogintest extends Baseclass
{
	@Test
	public void kplogin()
	{
		Kploginclass obj=new Kploginclass(driver);
		obj.login("Amallu", "fvcjmdhd");
	}

}
