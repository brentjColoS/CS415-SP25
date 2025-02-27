package edu.colostate.cs415.model;

import java.util.*;

import org.junit.Test;
import org.junit.*;

public class CompanyTest {
	private Company basecaseCompany;

	@Before
	public void init(){
		String name = "testCompany";
		basecaseCompany = new Company(name);
	}

	@Test
	public void companyConstructorTest0() {
		String name = "testCompany";
		Company testCompany = new Company(name);
		assert(name == testCompany.getName());
	}

	@Test(expected = IllegalArgumentException.class)
	public void companyConstructorTest1() {
		String name = null;
		Company testCompany = new Company(name);
	}

	@Test(expected = IllegalArgumentException.class)
	public void companyConstructorTest2() {
		String name = "";
		Company testCompany = new Company(name);
	}

	@Test
	public void getNameTest() {
		Assert.assertEquals("testCompany", basecaseCompany.getName());
	}

	@Test
	public void companyEqualsTest0() {
		String name = "testCompany";
		Company testCompany = new Company(name);
		assert(basecaseCompany.equals(testCompany));
	}

	@Test
	public void companyEqualsTest1() {
		String name = "test";
		Company testCompany = new Company(name);
		assert(!basecaseCompany.equals(testCompany));
	}

	@Test
	public void companyEqualsTest2() {
		String name = "test";
		assert(!basecaseCompany.equals(name));
	}

	@Test
	public void companyToString() {
		String testToString = "testCompany:0:0";
		assert(basecaseCompany.toString().equals(testToString));
	}

	/*@Test //Complete this testing once createProject() is implemented
	public void workerGetProject0() {
		Qualification testQual = new Qualification("test");
		Set<Qualification> testQualSet = new HashSet<>();
		testQualSet.add(testQual);
		ProjectSize testSize = ProjectSize.BIG;
		Project testProj0 = new Project("testProj0", testQualSet, testSize);
		basecaseCompany.addProject(testProj0);
		assert(basecaseCompany.getProjects().contains(testProj0));
	}*/

	@Test
	public void companyGetProject1() {
		Set<Project> projSet = new HashSet<>();
		assert(basecaseCompany.getProjects().equals(projSet));
	}
}
