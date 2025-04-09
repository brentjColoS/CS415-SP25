package edu.colostate.cs415.model;

import org.junit.*;
import java.util.*;
import java.util.Set;
import java.util.HashSet;
import edu.colostate.cs415.dto.ProjectDTO;

public class ProjectTest {
	
	private Project basecaseProject;

	@Before
	public void init(){
		String name = "UNSC";
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		qualifications.add(new Qualification("Chiseled"));
		qualifications.add(new Qualification("Handsome")); //Random Quals
		basecaseProject = new Project(name, qualifications, size); //Constructor
	}
	
	//############################### Constructor Tests ###############################
	@Test // Valid name, valid non-empty qualifications, any valid size enum
	public void ProjectConstructorTestBase() {
		String name = "UNSC";
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		qualifications.add(new Qualification("Chiseled"));
		qualifications.add(new Qualification("Handsome")); //Random Quals
		Project projectConstructorProject = new Project(name, qualifications, size); //Construct test Project
		assert(basecaseProject.equals(projectConstructorProject));
	}
	
	@Test(expected = IllegalArgumentException.class) // Name is null, rest is valid
	public void ProjectConstructorTest2() {
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		qualifications.add(new Qualification("Chiseled"));
		qualifications.add(new Qualification("Handsome")); //Random Quals
		Project projectConstructorProject = new Project(null, qualifications, size); //Construct test Project
		assert(!basecaseProject.equals(projectConstructorProject));
	}

	@Test(expected = IllegalArgumentException.class) // Name is empty string, rest is valid
	public void ProjectConstructorTest3() {
		String name = "";
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		qualifications.add(new Qualification("Chiseled"));
		qualifications.add(new Qualification("Handsome")); //Random Quals
		Project projectConstructorProject = new Project(name, qualifications, size); //Construct test Project
		assert(!basecaseProject.equals(projectConstructorProject));
	}

	@Test(expected = IllegalArgumentException.class) // Valid name, empty qualifications, any valid size enum
	public void ProjectConstructorTest4() {
		String name = "UNSC";
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		Project projectConstructorProject = new Project(name, qualifications, size); //Construct test Project, should throw
		assert(basecaseProject.equals(projectConstructorProject)); // Shouldn't reach
	}

	@Test(expected = IllegalArgumentException.class) // Quals are null, rest is valid
	public void ProjectConstructorTest5() {
		String name = "UNSC";
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Project projectConstructorProject = new Project(name, null, size); //Construct test Project
		assert(!basecaseProject.equals(projectConstructorProject));
	}

	@Test(expected = IllegalArgumentException.class) // Valid name, valid qualifications, invalid size
	public void ProjectConstructorTest6() {
		String name = "UNSC";
		Set<Qualification> qualifications = new HashSet<>();
		qualifications.add(new Qualification("Chiseled"));
		qualifications.add(new Qualification("Handsome")); //Random Quals
		Project projectConstructorProject = new Project(name, qualifications, null); //Construct test Project
		assert(!basecaseProject.equals(projectConstructorProject));
	}

	@Test(expected = IllegalArgumentException.class) // Name is blank space, rest is valid
	public void ProjectConstructorTest7() {
		String name = "     ";
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		qualifications.add(new Qualification("Chiseled"));
		qualifications.add(new Qualification("Handsome")); //Random Quals
		Project projectConstructorProject = new Project(name, qualifications, size); //Construct test Project
		assert(!basecaseProject.equals(projectConstructorProject));
	}

	@Test(expected = IllegalArgumentException.class) // Size is null, rest is valid
	public void ProjectConstructorTest8() {
		String name = "UNSC";
		Set<Qualification> qualifications = new HashSet<>();
		qualifications.add(new Qualification("Chiseled"));
		qualifications.add(new Qualification("Handsome")); //Random Quals
		Project projectConstructorProject = new Project(name, qualifications, null); //Construct test Project
		assert(!basecaseProject.equals(projectConstructorProject));
	}

	@Test(expected = IllegalArgumentException.class) // Quals contain null, rest is valid
	public void ProjectConstructorTest9() {
		String name = "UNSC";
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		qualifications.add(null);
		Project projectConstructorProject = new Project(name, qualifications, size); //Construct test Project
		assert(!basecaseProject.equals(projectConstructorProject));
	}
	
	//############################### .equals() Tests ###############################
	@Test // Valid instance of project with a name compared to an identical name
	public void ProjectEqualsTestBase() {
		String name = "UNSC";
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		qualifications.add(new Qualification("Chiseled"));
		qualifications.add(new Qualification("Handsome")); //Random Quals
		Project equalsbasecaseTestProject = new Project(name, qualifications, size); //Construct test Project
		assert(basecaseProject.equals(equalsbasecaseTestProject));
	}
	
	@Test // Valid instance of project with a name compared to null
	public void ProjectEqualsTest2() {
		assert(!basecaseProject.equals(null)); // False
	}
	
	@Test // Compare Project to an int
	public void ProjectEqualsTest3() {
		int testName = 343;
		assert(!basecaseProject.equals(testName)); // False
	}

	@Test(expected = IllegalArgumentException.class) // Comparing valid project name
	public void ProjectEqualsTest4() {
		String name = null; // This should throw an exception and conclude the test
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		qualifications.add(new Qualification("Chiseled"));
		qualifications.add(new Qualification("Handsome")); //Random Quals
		Project equalsbasecaseTestProject = new Project(name, qualifications, size); //Construct test Project of different name
		assert(!basecaseProject.equals(equalsbasecaseTestProject)); // Should catch the exception before it reaches here
	}

	@Test // Valid project with a name compared to a different name
	public void ProjectEqualsTest5() {
		String name = "NotUNSC";
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		qualifications.add(new Qualification("Chiseled"));
		qualifications.add(new Qualification("Handsome")); //Random Quals
		Project equalsbasecaseTestProject = new Project(name, qualifications, size); //Construct test Project of different name
		assert(!basecaseProject.equals(equalsbasecaseTestProject)); // False
	}
	
	//############################### hashCode() Tests ###############################
	@Test
	public void ProjectHashcodeTestBase() {
		String testName = "UNSC";
		assert(basecaseProject.hashCode() == 2609833);
	}

	@Test
	public void ProjectHashcodeTest2() {
		String testName = "United Nations Space Command";
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		qualifications.add(new Qualification("Chiseled"));
		qualifications.add(new Qualification("Handsome")); //Random Quals
		Project hashbasecaseTestProject = new Project(testName, qualifications, size);
		assert(hashbasecaseTestProject.hashCode() == 248682400);
	}

	@Test
	public void ProjectHashcodeTest3() {
		String testName = "&unsc!";
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		qualifications.add(new Qualification("Chiseled"));
		qualifications.add(new Qualification("Handsome")); //Random Quals
		Project hashbasecaseTestProject = new Project(testName, qualifications, size);
		assert(hashbasecaseTestProject.hashCode() == 1199350322);
	}
	
	//############################### toString() Tests ###############################
	@Test // Base Case, Short alphanumeric name, 7 workers, PLANNED status
	public void ProjectToStringTestBase() {
		String pName = "UNSC";
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		qualifications.add(new Qualification("Chiseled"));
		qualifications.add(new Qualification("Handsome")); //Random Quals
		Project tostringTestProject = new Project(pName, qualifications, size);

		for (int i = 1; i <= 7; i++) { // Create a number of diverse workers to populate the project for this test
			Set<Qualification> qualSet = new HashSet<>();
			Qualification testQual = new Qualification("test" + i);
			qualSet.add(testQual);
			double salary = 10000.0 + (i * 1000);
			Worker worker = new Worker("Worker" + i, qualSet, salary);
			tostringTestProject.addWorker(worker);
		}

		assert(tostringTestProject.toString().equals("UNSC:7:PLANNED")); //Should be True
	}

	@Test // Long alphanumeric name, 0 workers, SUSPENDED status
	public void ProjectToStringTest2() {
		String pName = "United Nations Space Command";
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		qualifications.add(new Qualification("Chiseled"));
		qualifications.add(new Qualification("Handsome")); //Random Quals
		Project tostringTestProject = new Project(pName, qualifications, size);

		tostringTestProject.setStatus(ProjectStatus.SUSPENDED);

		assert(tostringTestProject.toString().equals("United Nations Space Command:0:SUSPENDED")); //Should be True
	}

	@Test // Name with spaces, 35 workers, ACTIVE status
	public void ProjectToStringTest3() {
		String pName = "U N S C";
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		qualifications.add(new Qualification("Chiseled"));
		qualifications.add(new Qualification("Handsome")); //Random Quals
		Project tostringTestProject = new Project(pName, qualifications, size);

		for (int i = 1; i <= 35; i++) { // Create a number of diverse workers to populate the project for this test
			Set<Qualification> qualSet = new HashSet<>();
			Qualification testQual = new Qualification("test" + i);
			qualSet.add(testQual);
			double salary = 10000.0 + (i * 1000);
			Worker worker = new Worker("Worker" + i, qualSet, salary);
			tostringTestProject.addWorker(worker);
		}

		tostringTestProject.setStatus(ProjectStatus.ACTIVE);

		assert(tostringTestProject.toString().equals("U N S C:35:ACTIVE")); //Should be True
	}

	@Test // Short name with special characters, 0 workers, FINISHED status
	public void ProjectToStringTest4() {
		String pName = "UNSC!";
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		qualifications.add(new Qualification("Chiseled"));
		qualifications.add(new Qualification("Handsome")); //Random Quals
		Project tostringTestProject = new Project(pName, qualifications, size);

		tostringTestProject.setStatus(ProjectStatus.FINISHED);

		assert(tostringTestProject.toString().equals("UNSC!:0:FINISHED")); //Should be True
	}

	//############################### getName() Tests ###############################
	@Test // Short, Alphanumeric, All Uppercase
	public void getNameTestBase() {
		Assert.assertEquals("UNSC", basecaseProject.getName());
	}

	@Test // Long, Alphanumeric, All lowercase, Has Spaces
	public void getNameTest2() {
		String pName = "united nations space command";
		ProjectSize size = ProjectSize.SMALL; //SMALL
		Set<Qualification> qualifications = new HashSet<>();
		qualifications.add(new Qualification("Chiseled"));
		qualifications.add(new Qualification("Handsome")); //Random Quals
		Project getNameTestProject = new Project(pName, qualifications, size);
		Assert.assertEquals("united nations space command", getNameTestProject.getName());
	}

	@Test // Short, Has Symbols, Mixed Cases
	public void getNameTest3() {
		String pName = "UnSc!!";
		ProjectSize size = ProjectSize.SMALL; //SMALL
		Set<Qualification> qualifications = new HashSet<>();
		qualifications.add(new Qualification("Chiseled"));
		qualifications.add(new Qualification("Handsome")); //Random Quals
		Project getNameTestProject = new Project(pName, qualifications, size);
		Assert.assertEquals("UnSc!!", getNameTestProject.getName());
	}



	//############################### getSize() Tests ###############################
	@Test // MEDIUM
	public void getSizeTest() {
		assert(ProjectSize.MEDIUM == basecaseProject.getSize());
	}

	@Test // SMALL
	public void getSizeTest2() {
		String pName = "UNSC";
		ProjectSize size = ProjectSize.SMALL; //SMALL
		Set<Qualification> qualifications = new HashSet<>();
		qualifications.add(new Qualification("Chiseled"));
		qualifications.add(new Qualification("Handsome")); //Random Quals
		Project getSizeTestProject = new Project(pName, qualifications, size);
		assert(ProjectSize.SMALL == getSizeTestProject.getSize());
	}

	@Test // BIG
	public void getSizeTest3() {
		String pName = "UNSC";
		ProjectSize size = ProjectSize.BIG; //BIG
		Set<Qualification> qualifications = new HashSet<>();
		qualifications.add(new Qualification("Chiseled"));
		qualifications.add(new Qualification("Handsome")); //Random Quals
		Project getSizeTestProject = new Project(pName, qualifications, size);
		assert(ProjectSize.BIG == getSizeTestProject.getSize());
	}

	//############################### getStatus() and setStatus() Tests ###############################
	@Test
	public void getStatusTestBase() {
		assert(ProjectStatus.PLANNED == basecaseProject.getStatus());
	}

	@Test // Base case: PLANNED --> ACTIVE
	public void setStatusTestBase() {
		basecaseProject.setStatus(ProjectStatus.ACTIVE);
		assert(ProjectStatus.ACTIVE == basecaseProject.getStatus());
	}

	@Test // ACTIVE --> SUSPENDED
	public void setStatusTest2() {
		basecaseProject.setStatus(ProjectStatus.SUSPENDED);
		assert(ProjectStatus.SUSPENDED == basecaseProject.getStatus());
	}

	@Test // SUSPENDED --> ACTIVE
	public void setStatusTest3() {
		basecaseProject.setStatus(ProjectStatus.ACTIVE);
		assert(ProjectStatus.ACTIVE == basecaseProject.getStatus());
	}

	@Test // ACTIVE --> FINISHED
	public void setStatusTest4() {
		basecaseProject.setStatus(ProjectStatus.FINISHED);
		assert(ProjectStatus.FINISHED == basecaseProject.getStatus());
	}

	@Test // FINISHED --> ACTIVE
	public void setStatusTest5() {
		basecaseProject.setStatus(ProjectStatus.ACTIVE);
		assert(ProjectStatus.ACTIVE == basecaseProject.getStatus());
	}

	@Test // ACTIVE --> ACTIVE (no change expected)
	public void setStatusTest6() {
		basecaseProject.setStatus(ProjectStatus.ACTIVE);
		assert(ProjectStatus.ACTIVE == basecaseProject.getStatus());
	}

	@Test(expected = IllegalArgumentException.class) // Setting Status to null
	public void setStatusTest7() {
		String pName = "UNSC";
		ProjectSize size = ProjectSize.BIG; //BIG
		Set<Qualification> qualifications = new HashSet<>();
		qualifications.add(new Qualification("Chiseled"));
		qualifications.add(new Qualification("Handsome")); //Random Quals
		Project setStatusTestProject = new Project(pName, qualifications, size);
		setStatusTestProject.setStatus(null); // should throw
		assert(null == setStatusTestProject.getStatus()); // won't reach
	}

	//############################### addWorker() Tests ###############################
	@Test // It is up to the caller to determine whether this worker can be added to the project
	public void addWorkerTest() {
		Set<Qualification> qualSet = new HashSet<>();
		Qualification testQual = new Qualification("test");
		qualSet.add(testQual);
		double salary = 10000.0;
		Worker worker1 = new Worker("Sacha", qualSet, salary);

		basecaseProject.addWorker(worker1);
		assert(basecaseProject.getWorkers().size()==1);
	} // Adds 1 worker then...

	@Test(expected = IllegalArgumentException.class) // Added robustness to the tests tho I don't think it should be necessary
	public void addWorkerTest2() { // Adding null worker to valid project
		basecaseProject.addWorker(null); // Should throw
		assert(basecaseProject.getWorkers().size()==1); // won't reach
	}

	//############################### removeWorker() Tests ###############################
	@Test // It is up to the caller to determine whether this worker can be removed from the project
	public void removeWorkerTest() {
		Set<Qualification> qualSet = new HashSet<>();
		Qualification testQual = new Qualification("test");
		qualSet.add(testQual);
		double salary = 10000.0;
		Worker worker1 = new Worker("Sacha", qualSet, salary);

		basecaseProject.addWorker(worker1);
		basecaseProject.removeWorker(worker1);
		assert(basecaseProject.getWorkers().size()==0);
	} // ...removes the only worker.

	@Test(expected = IllegalArgumentException.class) // Added robustness to the tests tho I don't think it should be necessary
	public void removeWorkerTest2() { // Removing a null worker from a valid project
		basecaseProject.removeWorker(null); // should throw
		assert(basecaseProject.getWorkers().size()==0); // shouldn't reach
	}

	//############################### getWorkers() Tests ###############################
	@Test // 5 workers, all unique
	public void getWorkersTestBase() {
		String pName = "UNSC";
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		qualifications.add(new Qualification("test1"));
		qualifications.add(new Qualification("test2")); //Random Quals
		qualifications.add(new Qualification("test3"));
		qualifications.add(new Qualification("test4")); //Random Quals
		qualifications.add(new Qualification("test5"));
		Project getWorkersTestProject = new Project(pName, qualifications, size);

		Set<Worker> testWorkers = new HashSet<>();
		for (int i = 1; i <= 5; i++) { // Create a number of diverse workers to populate the project for this test
			Set<Qualification> qualSet = new HashSet<>();
			Qualification testQual = new Qualification("test" + i);
			qualSet.add(testQual);
			double salary = 10000.0 + (i * 1000);
			Worker worker = new Worker("Worker" + i, qualSet, salary);
			getWorkersTestProject.addWorker(worker);
			testWorkers.add(worker);
		}
		assert(testWorkers.equals(getWorkersTestProject.getWorkers()));
	}

	@Test // 1 worker
	public void getWorkersTest2() {
		String pName = "UNSC";
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		qualifications.add(new Qualification("test"));
		Project getWorkersTestProject = new Project(pName, qualifications, size);

		Set<Worker> testWorkers = new HashSet<>();
		Set<Qualification> qualSet = new HashSet<>();
		Qualification testQual = new Qualification("test");
		qualSet.add(testQual);
		double salary = 10000.0;
		Worker worker = new Worker("Worker", qualSet, salary);
		getWorkersTestProject.addWorker(worker);
		testWorkers.add(worker);

		assert(testWorkers.equals(getWorkersTestProject.getWorkers()));
	}

	@Test // 0 workers, empty set
	public void getWorkersTest3() {
		String pName = "UNSC";
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		qualifications.add(new Qualification("Chiseled"));
		qualifications.add(new Qualification("Handsome")); //Random Quals
		Project getWorkersTestProject = new Project(pName, qualifications, size);

		Set<Worker> testWorkers = new HashSet<>();
		assert(testWorkers.equals(getWorkersTestProject.getWorkers()));
	}

	@Test // 5 workers, all identical qualifications
	public void getWorkersTest4() {
		String pName = "UNSC";
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		qualifications.add(new Qualification("test"));
		Project getWorkersTestProject = new Project(pName, qualifications, size);

		Set<Worker> testWorkers = new HashSet<>();
		for (int i = 1; i <= 5; i++) { // Create a number of diverse workers to populate the project for this test
			Set<Qualification> qualSet = new HashSet<>();
			Qualification testQual = new Qualification("test");
			qualSet.add(testQual);
			double salary = 10000.0;
			Worker worker = new Worker("Worker" + i, qualSet, salary);
			getWorkersTestProject.addWorker(worker);
			testWorkers.add(worker);
		}
		assert(testWorkers.equals(getWorkersTestProject.getWorkers()));
	}

	//############################### removeAllWorkers() Tests ###############################
	@Test // It is up to the caller to determine whether this can occur
	public void removeAllWorkersTest() {
		Set<Qualification> qualSet = new HashSet<>();
		Qualification testQual = new Qualification("test");
		qualSet.add(testQual);
		double salary = 10000.0;
		Worker worker1 = new Worker("Sacha", qualSet, salary);
		basecaseProject.addWorker(worker1);
		Worker worker2 = new Worker("Rose", qualSet, salary*2);
		basecaseProject.addWorker(worker2);

		basecaseProject.removeAllWorkers();
		assert(basecaseProject.getWorkers().size()==0);
	} // Adds 2 workers then removes all workers

	//############################### getRequiredQualifications() Tests ###############################
	@Test // Base case has 2 quals, "chiseled" and "handsome"
	public void getRequiredQualificationsTestBase() {
		Qualification testC = new Qualification("Chiseled");
		Qualification testH = new Qualification("Handsome");
		Set<Qualification> testQuals = basecaseProject.getRequiredQualifications();
		assert(testQuals.size() == 2 && testQuals.contains(testC) && testQuals.contains(testH));
	}

	@Test(expected = IllegalArgumentException.class) // 0 qual, empty set
	public void getRequiredQualificationsTest2() {
		String pName = "UNSC";
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		Project getRequiredQualificationsTestProject = new Project(pName, qualifications, size); // Should throw
		Set<Qualification> testQuals = getRequiredQualificationsTestProject.getRequiredQualifications();
		assert(testQuals.equals(qualifications)); // Won't reach
	}

	@Test // 1 qual, "chiseled"
	public void getRequiredQualificationsTest3() {
		String pName = "UNSC";
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		Qualification testC = new Qualification("Chiseled");
		qualifications.add(testC);
		Project getRequiredQualificationsTestProject = new Project(pName, qualifications, size);
		Set<Qualification> testQuals = getRequiredQualificationsTestProject.getRequiredQualifications();
		assert(testQuals.size() == 1 && testQuals.contains(testC));
	}
	
	//############################### addQualification() Tests ###############################
	@Test // Add a third qual and test
	public void addQualificationTestBase() {
		basecaseProject.addQualification(new Qualification("Respectful"));
		Qualification testC = new Qualification("Chiseled");
		Qualification testH = new Qualification("Handsome");
		Qualification testR = new Qualification("Respectful");
		Set<Qualification> testQuals = basecaseProject.getRequiredQualifications();
		assert(testQuals.size() == 3 && testQuals.contains(testC) && testQuals.contains(testH) && testQuals.contains(testR));
	}

	@Test // Add a qual to an empty set and test
	public void addQualificationTest2() {
		String pName = "UNSC";
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		Qualification testC = new Qualification("Chiseled");
		qualifications.add(testC);
		Project getRequiredQualificationsTestProject = new Project(pName, qualifications, size);
		Set<Qualification> testQuals = getRequiredQualificationsTestProject.getRequiredQualifications();
		assert(testQuals.size() == 1 && testQuals.contains(testC));
	}

	@Test // Try to add a duplicate qualification
	public void addQualificationTest3() {
		basecaseProject.addQualification(new Qualification("Respectful"));
		Qualification testC = new Qualification("Chiseled");
		Qualification testH = new Qualification("Handsome");
		Qualification testR = new Qualification("Respectful");
		Set<Qualification> testQuals = basecaseProject.getRequiredQualifications();
		assert(testQuals.size() == 3 && testQuals.contains(testC) && testQuals.contains(testH) && testQuals.contains(testR));
	}

	@Test(expected = IllegalArgumentException.class) // Added robustness to the tests tho I don't think it should be necessary
	public void addQualificationTest4() { // Adding null qualification
		basecaseProject.addQualification(null); // should throw
		assert(false); // shouldn't reach
	}
	
	//############################### getMissingQualifications() Tests ###############################
	@Test // Multiple required, no workers
	public void getMissingQualificationsTestBase() {
		String pName = "UNSC";
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		Qualification testC = new Qualification("Chiseled");
		Qualification testH = new Qualification("Handsome");
		Qualification testR = new Qualification("Respectful");
		qualifications.add(testC);
		qualifications.add(testH);
		qualifications.add(testR);
		Project getMissingQualificationsTestProject = new Project(pName, qualifications, size);

		Set<Qualification> missingQuals = getMissingQualificationsTestProject.getMissingQualifications(); // Returns full set of quals
		assert(missingQuals.equals(getMissingQualificationsTestProject.getRequiredQualifications()));
	}
	
	@Test // Multiple required, one worker
	public void getMissingQualificationsTest2() {
		Set<Qualification> qualSet = new HashSet<>();
		Qualification testQual = new Qualification("Respectful");
		qualSet.add(testQual);
		double salary = 10000.0;
		Worker worker1 = new Worker("Sacha", qualSet, salary);
		basecaseProject.addWorker(worker1);
		Set<Qualification> missingQuals = basecaseProject.getMissingQualifications();
		Qualification testC = new Qualification("Chiseled");
		Qualification testH = new Qualification("Handsome");
		assert(missingQuals.size() == 2 && missingQuals.contains(testC) && missingQuals.contains(testH));
	}

	@Test // Multiple required, no workers
	public void getMissingQualificationsTest3() {
		String pName = "UNSC";
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		Qualification testC = new Qualification("Chiseled");
		Qualification testH = new Qualification("Handsome");
		Qualification testR = new Qualification("Respectful");
		qualifications.add(testC);
		qualifications.add(testH);
		qualifications.add(testR);
		Project getRequiredQualificationsTestProject = new Project(pName, qualifications, size);
		
		Set<Qualification> qualSet = new HashSet<>();
		qualSet.add(testC);
		double salary = 10000.0;
		Worker worker1 = new Worker("Sacha", qualSet, salary);
		getRequiredQualificationsTestProject.addWorker(worker1);

		Set<Qualification> qualSet2 = new HashSet<>();
		qualSet2.add(testH);
		double salary2 = 10000.0;
		Worker worker2 = new Worker("Rose", qualSet2, salary2);
		getRequiredQualificationsTestProject.addWorker(worker2);

		Set<Qualification> missingQuals = getRequiredQualificationsTestProject.getMissingQualifications();
		assert(missingQuals.size() == 1 && missingQuals.contains(testR));
	}

	@Test // 1 required, 1 worker
	public void getMissingQualificationsTest4() {
		String pName = "UNSC";
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		Qualification testC = new Qualification("Chiseled");
		qualifications.add(testC);
		Project getRequiredQualificationsTestProject = new Project(pName, qualifications, size);
		
		Set<Qualification> qualSet = new HashSet<>();
		qualSet.add(testC);
		double salary = 10000.0;
		Worker worker1 = new Worker("Sacha", qualSet, salary);
		getRequiredQualificationsTestProject.addWorker(worker1);

		Set<Qualification> missingQuals = getRequiredQualificationsTestProject.getMissingQualifications();
		assert(missingQuals.size() == 0);
	}

	@Test(expected = IllegalArgumentException.class) // None required, 1 worker
	public void getMissingQualificationsTest5() {
		String pName = "UNSC";
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		Project getRequiredQualificationsTestProject = new Project(pName, qualifications, size); // Will throw
		
		Set<Qualification> qualSet = new HashSet<>();
		Qualification testC = new Qualification("Chiseled");
		qualSet.add(testC);
		double salary = 10000.0;
		Worker worker1 = new Worker("Sacha", qualSet, salary);
		getRequiredQualificationsTestProject.addWorker(worker1);

		Set<Qualification> missingQuals = getRequiredQualificationsTestProject.getMissingQualifications();
		assert(missingQuals.equals(qualifications));
	}
	
	//############################### isHelpful() Tests ###############################
	@Test(expected = IllegalArgumentException.class) // None required, multiple worker quals
	public void isHelpfulTestBase() {
		String pName = "UNSC";
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		Project isHelpfulTestProject = new Project(pName, qualifications, size); // Will Throw

		Set<Qualification> qualSet = new HashSet<>();
		Qualification testC = new Qualification("Chiseled");
		Qualification testH = new Qualification("Handsome");
		Qualification testR = new Qualification("Respectful");
		qualSet.add(testC);
		qualSet.add(testH);
		qualSet.add(testR);
		double salary = 10000.0;
		Worker worker1 = new Worker("Sacha", qualSet, salary);
		assert(!isHelpfulTestProject.isHelpful(worker1)); // Should be false
	}

	@Test // One required, worker multiple quals
	public void isHelpfulTest2() {
		String pName = "UNSC";
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		Qualification testR = new Qualification("Respectful");
		qualifications.add(testR);
		Project isHelpfulTestProject = new Project(pName, qualifications, size);

		Set<Qualification> qualSet = new HashSet<>();
		Qualification testC = new Qualification("Chiseled");
		Qualification testH = new Qualification("Handsome");
		qualSet.add(testC);
		qualSet.add(testH);
		qualSet.add(testR);
		double salary = 10000.0;
		Worker worker1 = new Worker("Sacha", qualSet, salary);
		assert(isHelpfulTestProject.isHelpful(worker1)); // Should be true
	}

	@Test // Multiple required, worker multiple quals
	public void isHelpfulTest3() {
		String pName = "UNSC";
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		Qualification testC = new Qualification("Chiseled");
		Qualification testH = new Qualification("Handsome");
		Qualification testR = new Qualification("Respectful");
		qualifications.add(testC);
		qualifications.add(testH);
		qualifications.add(testR);
		Project isHelpfulTestProject = new Project(pName, qualifications, size);

		Set<Qualification> qualSet = new HashSet<>();
		qualSet.add(testC);
		qualSet.add(testH);
		qualSet.add(testR);
		double salary = 10000.0;
		Worker worker1 = new Worker("Sacha", qualSet, salary);
		assert(isHelpfulTestProject.isHelpful(worker1)); // Should be true
	}

	@Test // Worker 1 qual, multiple required
	public void isHelpfulTest4() {
		Set<Qualification> qualSet = new HashSet<>();
		Qualification testQual = new Qualification("Handsome");
		qualSet.add(testQual);
		double salary = 10000.0;
		Worker worker1 = new Worker("Sacha", qualSet, salary);
		assert(basecaseProject.isHelpful(worker1)); // Should be true
	}

	@Test //Multiple required, no worker quals
	public void isHelpfulTest5() { //FIXED
		Set<Qualification> qualSet = new HashSet<>();
		Qualification testQual = new Qualification("test_wrong");
		qualSet.add(testQual);
		double salary = 10000.0;
		Worker worker1 = new Worker("Sacha", qualSet, salary);
		assert(!basecaseProject.isHelpful(worker1)); // Should be false
	}

	@Test // Null Worker
	public void isHelpfulTest6() {
		assert(!basecaseProject.isHelpful(null)); // Expect false (should fail on true)
	}

	@Test(expected = IllegalArgumentException.class) // Null Qual in Project
	public void isHelpfulTest7() {
		String name = "UNSC";
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		qualifications.add(null);
		Project projectConstructorProject = new Project(name, qualifications, size); //Construct test Project
		Set<Qualification> qualSet = new HashSet<>();
		Qualification testQual = new Qualification("Handsome");
		qualSet.add(testQual);
		double salary = 10000.0;
		Worker worker1 = new Worker("Sacha", qualSet, salary);
		assert(!basecaseProject.isHelpful(null)); // Expect false (should fail on true)
	}

	//############################### toDTO() Tests ###############################
	@Test
	public void toDTOTest() {
		ProjectDTO pdto = basecaseProject.toDTO();
		if(pdto == null) assert(false); // Is only false if null
		assert(pdto.getName() == (basecaseProject.getName()));
	}
}