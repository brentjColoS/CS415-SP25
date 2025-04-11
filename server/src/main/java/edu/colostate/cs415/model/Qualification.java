package edu.colostate.cs415.model;

import java.util.Set;
import java.util.HashSet;

import edu.colostate.cs415.dto.QualificationDTO;

public class Qualification {

	private String description;
	private Set<Worker> workers;

	public Qualification(String description) {
		if (description == null || description.trim().isEmpty()){
			throw new IllegalArgumentException("Invalid Qualification Parameters.");
		}
		this.description = description;
		this.workers = new HashSet<>();
	}

	@Override
	public boolean equals(Object other) {
		if (other == null || !(other instanceof Qualification)) {
			return false;
		}
		Qualification otherObj = (Qualification) other;
		if (!this.description.equals(otherObj.toString())) {
			return false;
		}
		return true;
	}

	@Override
	public int hashCode() {
		int descriptionHash = this.description.hashCode();
		return descriptionHash;
	}

	@Override
	public String toString() {
		String transfer = this.description;
		return transfer;
	}

	public Set<Worker> getWorkers() {
		return (new HashSet<>(this.workers));
	}

	public void addWorker(Worker worker) {
		if(worker == null){
			throw new IllegalArgumentException("Worker is null.");
		}
		this.workers.add(worker);
	}

	public void removeWorker(Worker worker) {
		if(worker == null){
			throw new IllegalArgumentException("Worker is null.");
		}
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
