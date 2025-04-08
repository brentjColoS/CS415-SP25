package edu.colostate.cs415.model;

import edu.colostate.cs415.model.Company;
import edu.colostate.cs415.model.Project;
import edu.colostate.cs415.model.ProjectStatus;
import edu.colostate.cs415.model.ProjectSize;
import edu.colostate.cs415.model.Qualification;
import edu.colostate.cs415.model.Worker;

import org.junit.Before;
import org.junit.Test;

import java.util.HashSet;
import java.util.Set;

import static org.junit.Assert.*;

public class Company_start_test {

    private Company company;
    private Project testProject;

    @Before
    public void setUp() {
        company = new Company("Testing101");

        Qualification java = company.createQualification("Java");
        Set<Qualification> quals = new HashSet<>();
        quals.add(java);

        testProject = company.createProject("big boi", quals, ProjectSize.MEDIUM);
        Worker worker = company.createWorker("Tom", quals, 100000);
        company.assign(worker, testProject);
    }

    @Test
    public void testStartProject_OK() {
        try {
            company.start(testProject);
            assertEquals(ProjectStatus.ACTIVE, testProject.getStatus());
        } catch (IllegalArgumentException e) {
            fail("Should not throw: " + e.getMessage());
        }
    }

    @Test(expected = IllegalArgumentException.class)
    public void testStartProject_NotFound() {
        Project fake = new Project("Fake Project", company.getQualifications(), ProjectSize.SMALL);
        company.start(fake);
    }

    @Test
    public void testStartProject_AlreadyActive() {
        company.start(testProject); 
        company.start(testProject); // should do nothing
        assertEquals(ProjectStatus.ACTIVE, testProject.getStatus());
    }
}


    

