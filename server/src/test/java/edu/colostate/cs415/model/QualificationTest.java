package edu.colostate.cs415.model;

import edu.colostate.cs415.dto.QualificationDTO;

import static org.junit.Assert.assertTrue;

import java.util.HashSet;
import java.util.Set;

import org.junit.*;

public class QualificationTest {

	@Test
	//@DisplayName("tmcr: Constructor test A1: Pass")
	public void testConstructorValid() {
		String description = "test";
		Qualification qual = new Qualification(description);
		Assert.assertEquals(description, qual.toString());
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

	@Test
	//@DisplayName("tmcr: Equals test A1: Pass")
	public void testEqualsBothValid() {
		String str1 = "test";
		String str2 = "test";

		Qualification qual1 = new Qualification(str1);
		Qualification qual2 = new Qualification(str2);

		assertTrue(qual1.equals(qual2));
	}

	@Test(expected = IllegalArgumentException.class)
	//@DisplayName("tmcr: Equals test A2: Fail")
	public void testEqualsValidToInvalid() {
		String str1 = "test";
		String str2 = "test";

		Qualification qual = new Qualification(str1);
		if (qual.equals(str2)) {
		}
		Assert.fail();
	}

	@Test(expected = IllegalArgumentException.class)
	//@DisplayName("tmcr: Equals test A3: Fail")
	public void testEqualsValidToNull() {
		String str1 = "test";

		Qualification qual1 = new Qualification(str1);
		Qualification qual2 = null;

		if (qual1.equals(qual2)) {
		}
		Assert.fail();
	}

	@Test
	//@DisplayName("tmcr: Equals test A4: Pass")
	public void testEqualsValidToValidDifferent() {
		String str1 = "test1";
		String str2 = "test2";

		Qualification qual1 = new Qualification(str1);
		Qualification qual2 = new Qualification(str2);

		assertTrue(!(qual1.equals(qual2)));
	}

	@Test
	//DisplayName("tmcr: Hashcode test A1: Pass")
	public void testHashCodeValid() {
		String str = "test";
		int str_hash = str.hashCode();

		Qualification qual = new Qualification(str);

		assertTrue(qual.hashCode() == str_hash);
	}

	@Test
	//DisplayName("tmcr: ToString test A1: Pass")
	public void testToStringValid() {
		String str = "test";
		Qualification	qual = new Qualification(str);

		assertTrue(qual.toString().equals(str));
	}

	@Test
	public void testAddWorker() {
		String name = "Bob";
		Set<Qualification> qualSet = new HashSet<>();
		Qualification testQual = new Qualification("test");
		qualSet.add(testQual);
		double salary = 10000.0;
		Worker testWorker = new Worker(name, qualSet, salary);
		String description = "test";
		Qualification qual = new Qualification(description);
		qual.addWorker(testWorker);
		assertTrue(qual.getWorkers().contains(testWorker));
	}

	@Test
	public void testGetWorker0() {
		String name = "Bob";
		Set<Qualification> qualSet = new HashSet<>();
		Qualification testQual = new Qualification("test");
		qualSet.add(testQual);
		double salary = 10000.0;
		Worker testWorker = new Worker(name, qualSet, salary);
		String description = "test";
		Qualification qual = new Qualification(description);
		qual.addWorker(testWorker);
		assertTrue(qual.getWorkers().contains(testWorker));
	}

	@Test
	public void testGetWorker1() {
		Set<Worker> testWorkers = new HashSet<>();
		String description = "test";
		Qualification qual = new Qualification(description);
		assertTrue(qual.getWorkers().equals(testWorkers));
	}

	@Test
	//DisplayName("tmcr: RemoveWorker test A1: pass")
	public void testRemoveWorker1() {
		Set<Qualification> quals = new HashSet<>();
		Qualification qual = new Qualification("test");
		quals.add(qual);
		double salary = 100.0;
		String name = "name";
		Worker worker = new Worker(name, quals, salary);
		qual.addWorker(worker);
		qual.removeWorker(worker);
		assertTrue(!(qual.getWorkers().contains(worker)));
	}

	@Test
	//DisplayName("tmcr: RemoveWorker test A2: pass")
	public void testRemoveWorker2() {
		Set<Qualification> quals = new HashSet<>();
		Qualification qual = new Qualification("test");
		quals.add(qual);
		double salary = 100.0;
		String name1 = "name1";
		String name2 = "name2";
		Worker worker1 = new Worker(name1, quals, salary);
		Worker worker2 = new Worker(name2, quals, salary);
		qual.addWorker(worker1);
		qual.addWorker(worker2);
		qual.removeWorker(worker2);
		Set<Worker> workers_compare = new HashSet<>();
		workers_compare.add(worker1);
		assertTrue(qual.getWorkers().equals(workers_compare));
	}
	
	@Test
	//DisplayName("tmcr: toDTO test A1: pass")
	public void testToDTO1() {
		Qualification qual = new Qualification("test");
		Set<Qualification> quals = new HashSet<>();
		quals.add(qual);
		Worker worker = new Worker("Tom", quals, 1000);
		qual.addWorker(worker);
		QualificationDTO qualDTO = qual.toDTO();
		assertTrue(qualDTO.getDescription().equals("test"));
		assertTrue(qualDTO.getWorkers()[0].equals("Tom"));
	}

	@Test
	//DisplayName("tmcr: toDTO test A2: pass")
	public void testToDTO2() {
		Qualification qual = new Qualification("test");
		QualificationDTO qualDTO = qual.toDTO();
		assertTrue(qualDTO.getWorkers().length == 0);
	}
}
