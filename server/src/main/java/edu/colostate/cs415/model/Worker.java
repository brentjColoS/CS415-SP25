package edu.colostate.cs415.model;

import java.util.Set;
import java.lang.IllegalArgumentException;

import edu.colostate.cs415.dto.WorkerDTO;

public class Worker {

	public static final int MAX_WORKLOAD = 12;

	private String name;
	private double salary;
	private Set<Project> projects;
	private Set<Qualification> qualifications;

	public Worker(String name, Set<Qualification> qualifications, double salary) {
		//Must add Qualification testing when Qual and Company are implemented
		if (name == null || name.isEmpty() || salary <= 0){
			throw new IllegalArgumentException("Invalid Worker Parameters.");
		}
		this.name = name;
		this.qualifications = qualifications;
		this.salary = salary;
	}

	@Override
	public boolean equals(Object other) {
		if(!(other instanceof Worker)){
			return false;
		}
		Worker tmp = (Worker)other;
		if(tmp.getName() != this.name){
			return false;
		}
		else{
			return true;
		}
	}

	@Override
	public int hashCode() {
		return 0;
	}

	@Override
	public String toString() {
		return null;
	}

	public String getName() {
		return this.name;
	}

	public double getSalary() {
		return this.salary;
	}

	public void setSalary(double salary) {
	}

	public Set<Qualification> getQualifications() {
		return this.qualifications;
	}

	public void addQualification(Qualification qualification) {
	}

	public Set<Project> getProjects() {
		return null;
	}

	public void addProject(Project project) {
	}

	public void removeProject(Project project) {
	}

	public int getWorkload() {
		return 0;
	}

	public boolean willOverload(Project project) {
		return false;
	}

	public boolean isAvailable() {
		return false;
	}

	public WorkerDTO toDTO() {
		return null;
	}
}
