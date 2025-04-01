package edu.colostate.cs415.model;

import java.util.Set;
import java.util.HashSet;

import edu.colostate.cs415.dto.ProjectDTO;

public class Project {

	private String name;
	private ProjectSize size;
	private ProjectStatus status;
	private Set<Worker> workers;
	private Set<Qualification> qualifications;

	public Project(String name, Set<Qualification> qualifications, ProjectSize size) {
		if (name == null || name == "" || qualifications == null || name.trim().isEmpty()){ // Check name and quals
			throw new IllegalArgumentException("Invalid Project Name, or Qualification set is null.");
		}
		if (qualifications.size() > 0) { // If qual set isn't empty
			for (Qualification q : qualifications) { // If qualifications aren't null, check if it contains null
				if (q == null) throw new IllegalArgumentException("A qualification is null.");
			}
		}else{
			throw new IllegalArgumentException("Qualifications is empty.");
		}
		if (size == null || (size != ProjectSize.SMALL && size != ProjectSize.MEDIUM && size != ProjectSize.BIG)) { // Check ProjectSize
			throw new IllegalArgumentException("Invalid Project Size.");
		}
		this.name = name;

		this.qualifications = qualifications;
		
		this.size = size;
		this.workers = new HashSet<>();
		this.status = ProjectStatus.PLANNED;
	}

	@Override
	public boolean equals(Object other) { //True IF AND ONLY IF the names are valid and identical
		if(!(other instanceof Project)){ //They do have to both be projects
			return false;
		}
		Project oth = (Project)other;
		if(oth.getName() != this.name){
			return false;
		} else {
			return true;
		}
	}

	@Override
	public int hashCode() {
		return this.name.hashCode();
	}

	@Override
	public String toString() {
		return this.name + ":" + this.workers.size() + ":" + this.status.name();
	}

	public String getName() {
		return this.name;
	}

	public ProjectSize getSize() {
		return this.size;
	}

	public ProjectStatus getStatus() {
		return this.status;
	}

	public void setStatus(ProjectStatus status) {
		if(status == null) throw new IllegalArgumentException("ProjectStatus cannot be null.");
		this.status = status;
	}

	public void addWorker(Worker worker) {
		if(this == null || worker == null) { // Making this function more robust even tho I think I technically don't need to
			throw new IllegalArgumentException("Added Worker or project is null.");
		}
		this.workers.add(worker); // It is up to the caller to determine whether this worker can be added to the project
	}

	public void removeWorker(Worker worker) {
		if(this == null || worker == null) { // Making this function more robust even tho I think I technically don't need to
			throw new IllegalArgumentException("Removed Worker or project is null.");
		}
		this.workers.remove(worker); // It is up to the caller to determine whether this worker can be removed from the project
	}

	public Set<Worker> getWorkers() {
		return this.workers;
	}

	public void removeAllWorkers() {
		this.workers.clear(); // It's up to the calling method to make sure this can be done
	}

	public Set<Qualification> getRequiredQualifications() {
		return this.qualifications;
	}

	public void addQualification(Qualification qualification) {
		if(this == null || qualification == null) { // Making this function more robust even tho I think I technically don't need to
			throw new IllegalArgumentException("Added Qualification or project is null.");
		}
		this.qualifications.add(qualification); // It's the caller's responsibility to ensure that this qual is from the company's set of quals
	}

	public Set<Qualification> getMissingQualifications() {
		Set<Qualification> missingQuals = new HashSet<>(this.qualifications);
		for (Worker w : this.workers) {
			missingQuals.removeAll(w.getQualifications());
		}
		return missingQuals;
	}

	public boolean isHelpful(Worker worker) {
		if (worker == null) return false; // Check if the worker is null
		for(Qualification q : this.getMissingQualifications()) {
			if (q == null) return false; // Check if the qualifications are null
			if (worker.getQualifications().contains(q)) return true;
		}
		return false;
	}

	public ProjectDTO toDTO() {
		String[] workerArray = this.getWorkers().stream().map(Object::toString).toArray(String[]::new);
		String[] qualArray = this.getRequiredQualifications().stream().map(Object::toString).toArray(String[]::new);
		String[] missingQualArray = this.getMissingQualifications().stream().map(Object::toString).toArray(String[]::new);
		return new ProjectDTO(this.name, this.size, this.status, workerArray, qualArray, missingQualArray);
	}
}