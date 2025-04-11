package edu.colostate.cs415.model;

import java.util.Set;
import java.util.HashSet;

import edu.colostate.cs415.dto.WorkerDTO;

public class Worker {

	public static final int MAX_WORKLOAD = 12;

	private String name;
	private double salary;
	private Set<Project> projects;
	private Set<Qualification> qualifications;

	public Worker(String name, Set<Qualification> qualifications, double salary) { //FIXED: salary/qual size/qual null
		if (name == null || name.isEmpty() || salary < 0 || 
		qualifications == null || qualifications.isEmpty()){
			throw new IllegalArgumentException("Invalid Worker Parameters.");
		}
		for(Qualification qualification : qualifications){
			if (qualification == null){
				throw new IllegalArgumentException("Invalid Worker Parameters.");
			}
		}
		this.name = name;
		this.qualifications = new HashSet<>(qualifications);
		this.salary = salary;
		this.projects = new HashSet<>();
	}

	@Override
	public boolean equals(Object other) {
		if(!(other instanceof Worker)){
			return false;
		}
		Worker tmp = (Worker)other;
		if(tmp.getName().equals(this.name)){
			return true;
		}
		else{
			return false;
		}
	}

	@Override
	public int hashCode() {
		int nameHash = this.name.hashCode();
		return nameHash;
	}

	@Override
	public String toString() {
		String workerString = "" + getName() + ":" + getProjects().size() 
		+ ":" + getQualifications().size() + ":" + (int)Math.floor(getSalary());
		return workerString;
	}

	public String getName() {
		String transfer = this.name;
		return transfer;
	}

	public double getSalary() {
		double transfer = this.salary;
		return transfer;
	}

	public void setSalary(double salary) { //FIXED
		if(salary < 0.0){
			throw new IllegalArgumentException("Invalid Salary.");
		}else{
			this.salary = salary;
		}
	}

	public Set<Qualification> getQualifications() { //issue?
		return (new HashSet<>(this.qualifications));
	}

	public void addQualification(Qualification qualification) { //FIXED
		if(qualification == null || qualifications.contains(qualification)){
			throw new IllegalArgumentException("Duplicate Qualification.");
		}
		else{
			qualifications.add(qualification);
		}
	}

	public Set<Project> getProjects() {
		return (new HashSet<>(this.projects));
	}

	public void addProject(Project project) { //FIXED
		if(project == null){
			throw new IllegalArgumentException("Given project is null.");
		}
		else{
		projects.add(project);
		}
	}

	public void removeProject(Project project) { //FIXED
		if(project == null){
			throw new IllegalArgumentException("Given project is null.");
		}
		else{
		projects.remove(project);
		}
	}

	public int getWorkload() {
		int workload = 0;
		for (Project project : this.projects){
			if (project.getStatus() != ProjectStatus.FINISHED){
				workload += project.getSize().getValue();
			}
		}
		return workload;
	}

	public boolean willOverload(Project project) { //FIXED
		if(project == null || projects.contains(project)){
			throw new IllegalArgumentException("Illegal willOverload Argument.");
		}
		int workload = this.getWorkload();
		if(workload + project.getSize().getValue() > 12){
			return true;
		}else{
			return false;
		}
	}
	public boolean isAvailable() {
		return (this.getWorkload() < MAX_WORKLOAD); //simplified the logic
	}

	public WorkerDTO toDTO() {
		double salary = getSalary();
		int workload = getWorkload();
		String name = getName();
		Set<Project> projects = getProjects();
		Set<Qualification> qualifications = getQualifications();

		String[] projectsString = new String[projects.size()];
		String[] qualificationsString = new String[qualifications.size()];
		int i = 0;
		int j = 0;
		for(Project project : projects){
			projectsString[i] = project.getName();
			i++;
		}
		for(Qualification qualification : qualifications){
			qualificationsString[j] = qualification.toString();
			j++;
		}
		WorkerDTO workerDTO = new WorkerDTO(name, salary, workload, 
		projectsString, qualificationsString);
		return workerDTO;
	}
}
