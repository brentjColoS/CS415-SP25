package edu.colostate.cs415.model;

import java.util.Set;
import java.util.HashSet;
import java.lang.IllegalArgumentException;

import edu.colostate.cs415.dto.QualificationDTO;

public class Qualification {

	private String description;
	private Set<Worker> workers;

	public Qualification(String description) {
		if (description == null || description == ""){
			throw new IllegalArgumentException("Invalid Qualification Parameters.");
		}
		this.description = description;
		this.workers = new HashSet<>();
	}

	@Override
	public boolean equals(Object other) {
		if (other == null || other.getClass() != Qualification.class) {
			throw new IllegalArgumentException("Invalid Object Not Comparable");
		}
		Qualification otherObj = (Qualification) other;
		if (!(this.description.equals(otherObj.description))) {
			return false;
		}
		return true;
	}

	@Override
	public int hashCode() {
		return this.description.hashCode();
	}

	@Override
	public String toString() {
		return this.description;
	}

	public Set<Worker> getWorkers() {
		return this.workers;
	}

	public void addWorker(Worker worker) {
		this.workers.add(worker);
	}

	public void removeWorker(Worker worker) {
		this.workers.remove(worker);
	}

	public QualificationDTO toDTO() {
		String[] workerNames = new String[this.workers.size()];
		int i = 0;
		for ( Worker worker : this.workers ) {
			workerNames[i++] = worker.getName();
		}
		QualificationDTO qualDTO = new QualificationDTO(this.description, workerNames);
		return qualDTO;
	}
}
