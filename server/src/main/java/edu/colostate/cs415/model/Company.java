package edu.colostate.cs415.model;

import java.util.Set;
import java.util.HashSet;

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
		String companyString = "" + getName() + ":" + getAvailableWorkers().size() 
		+ ":" + getProjects().size();
		return companyString;
	}

	public String getName() {
		String transfer = this.name;
		return transfer;
	}

	public Set<Worker> getEmployedWorkers() {
		return (new HashSet<>(this.employees));
	}

	public Set<Worker> getAvailableWorkers() {
		return (new HashSet<>(this.available));
	}

	public Set<Worker> getUnavailableWorkers() {
		Set<Worker> unavailable = new HashSet<>();
		for ( Worker worker : this.employees ) {
			if (!this.available.contains(worker)) {
				unavailable.add(worker);
			}
		}
		return unavailable;
	}

	public Set<Worker> getAssignedWorkers() {
		return (new HashSet<>(this.assigned));
	}

	public Set<Worker> getUnassignedWorkers() {
		Set<Worker> unassigned = new HashSet<>();
		for ( Worker worker : this.employees){
			if(!this.assigned.contains(worker)){
				unassigned.add(worker);
			}
		}

		return unassigned;
	}

	public Set<Project> getProjects() {
		return (new HashSet<>(this.projects));
	}

	public Set<Qualification> getQualifications() {
		return (new HashSet<>(this.qualifications));
	}

	public Worker createWorker(String name, Set<Qualification> qualifications, double salary) {
		if(name == null || qualifications == null || salary == 0.0 || qualifications.size() < 1) {
			throw new IllegalArgumentException("Invalid Worker Parameters.");
		}
		if(getQualifications().containsAll(qualifications)) {
			Worker worker = new Worker(name, qualifications, salary);
			employees.add(worker);
			available.add(worker);
			for(Qualification qual : qualifications){
				qual.addWorker(worker);
			}
			return worker;
		} else throw new IllegalArgumentException("Worker quals are not a subset of company quals.");
	}

	public Qualification createQualification(String description) {
		Qualification qual = null;
		if(description == null){
			throw new IllegalArgumentException("null Qualification description.");
		}else{
			qual = new Qualification(description);
			qualifications.add(qual);
		}
		return qual;
	}

	public Project createProject(String name, Set<Qualification> qualifications, ProjectSize size) {
		if (name == null || qualifications == null || size == null || qualifications.size() == 0 || name.equals("")) {
			throw new IllegalArgumentException("Invalid argument for project");
		}
		for ( Qualification qual : qualifications ) {
			if (!this.getQualifications().contains(qual)) {
				throw new IllegalArgumentException("Qualification not found in company");
			}
		}
		Project project = new Project(name, qualifications, size);
		this.projects.add(project);
		return project;
	}

	public void start(Project project) {
		if (!this.projects.contains(project)) {
			throw new IllegalArgumentException("Project not found");
		} else if (project.getStatus() == ProjectStatus.FINISHED ||
							 project.getStatus() == ProjectStatus.ACTIVE) {
		} else {
			if (project.getRequiredQualifications().size() < 1) {
				throw new IllegalArgumentException("No project qualifications.");
			}
			if (project.getMissingQualifications().size() > 0) {
				throw new IllegalArgumentException("Project has missing qualifications.");
			}
			if (project.getWorkers().size() < 1) {
				throw new IllegalArgumentException("No assigned workers");
			}
			project.setStatus(ProjectStatus.ACTIVE);
		}
	}
 
	public void finish(Project project) {
		if (!this.projects.contains(project)) {
			throw new IllegalArgumentException("Project not found");
		} else if (project.getStatus() == ProjectStatus.FINISHED ||
				   project.getStatus() == ProjectStatus.SUSPENDED) {
		} else {
			project.setStatus(ProjectStatus.SUSPENDED); // Allow unassignment
			for (Worker worker : project.getWorkers()) {
				this.unassign(worker, project);
			}
			project.setStatus(ProjectStatus.FINISHED);
		}
	}

	public void assign(Worker worker, Project project) {

		if (worker == null || project == null) {
			throw new IllegalArgumentException("Worker or project cannot be null");
		}

		if (!projects.contains(project) || !employees.contains(worker)) { // Fixed: Added check that project/worker are in company
			throw new IllegalArgumentException("Project and Worker must be in company list of projects/workers");
		}
		if (project.getStatus() == ProjectStatus.ACTIVE || project.getStatus() == ProjectStatus.FINISHED) {
			throw new IllegalStateException("This project must not be ACTIVE or FINISHED");
		}

		if (worker.getProjects().contains(project)) {
			throw new IllegalArgumentException("Worker is already assigned to this project");
		}
		if (!worker.isAvailable() || !available.contains(worker)) { // Fixed: Added a check to make sure the worker is in the company's...
			throw new IllegalArgumentException("Worker is not available for assignment."); // ...pool of available workers
		}
		if (!project.isHelpful(worker)) {
			throw new IllegalArgumentException("Worker does not have the qualifications");
		}
		if (worker.willOverload(project) || worker.getWorkload() >= 12) { // Fixed: Added check to see if worker is already overloaded
			throw new IllegalArgumentException("Worker will overload or is already overloaded");
		}
		
    	project.addWorker(worker);
		worker.addProject(project);
		if (this.available.contains(worker) && worker.getWorkload() == 12) { // Fixed = worker is only removed from...
			this.available.remove(worker); // ...pool of available workers if they are at their workload limit
		}
		if (!this.assigned.contains(worker)) {
			this.assigned.add(worker);
		}
	}	

	public void unassign(Worker worker, Project project) {
		if (!this.employees.contains(worker)) {
			throw new IllegalArgumentException("Worker does not belong to this company");
		}
		if (!this.projects.contains(project)) {
			throw new IllegalArgumentException("Project does not belong to this company");
		}
	
		if (project.getStatus() == ProjectStatus.FINISHED) {
			throw new IllegalStateException("Cannot unassign from a FINISHED project");
		}
	
		if (!project.getWorkers().contains(worker)) {
			throw new IllegalArgumentException("Worker is not in this project yet");
		}
	
		project.removeWorker(worker);
		worker.removeProject(project);
	
		Set<Qualification> missingQualifications = project.getMissingQualifications();
		if (!missingQualifications.isEmpty()) {
			project.setStatus(ProjectStatus.SUSPENDED);
		}
	
		if (worker.isAvailable()) {
			this.available.add(worker);
		} else {
			this.available.remove(worker);
		}
	
		if (worker.getProjects().isEmpty()) {
			this.assigned.remove(worker);
		}
	}

	public void unassignAll(Worker worker) {
		Set<Project> projects = new HashSet<>(worker.getProjects());
		for(Project project : projects){
			unassign(worker, project);
		}
	}
}
