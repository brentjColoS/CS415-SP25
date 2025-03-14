package edu.colostate.cs415.model;

import java.util.*;

import org.junit.Test;

import edu.colostate.cs415.dto.WorkerDTO;

import org.junit.*;

public class WorkerTest {
	private Worker basecaseWorker;

	@Before
	public void init(){
		String name = "Bob";
		Set<Qualification> qualSet = new HashSet<>();
		Qualification testQual = new Qualification("test");
		qualSet.add(testQual);
		double salary = 10000.0;
		basecaseWorker = new Worker(name, qualSet, salary);
	}


	@Test
	public void workerConstructorTest0() {
		String name = "Bob";
		Set<Qualification> qualSet = new HashSet<>();
		Qualification testQual = new Qualification("test");
		qualSet.add(testQual);
		double salary = 10000.0;
		Worker testWorker = new Worker(name, qualSet, salary);
		Assert.assertEquals(name, testWorker.getName());
		assert(qualSet.containsAll(testWorker.getQualifications()));
		assert(salary == testWorker.getSalary());
	}

	@Test(expected = IllegalArgumentException.class)
	public void workerConstructorTest1() {
		String name = null;
		Set<Qualification> qualSet = new HashSet<>();
		Qualification testQual = new Qualification("test");
		qualSet.add(testQual);
		double salary = 10000.0;
		Worker testWorker = new Worker(name, qualSet, salary);
	}

	@Test(expected = IllegalArgumentException.class)
	public void workerConstructorTest2() {
		String name = "";
		Set<Qualification> qualSet = new HashSet<>();
		Qualification testQual = new Qualification("test");
		qualSet.add(testQual);
		double salary = 10000.0;
		Worker testWorker = new Worker(name, qualSet, salary);
	}

	@Test(expected = IllegalArgumentException.class) //FIXED
	public void workerConstructorTest3() {
		String name = "Bob";
		Set<Qualification> qualSet = new HashSet<>();
		double salary = 10000.0;
		Worker testWorker = new Worker(name, qualSet, salary);
	}

	@Test(expected = IllegalArgumentException.class)
	public void workerConstructorTest4() {
		String name = "Bob";
		Set<Qualification> qualSet = new HashSet<>();
		Qualification testQual = new Qualification("test");
		qualSet.add(testQual);
		double salary = -10000.0;
		Worker testWorker = new Worker(name, qualSet, salary);
	}

	@Test //FIXED
	public void workerConstructorTest5() {
		String name = "Bob";
		Set<Qualification> qualSet = new HashSet<>();
		Qualification testQual = new Qualification("test");
		qualSet.add(testQual);
		double salary = 0.0;
		Worker testWorker = new Worker(name, qualSet, salary);
		assert(qualSet.containsAll(testWorker.getQualifications()));
		assert(salary == testWorker.getSalary());
	}

	@Test(expected = IllegalArgumentException.class)
	public void workerConstructorTest6() {
		String name = "Bob";
		Set<Qualification> qualSet = new HashSet<>();
		Qualification testQual = null;
		qualSet.add(testQual);
		double salary = 10000.0;
		Worker testWorker = new Worker(name, qualSet, salary);
	}

	@Test(expected = IllegalArgumentException.class)
	public void workerConstructorTest7() {
		String name = "Bob";
		Set<Qualification> qualSet = null;
		double salary = 10000.0;
		Worker testWorker = new Worker(name, qualSet, salary);
	}

	@Test(expected = IllegalArgumentException.class)
	public void workerConstructorTest8() {
		String name = "Bob";
		Set<Qualification> qualSet = new HashSet<>();
		double salary = 10000.0;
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
	public void getQualificationsTest0() {
		Qualification testQual = new Qualification("test");
		Set<Qualification> qualSet = new HashSet<>();
		qualSet.add(testQual);
		Assert.assertEquals(qualSet, basecaseWorker.getQualifications());
	}

	@Test
	public void getQualificationsTest1() { //FIXED
		Qualification testQual = new Qualification("test");
		Set<Qualification> qualTestSet = new HashSet<>();
		Set<Qualification> qualSet = new HashSet<>();
		qualSet.add(testQual);
		qualTestSet.add(testQual);
		String name = "Bob";
		double salary = 10000.0;
		basecaseWorker = new Worker(name, qualSet, salary);
		Assert.assertEquals(qualTestSet, basecaseWorker.getQualifications());
	}
	
	@Test
	public void getProjectsTest0() {
		Set<Project> projSet = new HashSet<>();

		Qualification testQual = new Qualification("test");
		Set<Qualification> testQualSet = new HashSet<>();
		testQualSet.add(testQual);

		ProjectSize testSize = ProjectSize.MEDIUM;
		Project testProj = new Project("testProj", testQualSet, testSize);
		basecaseWorker.addProject(testProj);

		Set<Project> testProjSet = new HashSet<>();
		testProjSet.add(testProj);

		Assert.assertEquals(testProjSet, basecaseWorker.getProjects());
	}

	@Test
	public void getProjectsTest1() {
		Set<Project> projSet = new HashSet<>();
		Assert.assertEquals(projSet, basecaseWorker.getProjects());
	}

	@Test
	public void workerEqualsTest0() { //FIXED
		String name = "Bob";
		Set<Qualification> qualSet = new HashSet<>();
		Qualification testQual = new Qualification("test");
		qualSet.add(testQual);
		double salary = 10000.0;
		Worker testWorker = new Worker(name, qualSet, salary);
		assert(basecaseWorker.equals(testWorker));
	}

	@Test
	public void workerEqualsTest1() { //FIXED
		String name = "Jim";
		Set<Qualification> qualSet = new HashSet<>();
		Qualification testQual = new Qualification("test");
		qualSet.add(testQual);
		double salary = 10000.0;
		Worker testWorker = new Worker(name, qualSet, salary);
		assert(!basecaseWorker.equals(testWorker));
	}

	@Test
	public void workerEqualsTest2() {
		String testObject = "Bob";
		assert(!basecaseWorker.equals(testObject));
	}

	@Test
	public void workerHashCodeTest0() {
		String testName = "Bob";
		int nameHash = testName.hashCode();
		assert(basecaseWorker.hashCode() == nameHash);
	}

	@Test
	public void workerHashCodeTest1() {
		String testName = "";
		int emptyHash = testName.hashCode();
		assert(basecaseWorker.hashCode() != emptyHash);
	}

	@Test
	public void workerToString0() {
		String testToString = "Bob:0:1:10000";
		assert(basecaseWorker.toString().equals(testToString));
	}

	@Test
	public void workerToString1() {
		String testToString = "Bob:0:1:10000.0";
		assert(!basecaseWorker.toString().equals(testToString));
	}

	@Test
	public void workerToString2() {
		String testToString = "Bob:1:1:10000";
		Qualification testQual = new Qualification("test");
		Set<Qualification> testQualSet = new HashSet<>();
		testQualSet.add(testQual);
		ProjectSize testSize = ProjectSize.BIG;
		Project testProj0 = new Project("testProj0", testQualSet, testSize);
		basecaseWorker.addProject(testProj0);
		assert(basecaseWorker.toString().equals(testToString));
	}

	@Test
	public void workerSetSalaryTest0() {
		Double newSalary = 100000.0;
		basecaseWorker.setSalary(newSalary);
		assert(basecaseWorker.getSalary() == 100000.0);
	}

	@Test
	public void workerSetSalaryTest1() { //FIXED
		Double newSalary = 0.0;
		basecaseWorker.setSalary(newSalary);
		assert(basecaseWorker.getSalary() == 0.0);
	}

	@Test(expected = IllegalArgumentException.class)
	public void workerSetSalaryTest2() {
		Double newSalary = -10000.0;
		basecaseWorker.setSalary(newSalary);
	}

	@Test
	public void workerAddQualificationTest0() { //FIXED
		Qualification testQual = new Qualification("test");
		String name = "Bob";
		Set<Qualification> qualSet = new HashSet<>();
		qualSet.add(testQual);
		double salary = 10000.0;
		Worker testWorker = new Worker(name, qualSet, salary);

		Qualification testQual0 = new Qualification("test0");
		testWorker.addQualification(testQual0);
		assert(testWorker.getQualifications().contains(testQual0));
	}

	@Test(expected = IllegalArgumentException.class) //Incorrect ??
	public void workerAddQualificationTest1() {
		Qualification testQual = new Qualification("test");
		basecaseWorker.addQualification(testQual);
		basecaseWorker.addQualification(testQual);
	}

	@Test(expected = IllegalArgumentException.class)
	public void workerAddQualificationTest2() {
		Qualification testQual = null;
		basecaseWorker.addQualification(testQual);
	}

	@Test
	public void workerAddProjectTest0() {
		Qualification testQual = new Qualification("test");
		Set<Qualification> testQualSet = new HashSet<>();
		testQualSet.add(testQual);

		ProjectSize testSize = ProjectSize.MEDIUM;
		Project testProj = new Project("testProj", testQualSet, testSize);
		basecaseWorker.addProject(testProj);

		Set<Project> testProjSet = new HashSet<>();
		testProjSet.add(testProj);

		assert(basecaseWorker.getProjects().containsAll(testProjSet));
	}

	@Test(expected = IllegalArgumentException.class)
	public void workerAddProjectTest1() {
		Project testProj = null;
		basecaseWorker.addProject(testProj);
	}

	@Test
	public void workerRemoveProjectTest0() {
		Qualification testQual = new Qualification("test");
		Set<Qualification> testQualSet = new HashSet<>();
		testQualSet.add(testQual);

		ProjectSize testSize = ProjectSize.MEDIUM;
		Project testProj = new Project("testProj", testQualSet, testSize);
		basecaseWorker.addProject(testProj);

		Set<Project> testProjSet = new HashSet<>();
		testProjSet.add(testProj);
		assert(basecaseWorker.getProjects().containsAll(testProjSet));

		basecaseWorker.removeProject(testProj);

		assert(basecaseWorker.getProjects().isEmpty());
	}

	@Test(expected = IllegalArgumentException.class)
	public void workerRemoveProjectTest1() {
		Project testProj = null;
		basecaseWorker.removeProject(testProj);
	}

	@Test
	public void workerGetWorkloadTest0() {
		Qualification testQual = new Qualification("test");
		Set<Qualification> testQualSet = new HashSet<>();
		testQualSet.add(testQual);
		ProjectSize testSize = ProjectSize.BIG;

		Project testProj0 = new Project("testProj0", testQualSet, testSize);
		Project testProj1 = new Project("testProj1", testQualSet, testSize);
		Project testProj2 = new Project("testProj2", testQualSet, testSize);
		
		basecaseWorker.addProject(testProj0);
		basecaseWorker.addProject(testProj1);
		basecaseWorker.addProject(testProj2);

		assert(basecaseWorker.getWorkload() == 9);
	}

	@Test
	public void workerGetWorkloadTest1() {
		Qualification testQual = new Qualification("test");
		Set<Qualification> testQualSet = new HashSet<>();
		testQualSet.add(testQual);
		ProjectSize testSize = ProjectSize.BIG;

		Project testProj0 = new Project("testProj0", testQualSet, testSize);
		Project testProj1 = new Project("testProj1", testQualSet, testSize);
		Project testProj2 = new Project("testProj2", testQualSet, testSize);
		testProj2.setStatus(ProjectStatus.FINISHED);
		
		basecaseWorker.addProject(testProj0);
		basecaseWorker.addProject(testProj1);
		basecaseWorker.addProject(testProj2);

		assert(basecaseWorker.getWorkload() == 6);
	}

	@Test
	public void workerGetWorkloadTest2() {
		Qualification testQual = new Qualification("test");
		Set<Qualification> testQualSet = new HashSet<>();
		testQualSet.add(testQual);
		ProjectSize testSize = ProjectSize.MEDIUM;

		Project testProj0 = new Project("testProj0", testQualSet, testSize);
		Project testProj1 = new Project("testProj1", testQualSet, testSize);
		Project testProj2 = new Project("testProj2", testQualSet, testSize);
		Project testProj3 = new Project("testProj3", testQualSet, testSize);

		basecaseWorker.addProject(testProj0);
		basecaseWorker.addProject(testProj1);
		basecaseWorker.addProject(testProj2);
		basecaseWorker.addProject(testProj3);

		assert(basecaseWorker.getWorkload() == 8);
	}

	@Test
	public void workerGetWorkloadTest3() {
		Qualification testQual = new Qualification("test");
		Set<Qualification> testQualSet = new HashSet<>();
		testQualSet.add(testQual);
		ProjectSize testSize = ProjectSize.SMALL;

		Project testProj0 = new Project("testProj0", testQualSet, testSize);
		Project testProj1 = new Project("testProj1", testQualSet, testSize);
		Project testProj2 = new Project("testProj2", testQualSet, testSize);

		basecaseWorker.addProject(testProj0);
		basecaseWorker.addProject(testProj1);
		basecaseWorker.addProject(testProj2);

		assert(basecaseWorker.getWorkload() == 3);
	}

	@Test
	public void workerWillOverloadTest0() {
		Qualification testQual = new Qualification("test");
		Set<Qualification> testQualSet = new HashSet<>();
		testQualSet.add(testQual);
		ProjectSize testSize = ProjectSize.SMALL;

		Project testProj0 = new Project("testProj0", testQualSet, testSize);
		Project testProj1 = new Project("testProj1", testQualSet, testSize);
		Project testProj2 = new Project("testProj2", testQualSet, testSize);

		basecaseWorker.addProject(testProj0);
		basecaseWorker.addProject(testProj1);

		assert(!basecaseWorker.willOverload(testProj2));
	}

	@Test(expected = IllegalArgumentException.class) //Maybe FIXED ??
	public void workerWillOverloadTest1() { //Incorrect issue: Maybe double adding testProj2?
		Qualification testQual = new Qualification("test");
		Set<Qualification> testQualSet = new HashSet<>();
		testQualSet.add(testQual);
		ProjectSize testSize = ProjectSize.SMALL;

		Project testProj0 = new Project("testProj0", testQualSet, testSize);
		Project testProj1 = new Project("testProj1", testQualSet, testSize);
		Project testProj2 = new Project("testProj2", testQualSet, testSize);

		basecaseWorker.addProject(testProj0);
		basecaseWorker.addProject(testProj1);
		basecaseWorker.addProject(testProj2);

		basecaseWorker.willOverload(testProj2);
	}

	@Test
	public void workerWillOverloadTest2() {
		Qualification testQual = new Qualification("test");
		Set<Qualification> testQualSet = new HashSet<>();
		testQualSet.add(testQual);
		ProjectSize testSize = ProjectSize.BIG;

		Project testProj0 = new Project("testProj0", testQualSet, testSize);
		Project testProj1 = new Project("testProj1", testQualSet, testSize);
		Project testProj2 = new Project("testProj2", testQualSet, testSize);
		Project testProj3 = new Project("testProj3", testQualSet, testSize);
		Project testProj4 = new Project("testProj4", testQualSet, testSize);

		basecaseWorker.addProject(testProj0);
		basecaseWorker.addProject(testProj1);
		basecaseWorker.addProject(testProj2);
		basecaseWorker.addProject(testProj3);

		assert(basecaseWorker.willOverload(testProj4));
	}

	@Test(expected = IllegalArgumentException.class)
	public void workerWillOverloadTest3() { //FIXED
		Project testProj0 = null;
		basecaseWorker.willOverload(testProj0);
	}

	@Test
	public void workerisAvailableTest0() {
		Qualification testQual = new Qualification("test");
		Set<Qualification> testQualSet = new HashSet<>();
		testQualSet.add(testQual);
		ProjectSize testSize = ProjectSize.BIG;

		Project testProj0 = new Project("testProj0", testQualSet, testSize);
		Project testProj1 = new Project("testProj1", testQualSet, testSize);
		Project testProj2 = new Project("testProj2", testQualSet, testSize);

		basecaseWorker.addProject(testProj0);
		basecaseWorker.addProject(testProj1);
		basecaseWorker.addProject(testProj2);

		assert(basecaseWorker.isAvailable());
	}

	@Test
	public void workerisAvailableTest1() {
		Qualification testQual = new Qualification("test");
		Set<Qualification> testQualSet = new HashSet<>();
		testQualSet.add(testQual);
		ProjectSize testSize = ProjectSize.BIG;

		Project testProj0 = new Project("testProj0", testQualSet, testSize);
		Project testProj1 = new Project("testProj1", testQualSet, testSize);
		Project testProj2 = new Project("testProj2", testQualSet, testSize);
		Project testProj3 = new Project("testProj3", testQualSet, testSize);

		basecaseWorker.addProject(testProj0);
		basecaseWorker.addProject(testProj1);
		basecaseWorker.addProject(testProj2);
		basecaseWorker.addProject(testProj3);

		assert(!basecaseWorker.isAvailable());
	}

	@Test
	public void workerToDTOTest() {
		String name = "Bob";
		Set<Qualification> qualSet = new HashSet<>();
		Qualification testQual = new Qualification("test");
		qualSet.add(testQual);
		ProjectSize testSize = ProjectSize.BIG;
		double salary = 10000.0;
		int workload = basecaseWorker.getWorkload();
		String[] testProjSet = {"testProj0"};
		String[] testQualSet = {"test"};


		WorkerDTO targetWorkerDTO = new WorkerDTO();
		targetWorkerDTO.setName(name);
		targetWorkerDTO.setSalary(salary);
		targetWorkerDTO.setWorkload(workload);
		targetWorkerDTO.setProjects(testProjSet);
		targetWorkerDTO.setQualifications(testQualSet);

		Project testProj0 = new Project("testProj0", qualSet, testSize);
		basecaseWorker.addProject(testProj0);
		WorkerDTO testWorkerDTO = basecaseWorker.toDTO();
		assert(targetWorkerDTO.equals(testWorkerDTO));
	}

}
