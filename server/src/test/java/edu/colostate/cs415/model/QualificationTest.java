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

	@Test(expected = IllegalArgumentException.class)
	//@DisplayName("tmcr: Constructor test A2: Fail")
	public void testContructorNull() {
		String description = null;
		Qualification qual = new Qualification(description);
	}

	@Test(expected = IllegalArgumentException.class)
	//@DisplayName("tmcr: Constructor test A3: Fail")
	public void testConstructorEmpty() {
		String description = "";
		Qualification qual = new Qualification(description);
	}
}
