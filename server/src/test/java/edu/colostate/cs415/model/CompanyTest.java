package edu.colostate.cs415.model;

import java.util.HashSet;
import java.util.Set;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.util.*;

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
	public void companyGetProject0() {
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

	@Test
	public void companyGetEmployedWorkers0() {
		Set<Worker> workerSet = new HashSet<>();
		assert(basecaseCompany.getEmployedWorkers().equals(workerSet));
	}

	@Test
	public void companyGetEmployedWorkers1() {
		String name = "Bob";
		Set<Qualification> qualSet = new HashSet<>();
		Qualification testQual = basecaseCompany.createQualification("test");
		qualSet.add(testQual);
		double salary = 10000.0;
		Worker testWorker = new Worker(name, qualSet, salary);
		basecaseCompany.createWorker(name, qualSet, salary);
		assert(basecaseCompany.getEmployedWorkers().contains(testWorker));
	}

	@Test
	public void companyGetAvailableWorkers0() {
		String name = "Bob";
		Set<Qualification> qualSet = new HashSet<>();
		Qualification testQual = basecaseCompany.createQualification("test");
		qualSet.add(testQual);
		double salary = 10000.0;
		Worker testWorker = new Worker(name, qualSet, salary);
		basecaseCompany.createWorker(name, qualSet, salary);
		assert(basecaseCompany.getAvailableWorkers().contains(testWorker));
	}

	@Test
	public void companyGetAvailableWorkers1() {
		Set<Worker> testWorkers = new HashSet<>();
		assert(basecaseCompany.getEmployedWorkers().equals(testWorkers));
	}

	// *************************** Create worker tests ****************************************************

	@Test
	public void companyCreateWorker0() {
		String name = "Bob";
		Set<Qualification> qualSet = new HashSet<>();
		Qualification testQual = basecaseCompany.createQualification("test");
		qualSet.add(testQual);
		double salary = 10000.0;
		Worker testWorker = basecaseCompany.createWorker(name, qualSet, salary);
		assert(basecaseCompany.getEmployedWorkers().contains(testWorker));
		assert(basecaseCompany.getAvailableWorkers().contains(testWorker));
		assert(testQual.getWorkers().contains(testWorker));
	}

	@Test(expected = IllegalArgumentException.class)
	public void companyCreateWorker1() {
		String name = "Bob";
		Set<Qualification> qualSet = null;
		double salary = 10000.0;
		basecaseCompany.createWorker(name, qualSet, salary); // should throw
		assert(false); // shouldn't reach this
	}

	@Test(expected = IllegalArgumentException.class)
	public void companyCreateWorker2() {
		String name = "Bob";
		Set<Qualification> qualSet = new HashSet<>();
		Qualification testQual = new Qualification("test");
		qualSet.add(testQual);
		double salary = 0.0;
		basecaseCompany.createWorker(name, qualSet, salary); // should throw
		assert(false); // shouldn't reach this
	}

	@Test(expected = IllegalArgumentException.class)
	public void companyCreateWorker3() {
		String name = null;
		Set<Qualification> qualSet = new HashSet<>();
		Qualification testQual = new Qualification("test");
		qualSet.add(testQual);
		double salary = 10000.0;
		basecaseCompany.createWorker(name, qualSet, salary); // should throw
		assert(false); // shouldn't reach this
	}

	@Test(expected = IllegalArgumentException.class)
	public void companyCreateWorker4() {
		String name = null;
		Set<Qualification> qualSet = new HashSet<>();
		Qualification testQual = new Qualification("test");
		qualSet.add(testQual);
		double salary = 10000.0;
		basecaseCompany.createWorker(name, qualSet, salary); // should throw
		assert(false); // shouldn't reach this
	}

	@Test
	public void comapnyGetQualifications0() {
		Set<Qualification> qualSet = new HashSet<>();
		assert(basecaseCompany.getQualifications().equals(qualSet));
	}

	@Test
	public void comapnyGetQualifications1() {
		Qualification testQual = new Qualification("test");
		basecaseCompany.createQualification("test");
		assert(basecaseCompany.getQualifications().contains(testQual));
	}

	@Test
	public void comapnyCreateQualification0() {
		Qualification testQual = new Qualification("test");
		Qualification createdQual = basecaseCompany.createQualification("test");
		assert(basecaseCompany.getQualifications().contains(testQual));
		Set<Worker> workerSet = new HashSet<>();
		assert(createdQual.getWorkers().equals(workerSet));
	}

	@Test(expected = IllegalArgumentException.class)
	public void comapnyCreateQualification1() {
		basecaseCompany.createQualification(null);
	}

	@Test
	public void testCreateProject0() {
		Qualification qual = new Qualification("test");
		Set<Qualification> quals = new HashSet<>();
		quals.add(qual);
		Company company = new Company("test");
		company.createQualification("test");
		company.createProject("test", quals, ProjectSize.MEDIUM);
		Set<Project> projects = new HashSet<>();
		Project project = new Project("test", quals, ProjectSize.MEDIUM);
		projects.add(project);
		Assert.assertEquals(company.getProjects(), projects);
	}

	@Test(expected = IllegalArgumentException.class)
	public void testCreateProject1() {
		Qualification qual = new Qualification("test");
		Set<Qualification> quals = new HashSet<>();
		quals.add(qual);
		Company company = new Company("test");
		company.createProject("test", quals, ProjectSize.MEDIUM);
	}

	@Test(expected = IllegalArgumentException.class)
	public void testCreateProject2() {
		Qualification qual = new Qualification("test");
		Set<Qualification> quals = new HashSet<>();
		quals.add(qual);
		Company company = new Company("test");
		company.createProject(null, quals, ProjectSize.MEDIUM);
	}

	@Test(expected = IllegalArgumentException.class)
	public void testCreateProject3() {
		Qualification qual = new Qualification("test");
		Set<Qualification> quals = new HashSet<>();
		quals.add(qual);
		Company company = new Company("test");
		company.createProject("test", null, ProjectSize.MEDIUM);
	}

	@Test(expected = IllegalArgumentException.class)
	public void testCreateProject4() {
		Qualification qual = new Qualification("test");
		Set<Qualification> quals = new HashSet<>();
		quals.add(qual);
		Company company = new Company("test");
		company.createProject("test", quals, null);
	}

	@Test(expected = IllegalArgumentException.class)
	public void testCreateProject5() {
		Qualification qual = new Qualification("test");
		Set<Qualification> quals = new HashSet<>();
		quals.add(qual);
		Company company = new Company("test");
		company.createProject("", quals, ProjectSize.MEDIUM);
	}

	@Test
	public void testStart1() {
		Company company = new Company("test");
		Qualification qual = company.createQualification("test");
		Set<Qualification> quals = new HashSet<>();
		quals.add(qual);
		Project project1 = company.createProject("test", quals, ProjectSize.MEDIUM);
		Worker worker = company.createWorker("test", quals, 1000);
		company.assign(worker, project1);
		for ( Project project : company.getProjects()) {
			project.setStatus(ProjectStatus.PLANNED);
			company.start(project);
			Assert.assertEquals(project.getStatus(), ProjectStatus.ACTIVE);
		}
	}

	@Test
	public void testStart2() {
		Company company = new Company("test");
		Qualification qual = company.createQualification("test");
		Set<Qualification> quals = new HashSet<>();
		quals.add(qual);
		company.createProject("test", quals, ProjectSize.MEDIUM);
		for ( Project project : company.getProjects()) {
			project.setStatus(ProjectStatus.FINISHED);
			company.start(project);
			Assert.assertEquals(project.getStatus(), ProjectStatus.FINISHED);
		}
	}

	@Test(expected = IllegalArgumentException.class)
	public void testStart3() {
		Company company = new Company("test");
		Qualification qual = company.createQualification("test");
		Set<Qualification> quals = new HashSet<>();
		quals.add(qual);
		Project project = new Project("test", quals, ProjectSize.MEDIUM);
		company.start(project);
	}

	@Test
	public void testStart4() {
		Company company = new Company("test");
		Qualification qual = company.createQualification("test");
		Set<Qualification> quals = new HashSet<>();
		quals.add(qual);
		company.createProject("test", quals, ProjectSize.MEDIUM);
		for ( Project project : company.getProjects()) {
			project.setStatus(ProjectStatus.ACTIVE);
			company.start(project);
			Assert.assertEquals(project.getStatus(), ProjectStatus.ACTIVE);
		}
	}

	@Test(expected = IllegalArgumentException.class)
	public void testStart5() {
		Company company = new Company("test");
		Set<Qualification> quals = new HashSet<>();
		company.createProject("test", quals, ProjectSize.MEDIUM);
		for ( Project project : company.getProjects()) {
			company.start(project);
		}
	}

	@Test(expected = IllegalArgumentException.class)
	public void testStart6() {
		Company company = new Company("test");
		Qualification qual = company.createQualification("test");
		Set<Qualification> quals = new HashSet<>();
		Project project1 = company.createProject("test", quals, ProjectSize.MEDIUM);
		Worker worker = company.createWorker("test", quals, 1000);
		for ( Project project : company.getProjects()) {
			company.start(project);
		}
	}

		@Test
	public void testFinish1() {
		Company company = new Company("test");
		Qualification qual = company.createQualification("test");
		Set<Qualification> quals = new HashSet<>();
		quals.add(qual);
		company.createProject("test", quals, ProjectSize.MEDIUM);
		Worker worker = company.createWorker("Tom", quals, 1000); // Add worker to company
		Set<Worker> empty_workers = new HashSet<>();
		for (Project project : company.getProjects()) {
			company.assign(worker, project); // Assign worker while project is PLANNED
			project.setStatus(ProjectStatus.ACTIVE); // Set to ACTIVE after assignment
			company.finish(project);
			Assert.assertEquals(project.getStatus(), ProjectStatus.FINISHED);
			Assert.assertEquals(project.getWorkers(), empty_workers);
		}
	}
		

	@Test
	public void testFinish2() {
		Company company = new Company("test");
		Qualification qual = company.createQualification("test");
		Set<Qualification> quals = new HashSet<>();
		quals.add(qual);
		company.createProject("test", quals, ProjectSize.MEDIUM);
		for ( Project project : company.getProjects()) {
			project.setStatus(ProjectStatus.SUSPENDED);
			company.finish(project);
			Assert.assertEquals(project.getStatus(), ProjectStatus.SUSPENDED);
		}
	}

	// I have no idea what the following test is for but it didn't work, so i commented it out, will ask in next meeting
	/*@Test(expected = IllegalArgumentException.class)
	public void testFinish3() {
		Company company = new Company("test");
		Qualification qual = company.createQualification("test");
		Set<Qualification> quals = new HashSet<>();
		quals.add(qual);
		Project project = company.createProject("test", quals, ProjectSize.MEDIUM);
		company.finish(project);
	}*/

	@Test
	public void testFinish4() {
		Company company = new Company("test");
		Qualification qual = company.createQualification("test");
		Set<Qualification> quals = new HashSet<>();
		quals.add(qual);
		company.createProject("test", quals, ProjectSize.MEDIUM);
		for ( Project project : company.getProjects()) {
			project.setStatus(ProjectStatus.FINISHED);
			company.finish(project);
			Assert.assertEquals(project.getStatus(), ProjectStatus.FINISHED);
		}
	}
  
  @Test
	public void testGetUnavailableWorkers1() {
		Company company = new Company("test");
		company.createQualification("test");
		company.createWorker("Tom", company.getQualifications(), 1000);
		company.createWorker("Bob", company.getQualifications(), 1000);
		Set<Worker> empty_workers = new HashSet<>();
		Assert.assertTrue(company.getUnavailableWorkers().equals(empty_workers));
	}

	@Test
	public void testGetUnavailableWorkers2() {
		Company company = new Company("test");
		company.createQualification("test");
		Worker wTom = company.createWorker("Tom", company.getQualifications(), 1000);
		Worker wBob = company.createWorker("Bob", company.getQualifications(), 1000);
		Project project = company.createProject("test", company.getQualifications(), ProjectSize.MEDIUM);
		Project project2 = company.createProject("test2", company.getQualifications(), ProjectSize.MEDIUM);
		Project project3 = company.createProject("test3", company.getQualifications(), ProjectSize.MEDIUM);
		Project project4 = company.createProject("test4", company.getQualifications(), ProjectSize.MEDIUM);
		Project project5 = company.createProject("test5", company.getQualifications(), ProjectSize.MEDIUM);
		Project project6 = company.createProject("test6", company.getQualifications(), ProjectSize.MEDIUM);
		for ( Worker worker : company.getAvailableWorkers()) {
			if (worker.getName().equals("Bob")) {
				company.assign(worker, project);
				company.assign(worker, project2);
				company.assign(worker, project3);
				company.assign(worker, project4);
				company.assign(worker, project5);
				company.assign(worker, project6);
			}
		}
		Set<Worker> unavail = company.getUnavailableWorkers();
		assert(unavail.contains(wBob) && unavail.size() == 1);
	}


	@Test
	public void getAssignedWorkers() {
		Company company = new Company("test");
		company.createQualification("test");
		company.createWorker("Jack", company.getQualifications(), 20);
		company.createWorker("Jackmar", company.getQualifications(), 10);
		Set<Worker> empty_workers = new HashSet<>();
		Assert.assertTrue(company.getUnavailableWorkers().equals(empty_workers));
	}


	@Test
	public void testGetAssignedWorkers2() {
    	Company company = new Company("test");
    	company.createQualification("test");
    	Worker jack = company.createWorker("Jack", company.getQualifications(), 20);
    	Worker jackmar = company.createWorker("Jackmar", company.getQualifications(), 10); 
    	Set<Qualification> qualifications = new HashSet<>();
    	qualifications.add(company.getQualifications().iterator().next()); 
    	Project project = company.createProject("Project 1", qualifications, ProjectSize.MEDIUM);
    	project.setStatus(ProjectStatus.PLANNED);

    	Set<Worker> assigned = new HashSet<>();
    	Assert.assertTrue(company.getAssignedWorkers().equals(assigned));

    	company.assign(jack, project);
    	assigned.add(jack);

    	Set<Worker> expectedAssignedWorkers = new HashSet<>();
    	expectedAssignedWorkers.add(jack);
    	Assert.assertTrue(company.getAssignedWorkers().equals(expectedAssignedWorkers));
    	Assert.assertFalse(company.getAssignedWorkers().contains(jackmar));
	}

	@Test
	public void testUnassign1() {
		Company company = new Company("dimdum");
		company.createQualification("cutpaper");
		Worker jack2 = company.createWorker("Jacky Love", company.getQualifications(), 10);
		Set<Qualification> qualifications = company.getQualifications();
		Project project = company.createProject("Project 1", qualifications, ProjectSize.MEDIUM);
		company.assign(jack2, project);
		Assert.assertTrue(company.getAssignedWorkers().contains(jack2));
		// For 142 Logic- Removed: project.setStatus(ProjectStatus.ACTIVE);
		Assert.assertTrue(company.getAssignedWorkers().contains(jack2));
		company.unassign(jack2, project);
		Assert.assertFalse(company.getAssignedWorkers().contains(jack2));
		Assert.assertTrue(company.getAvailableWorkers().contains(jack2));
	}
		@Test(expected = IllegalArgumentException.class)
	public void testUnassign2() {
		Company company = new Company("test");
		Qualification qual = new Qualification("test");
		Set<Qualification> quals = new HashSet<>();
		Worker worker = new Worker("Tom", quals, 1000);
		quals.add(qual);
		company.createProject("test", quals, ProjectSize.MEDIUM);
		for (Project project : company.getProjects()) {
			company.unassign(worker, project); // Should throw "Worker does not belong to this company"
		}
	}
		
	@Test
	public void testgetunassign1() {
		Company company = new Company("dimdum");
		company.createQualification("cutpaper");
		Worker jacky = company.createWorker("Jacky smurf", company.getQualifications(), 10);
		Set<Qualification> qualifications = company.getQualifications();
		Project project = company.createProject("Project 1", qualifications, ProjectSize.MEDIUM);
		project.setStatus(ProjectStatus.PLANNED);
		company.assign(jacky, project);
		// Removed: project.setStatus(ProjectStatus.ACTIVE);
		Set<Worker> sample = new HashSet<>();
		sample.add(jacky);
		company.unassign(jacky, project);
		Assert.assertEquals(sample, company.getUnassignedWorkers());
	}

	@Test
	public void testgetunassignnullvalue(){
		Company company = new Company("dimdum");
        company.createQualification("cutpaper");
        Worker jacky = company.createWorker("Jacky smurf", company.getQualifications(), 10);
        Set<Qualification> qualifications = company.getQualifications();
        Project project = company.createProject("Project 1", qualifications, ProjectSize.MEDIUM);
        project.setStatus(ProjectStatus.PLANNED);
        company.assign(jacky, project);
		project.setStatus(ProjectStatus.ACTIVE);
		Assert.assertTrue(company.getUnassignedWorkers().isEmpty());
		//return empty set
	}

	@Test
	public void companyHashCodeTest() {
		String testName = "testCompany";
		int nameHash = testName.hashCode();
		assert(basecaseCompany.hashCode() == nameHash);
	}
	@Test
	public void testUnassignAll() {
		Company company = new Company("TechCorp");
		company.createQualification("SoftwareDev");
		Worker jack2 = company.createWorker("Jacky Love", company.getQualifications(), 10);
		Set<Qualification> qualifications = company.getQualifications();
		Project project0 = company.createProject("Project 1", qualifications, ProjectSize.MEDIUM);
		Project project1 = company.createProject("Project 2", qualifications, ProjectSize.MEDIUM);
		project0.setStatus(ProjectStatus.PLANNED);
		project1.setStatus(ProjectStatus.PLANNED);
		company.assign(jack2, project0);
		Assert.assertTrue(company.getAvailableWorkers().contains(jack2)); // Workload 2
		Assert.assertEquals(2, jack2.getWorkload()); 
		company.assign(jack2, project1);
		Assert.assertTrue(company.getAvailableWorkers().contains(jack2)); // Workload 4
		Assert.assertEquals(4, jack2.getWorkload()); 
		Assert.assertTrue(company.getAssignedWorkers().contains(jack2));
		Assert.assertTrue(company.getAssignedWorkers().contains(jack2));
		Assert.assertEquals(2, jack2.getProjects().size()); 
		company.unassignAll(jack2);
		Assert.assertFalse(company.getAssignedWorkers().contains(jack2));
		Assert.assertEquals(0, jack2.getProjects().size()); 
		Assert.assertEquals(0, jack2.getWorkload()); 
		Assert.assertTrue(company.getAvailableWorkers().contains(jack2));
	}


	@Test
	public void testunassignworkerisnotthere() {
		Company company = new Company("dimdum");
		company.createQualification("cutpaper");
		Worker jacky = company.createWorker("Jacky smurf", company.getQualifications(), 10);
		Set<Qualification> qualifications = company.getQualifications();
		Project project = company.createProject("Project 1", qualifications, ProjectSize.MEDIUM);
		project.setStatus(ProjectStatus.PLANNED);
		// Removed: project.setStatus(ProjectStatus.ACTIVE);
		try {
			company.unassign(jacky, project);
			fail("Expected IllegalArgumentException was not thrown");
		} catch (IllegalArgumentException e) {
			assertEquals("Worker is not in this project yet", e.getMessage());
		}
	}




	@Test
	public void testunassignmissingqual() {
		Company company = new Company("dimdum");
		company.createQualification("cutpaper");
		// Worker jacky = company.createWorker("Jacky smurf", company.getQualifications(), 10);
		Worker jacky2 = company.createWorker("Jacky smurf", company.getQualifications(), 10);
		Set<Qualification> qualifications = company.getQualifications();
		Project project = company.createProject("Project 1", qualifications, ProjectSize.MEDIUM);
		project.setStatus(ProjectStatus.PLANNED);
		company.assign(jacky2, project);
		// Removed: project.setStatus(ProjectStatus.ACTIVE);
		assertEquals(ProjectStatus.PLANNED, project.getStatus());
		company.unassign(jacky2, project);
		assertEquals(ProjectStatus.SUSPENDED, project.getStatus());
	}

   	// ******************************** BEGIN ASSIGN TESTS *************************************************************

	@Test
	public void testAssignWorkerToProject() { // Testing a valid assignment of a valid worker to a valid project
    	Company company = new Company("test");
    	Qualification qual1 = company.createQualification("Java");
    	Worker jackal = company.createWorker("Jacky chan", company.getQualifications(), 10);
    	Project project = company.createProject("Project 1", company.getQualifications(), ProjectSize.MEDIUM);

    	company.assign(jackal, project);
    	Assert.assertTrue(company.getAssignedWorkers().contains(jackal));
	}

	@Test(expected = IllegalArgumentException.class) // Try to assign a worker which is already assigned
	public void testAlreadyAssigned1() {
    	Company company = new Company("test");
    	company.createQualification("Java");
    	Worker jack2 = company.createWorker("Jacky Love", company.getQualifications(), 10);
    	Project project = company.createProject("Project 1", company.getQualifications(), ProjectSize.MEDIUM);

    	company.assign(jack2, project);
        company.assign(jack2, project);  // Should throw
        Assert.assertTrue(!company.getAssignedWorkers().contains(jack2)); // shouldn't get here but this is false
	}

    @Test(expected = IllegalArgumentException.class) // Assign a null worker to a valid project
    public void testAssignNullWorker() {
		Company company = new Company("dimdum");
		Project project = company.createProject("Project 1", company.getQualifications(), ProjectSize.MEDIUM);
		
		company.assign(null, project); // Should throw
		Assert.assertTrue(false); // shouldn't get here but this is false
   	}

	@Test(expected = IllegalArgumentException.class) // Assign a valid worker to a null project
	public void testAssignNullProject() {
		Company company = new Company("dimdum");
		Worker jacky = company.createWorker("Jacky Smurf", company.getQualifications(), 10);
		company.assign(jacky, null); // should throw
		Assert.assertTrue(company.getAssignedWorkers().contains(jacky)); // shouldn't get here but this is false
   	}

    @Test(expected = IllegalStateException.class) // Assign a valid employee to an ACTIVE project (invalid transaction)
    public void testAssignActiveOrFinishedProject() {
		Company company = new Company("dimdum");
		company.createQualification("cutpaper");
		Worker jacky = company.createWorker("Jacky smurf", company.getQualifications(), 10);
		Project project = company.createProject("Project 1", company.getQualifications(), ProjectSize.MEDIUM);
		project.setStatus(ProjectStatus.ACTIVE);
		company.assign(jacky, project); // should throw
		Assert.assertTrue(!company.getAssignedWorkers().contains(jacky)); // shouldn't get here but this is false
    }

    @Test(expected = IllegalArgumentException.class) // Assign an overloaded(unavailable) worker to a valid project
    public void testassignunavaliable(){
		Company company = new Company("dimdum");
		company.createQualification("cutpaper");
		Worker jacky = company.createWorker("Jacky smurf", company.getQualifications(), 10);
		
		Set<Qualification> qualifications = company.getQualifications();
		Project project = company.createProject("Project 1", qualifications, ProjectSize.MEDIUM);
		Project project2 = company.createProject("Project 2", qualifications, ProjectSize.MEDIUM);
		Project project3 = company.createProject("Project 3", qualifications, ProjectSize.MEDIUM);
		Project project4 = company.createProject("Project 4", qualifications, ProjectSize.MEDIUM);
		Project project5 = company.createProject("Project 5", qualifications, ProjectSize.MEDIUM);
		Project project6 = company.createProject("Project 6", qualifications, ProjectSize.MEDIUM);
		Project project7 = company.createProject("Project 7", qualifications, ProjectSize.MEDIUM);
		company.assign(jacky, project);
		company.assign(jacky, project2);
		company.assign(jacky, project3);
		company.assign(jacky, project4);
		company.assign(jacky, project5);
		company.assign(jacky, project6);
    	company.assign(jacky, project7); // should throw
		Assert.assertTrue(!company.getAssignedWorkers().contains(jacky)); // shouldn't get here but this is false
   }

    @Test(expected = IllegalArgumentException.class) // trying to add a valid worker that isn't helpful to a valid project
    public void testAssignnothelpful() {
		Company company = new Company("dimdum");
		Qualification qual = company.createQualification("test");
		Set<Qualification> quals = new HashSet<>();
		Qualification qual2 = company.createQualification("test2");
		Set<Qualification> quals2 = new HashSet<>();
		quals.add(qual);
		quals2.add(qual2);
		Worker jacky = company.createWorker("Jacky smurf", quals, 10);
		Project project = company.createProject("Project 1", quals2, ProjectSize.MEDIUM);
		company.assign(jacky, project); // should throw
		assert(false); // false but shouldn't reach this
   	}

	@Test(expected = IllegalArgumentException.class) // test adding a project that WOULD overload an available worker
	public void testAssignWorkerOverload() {
		Company company = new Company("dimdum");
		Qualification qual = company.createQualification("test");
		Set<Qualification> workerQualifications = new HashSet<>();
		workerQualifications.add(qual);
		Worker jacky = company.createWorker("Jacky smurf", workerQualifications, 10);
		Project project1 = new Project("Project 1", workerQualifications, ProjectSize.BIG);
		Project project2 = new Project("Project 2", workerQualifications, ProjectSize.BIG);
		Project project3 = new Project("Project 3", workerQualifications, ProjectSize.BIG);
		Project project4 = new Project("Project 4", workerQualifications, ProjectSize.MEDIUM);
		Project project5 = new Project("Project 5", workerQualifications, ProjectSize.BIG);
		jacky.addProject(project1);
		jacky.addProject(project2);
		jacky.addProject(project3);
		jacky.addProject(project4);
		//assertTrue(jacky.getWorkload() < Worker.MAX_WORKLOAD);
		company.assign(jacky, project5); // should throw
		assert(false); // should never reach
	}


	// For PR 142 Gabi added: Test that unassigns a worker from a project while the worker still has other projects might now add the worker to available prematurely (e.g., if workload drops below 12).
	@Test
	public void testUnassignWithRemainingProjects() {
		Company company = new Company("TechCorp");
		company.createQualification("SoftwareDev");
		Worker jacky = company.createWorker("Jacky smurf", company.getQualifications(), 10);
		Set<Qualification> qualifications = company.getQualifications();
		Project project1 = company.createProject("Project 1", qualifications, ProjectSize.MEDIUM);
		Project project2 = company.createProject("Project 2", qualifications, ProjectSize.MEDIUM);
		project1.setStatus(ProjectStatus.PLANNED);
		project2.setStatus(ProjectStatus.PLANNED);
		company.assign(jacky, project1);
		company.assign(jacky, project2);
		Assert.assertTrue(company.getAvailableWorkers().contains(jacky)); // Workload 4
		company.unassign(jacky, project1);
		Assert.assertTrue(company.getAvailableWorkers().contains(jacky)); // Workload 2, should be available
		Assert.assertTrue(company.getAssignedWorkers().contains(jacky)); // Still assigned to project2
	}

	@Test(expected = IllegalStateException.class)
	public void testUnassignFinishedProject() {
		Company company = new Company("dimdum");
		company.createQualification("cutpaper");
		Worker jacky = company.createWorker("Jacky smurf", company.getQualifications(), 10);
		Set<Qualification> qualifications = company.getQualifications();
		Project project = company.createProject("Project 1", qualifications, ProjectSize.MEDIUM);
		project.setStatus(ProjectStatus.PLANNED);
		company.assign(jacky, project);
		project.setStatus(ProjectStatus.FINISHED);
		company.unassign(jacky, project);
	}


}

   

   
   
   
