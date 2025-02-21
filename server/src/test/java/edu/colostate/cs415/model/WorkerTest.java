package edu.colostate.cs415.model;

import java.util.*;

import org.junit.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.BeforeAll;

public class WorkerTest {

	@BeforeAll
	static void init(){
		String name = "Bob";
		// Qualification Set must be updated once Company and Qualification Constructors have been implemented
		Set<Qualification> qualSet = new Set<Qualification>();
		double salary = 10000.0;
		Worker basecaseWorker = new Worker();
	}


	@Test
	@DisplayName("benspen: Constructor test Base Case")
	public void workerConstructorTest0() {
		String name = "Bob";
		// Qualification Set must be updated once Company and Qualification Constructors have been implemented
		Set<Qualification> qualSet = new Set<Qualification>();
		double salary = 10000.0;
		Worker testWorker = new Worker(name, qualSet, salary);
		assertEquals(name, testWorker.getName());
		assert(qualSet.containsAll(testWorker.getQualifications()));
		assertEquals(salary, testWorker.getSalary());
	}

	@Test
	@DisplayName("benspen: Constructor test A2: Fail")
	public void workerConstructorTest1() {
		String name = null;
		// Qualification Set must be updated once Company and Qualification Constructors have been implemented
		Set<Qualification> qualSet = new Set<Qualification>();
		double salary = 10000.0;
		Worker testWorker;
		assertThrows(IllegalArgumentException.class, () -> new Worker(name, qualSet, salary));
	}

	@Test
	@DisplayName("benspen: Constructor test A3: Fail")
	public void workerConstructorTest2() {
		String name = "";
		// Qualification Set must be updated once Company and Qualification Constructors have been implemented
		Set<Qualification> qualSet = new Set<Qualification>();
		double salary = 10000.0;
		Worker testWorker;
		assertThrows(IllegalArgumentException.class, () -> new Worker(name, qualSet, salary));
	}

	@Test
	@DisplayName("benspen: Constructor test B1: Pass")
	public void workerConstructorTest3() {
		String name = "Bob";
		Set<Qualification> qualSet = new Set<Qualification>();
		double salary = 10000.0;
		Worker testWorker = new Worker(name, qualSet, salary);
		assertEquals(name, testWorker.getName());
		assert(qualSet.containsAll(testWorker.getQualifications()));
		assertEquals(salary, testWorker.getSalary());
	}

	/*@Test //Cannot be implemented until Company and Qualification have further implementation
	@DisplayName("benspen: Constructor test B3: Fail")
	public void workerConstructorTest4() {
		String name = "Bob";
		// Qualification Set must be updated once Company and Qualification Constructors have been implemented
		Set<Qualification> qualSet = new Set<Qualification>();
		double salary = 10000.0;
		Worker testWorker = new Worker(name, qualSet, salary);
		assertThrows(IllegalArgumentException.class, () -> new Worker(name, qualSet, salary));
	}*/

	@Test
	@DisplayName("benspen: Constructor test C1: Fail")
	public void workerConstructorTest5() {
		String name = "Bob";
		// Qualification Set must be updated once Company and Qualification Constructors have been implemented
		Set<Qualification> qualSet = new Set<Qualification>();
		double salary = -10000.0;
		Worker testWorker = new Worker(name, qualSet, salary);
		assertThrows(IllegalArgumentException.class, () -> new Worker(name, qualSet, salary));
	}

	@Test
	@DisplayName("benspen: Constructor test C2: Fail")
	public void workerConstructorTest6() {
		String name = "Bob";
		// Qualification Set must be updated once Company and Qualification Constructors have been implemented
		Set<Qualification> qualSet = new Set<Qualification>();
		double salary = 0.0;
		Worker testWorker = new Worker(name, qualSet, salary);
		assertThrows(IllegalArgumentException.class, () -> new Worker(name, qualSet, salary));
	}

	@Test
	@DisplayName("benspen: getName Test: Pass")
	public void getNameTest() {
		assertEquals("Bob", basecaseWorker.getName());
	}

	@Test
	@DisplayName("benspen: getSalary Test: Pass")
	public void getSalaryTest() {
		assertEquals(10000.0, basecaseWorker.getSalary());
	}

	@Test
	@DisplayName("benspen: getQualifications Test: Pass")
	public void getQualificationsTest() {
		// Qualification Set must be updated once Company and Qualification Constructors have been implemented
		Set<Qualification> qualSet = new Set<Qualification>();
		assertEquals(qualSet, basecaseWorker.getQualifications());
	}
}
