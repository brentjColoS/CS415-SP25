package edu.colostate.cs415.model;

import java.util.HashSet;
import java.util.Set;

public class Company {

	private String name;
	private Set<Worker> employees;
	private Set<Worker> available;
	private Set<Worker> assigned;
	private Set<Project> projects;
	private Set<Qualification> qualifications;

	public Company(String name) {
		if (name == null || name.isEmpty()){
			throw new IllegalArgumentException("Invalid Company Name.");
		}else{
			this.name = name;
		}
		this.employees = new HashSet<>();
		this.available = new HashSet<>();
		this.assigned = new HashSet<>();
		this.projects = new HashSet<>();
		this.qualifications = new HashSet<>();
	}

	@Override
	public boolean equals(Object other) {
		if(!(other instanceof Company)){
			return false;
		}
		Company tmp = (Company)other;
		if(tmp.getName() != this.name){
			return false;
		}
		else{
			return true;
		}
	}

	@Override
	public int hashCode() {
		int nameHash = this.name.hashCode();
		return nameHash;
	}

	@Override
	public String toString() {
		String companyString = "" + getName() + ":" + getAvailableWorkers().size() 
		+ ":" + getProjects().size();
		return companyString;
	}

	public String getName() {
		return this.name;
	}

	public Set<Worker> getEmployedWorkers() {
		return null;
	}

	public Set<Worker> getAvailableWorkers() {
		return this.available;
	}

	public Set<Worker> getUnavailableWorkers() {
		return null;
	}

	public Set<Worker> getAssignedWorkers() {
		return null;
	}

	public Set<Worker> getUnassignedWorkers() {
		return null;
	}

	public Set<Project> getProjects() {
		return this.projects;
	}

	public Set<Qualification> getQualifications() {
		return null;
	}

	public Worker createWorker(String name, Set<Qualification> qualifications, double salary) {
		return null;
	}

	public Qualification createQualification(String description) {
		return null;
	}

	public Project createProject(String name, Set<Qualification> qualifications, ProjectSize size) {
		return null;
	}

	public void start(Project project) {
	}

	public void finish(Project project) {
	}

	public void assign(Worker worker, Project project) {
	}

	public void unassign(Worker worker, Project project) {
	}

	public void unassignAll(Worker worker) {
	}
}
