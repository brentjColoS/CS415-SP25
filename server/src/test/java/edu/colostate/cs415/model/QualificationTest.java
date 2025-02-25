package edu.colostate.cs415.model;

import org.junit.*;

public class QualificationTest {

	@Test
	//@DisplayName("tmcr: Constructor test A1: Pass")
	public void testConstructorValid() {
		String description = "test";
		Qualification qual = new Qualification(description);
		Assert.assertEquals(description, qual.getDescription());
	}

	@Test
	//@DisplayName("tmcr: Constructor test A2: Fail")
	public void testContructorNull() {
		String description = null;
		try {
			Qualification qual = new Qualification(description);
			Assert.fail();
		} catch (IllegalArgumentException IA) {
			if (!(IA.getMessage() == "Invalid Qualification Parameters.")) {
				Assert.fail();
			}
		}
	}

	@Test
	//@DisplayName("tmcr: Constructor test A3: Fail")
	public void testConstructorEmpty() {
		String description = "";
		try {
			Qualification qual = new Qualification(description);
			Assert.fail();
		} catch (IllegalArgumentException IA) {
			if (!(IA.getMessage() == "Invalid Qualification Parameters.")) {
				Assert.fail();
			}
		}
	}
}
