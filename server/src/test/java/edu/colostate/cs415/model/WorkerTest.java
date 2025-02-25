package edu.colostate.cs415.model;

import java.util.*;

import org.junit.Test;
import org.junit.*;

public class WorkerTest {
	private Worker basecaseWorker;

	@Before
	public void init(){
		String name = "Bob";
		// Qualification Set must be updated once Company and Qualification Constructors have been implemented
		Set<Qualification> qualSet = new HashSet<>();;
		double salary = 10000.0;
		basecaseWorker = new Worker(name, qualSet, salary);
	}


	@Test
	public void workerConstructorTest0() {
		String name = "Bob";
		// Qualification Set must be updated once Company and Qualification Constructors have been implemented
		Set<Qualification> qualSet = new HashSet<>();
		double salary = 10000.0;
		Worker testWorker = new Worker(name, qualSet, salary);
		Assert.assertEquals(name, testWorker.getName());
		assert(qualSet.containsAll(testWorker.getQualifications()));
		assert(salary == testWorker.getSalary());
	}

	@Test(expected = IllegalArgumentException.class)
	public void workerConstructorTest1() {
		String name = null;
		// Qualification Set must be updated once Company and Qualification Constructors have been implemented
		Set<Qualification> qualSet = new HashSet<>();
		double salary = 10000.0;
		Worker testWorker = new Worker(name, qualSet, salary);
	}

	@Test(expected = IllegalArgumentException.class)
	public void workerConstructorTest2() {
		String name = "";
		// Qualification Set must be updated once Company and Qualification Constructors have been implemented
		Set<Qualification> qualSet = new HashSet<>();
		double salary = 10000.0;
		Worker testWorker = new Worker(name, qualSet, salary);
	}

	@Test
	public void workerConstructorTest3() {
		String name = "Bob";
		Set<Qualification> qualSet = new HashSet<>();
		double salary = 10000.0;
		Worker testWorker = new Worker(name, qualSet, salary);
		Assert.assertEquals(name, testWorker.getName());
		assert(qualSet.containsAll(testWorker.getQualifications()));
		assert(salary == testWorker.getSalary());
	}

	/*@Test(expected = IllegalArgumentException.class) //Cannot be implemented until Company and Qualification have further implementation
	public void workerConstructorTest4() {
		String name = "Bob";
		// Qualification Set must be updated once Company and Qualification Constructors have been implemented
		Set<Qualification> qualSet = new HashSet<>();
		double salary = 10000.0;
		Worker testWorker = new Worker(name, qualSet, salary);
	}*/

	@Test(expected = IllegalArgumentException.class)
	public void workerConstructorTest5() {
		String name = "Bob";
		// Qualification Set must be updated once Company and Qualification Constructors have been implemented
		Set<Qualification> qualSet = new HashSet<>();
		double salary = -10000.0;
		Worker testWorker = new Worker(name, qualSet, salary);
	}

	@Test(expected = IllegalArgumentException.class)
	public void workerConstructorTest6() {
		String name = "Bob";
		// Qualification Set must be updated once Company and Qualification Constructors have been implemented
		Set<Qualification> qualSet = new HashSet<>();
		double salary = 0.0;
		Worker testWorker = new Worker(name, qualSet, salary);
	}

	@Test
	public void getNameTest() {
		Assert.assertEquals("Bob", basecaseWorker.getName());
	}

	@Test
	public void getSalaryTest() {
		assert(10000.0 == basecaseWorker.getSalary());
	}

	@Test
	public void getQualificationsTest() {
		// Qualification Set must be updated once Company and Qualification Constructors have been implemented
		Set<Qualification> qualSet = new HashSet<>();
		Assert.assertEquals(qualSet, basecaseWorker.getQualifications());
	}

	@Test
	public void workerEqualsTest0() {
		String name = "Bob";
		Set<Qualification> qualSet = new HashSet<>();;
		double salary = 10000.0;
		Worker testWorker = new Worker(name, qualSet, salary);
		assert(basecaseWorker.equals(testWorker));
	}

	@Test
	public void workerEqualsTest1() {
		String name = "Jim";
		Set<Qualification> qualSet = new HashSet<>();;
		double salary = 10000.0;
		Worker testWorker = new Worker(name, qualSet, salary);
		assert(!basecaseWorker.equals(testWorker));
	}

	@Test
	public void workerEqualsTest2() {
		String testObject = "Bob";
		assert(!basecaseWorker.equals(testObject));
	}
}
