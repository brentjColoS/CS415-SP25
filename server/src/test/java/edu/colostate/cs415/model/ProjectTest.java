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
	
	
	/*@Test
	public void ProjectConstructorTestBase() {
		assert(false); // Placeholder until Qualifications/Company are finished. Test depends on Company set of Qualifications
	}*/
	// public void ProjectConstructorTest2() {} // Placeholder until Qualifications/Company are finished. Test depends on Company set of Qualifications
	// public void ProjectConstructorTest3() {} // Placeholder until Qualifications/Company are finished. Test depends on Company set of Qualifications
	// public void ProjectConstructorTest4() {} // Placeholder until Qualifications/Company are finished. Test depends on Company set of Qualifications
	// public void ProjectConstructorTest5() {} // Placeholder until Qualifications/Company are finished. Test depends on Company set of Qualifications
	// public void ProjectConstructorTest6() {} // Placeholder until Qualifications/Company are finished. Test depends on Company set of Qualifications
	// public void ProjectConstructorTest7() {} // Placeholder until Qualifications/Company are finished. Test depends on Company set of Qualifications
	// public void ProjectConstructorTest8() {} // Placeholder until Qualifications/Company are finished. Test depends on Company set of Qualifications
	
	@Test
	public void ProjectEqualsTestBase() {
		String name = "UNSC";
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		qualifications.add(new Qualification("Chiseled"));
		qualifications.add(new Qualification("Handsome")); //Random Quals
		Project equalsbasecaseTestProject = new Project(name, qualifications, size); //Construct test Project
		assert(basecaseProject.equals(equalsbasecaseTestProject));
	}
	
	@Test
	public void ProjectEqualsTest2() {
		String name = "NotUNSC";
		ProjectSize size = ProjectSize.MEDIUM; //MEDIUM
		Set<Qualification> qualifications = new HashSet<>();
		qualifications.add(new Qualification("Chiseled"));
		qualifications.add(new Qualification("Handsome")); //Random Quals
		Project equalsbasecaseTestProject = new Project(name, qualifications, size); //Construct test Project of different name
		assert(!basecaseProject.equals(equalsbasecaseTestProject));
	}
	
	@Test
	public void ProjectEqualsTest3() {
		int testName = 343;
		assert(!basecaseProject.equals(testName)); //Compare Project to an int
	}
	
	/*@Test
	public void ProjectHashcodeTestBase() {
		assert(false); // Placeholder until I figure out the hashcode
	}*/
	
	@Test
	public void ProjectToStringTestBase() {
		assert(basecaseProject.toString().equals("UNSC:0:PLANNED")); //Should be True
	} //there will be more tostring tests

	@Test
	public void getNameTest() {
		Assert.assertEquals("UNSC", basecaseProject.getName());
	}

	@Test
	public void getSizeTest() {
		assert(ProjectSize.MEDIUM == basecaseProject.getSize());
	}

	@Test
	public void getStatusTest() {
		assert(ProjectStatus.PLANNED == basecaseProject.getStatus());
	}

	@Test // Base case: PLANNED --> ACTIVE
	public void setStatusTestBase() {
		basecaseProject.setStatus(ProjectStatus.ACTIVE);
		assert(ProjectStatus.ACTIVE == basecaseProject.getStatus());
	}

	@Test // Base case: ACTIVE --> SUSPENDED
	public void setStatusTest2() {
		basecaseProject.setStatus(ProjectStatus.SUSPENDED);
		assert(ProjectStatus.SUSPENDED == basecaseProject.getStatus());
	}

	@Test // Base case: SUSPENDED --> FINISHED
	public void setStatusTest3() {
		basecaseProject.setStatus(ProjectStatus.FINISHED);
		assert(ProjectStatus.FINISHED == basecaseProject.getStatus());
	}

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

	@Test // Base case has 2 quals, "chiseled" and "handsome"
	public void getRequiredQualificationsTest() {
		Qualification testC = new Qualification("Chiseled");
		Qualification testH = new Qualification("Handsome");
		Set<Qualification> testQuals = basecaseProject.getRequiredQualifications();
		assert(testQuals.size() == 2 && testQuals.contains(testC) && testQuals.contains(testH));
	}
	
	@Test // Add a third qual and test
	public void addQualificationTest() {
		basecaseProject.addQualification(new Qualification("Respectful"));
		Qualification testC = new Qualification("Chiseled");
		Qualification testH = new Qualification("Handsome");
		Qualification testR = new Qualification("Respectful");
		Set<Qualification> testQuals = basecaseProject.getRequiredQualifications();
		assert(testQuals.size() == 3 && testQuals.contains(testC) && testQuals.contains(testH) && testQuals.contains(testR));
	}
	
	@Test
	public void getMissingQualificationsTest() {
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
	
	@Test
	public void isHelpfulTest() {
		Set<Qualification> qualSet = new HashSet<>();
		Qualification testQual = new Qualification("Handsome");
		qualSet.add(testQual);
		double salary = 10000.0;
		Worker worker1 = new Worker("Sacha", qualSet, salary);
		assert(basecaseProject.isHelpful(worker1));
	}

	@Test
	public void toDTOTest() {
		ProjectDTO pdto = basecaseProject.toDTO();
		if(pdto == null) assert(false); // Is only false if null
		assert(pdto.getName() == (basecaseProject.getName()));
	}
}