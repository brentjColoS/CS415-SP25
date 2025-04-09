package edu.colostate.cs415.server;

import edu.colostate.cs415.db.DBConnector;
import edu.colostate.cs415.dto.ProjectDTO;
import edu.colostate.cs415.dto.QualificationDTO;
import edu.colostate.cs415.dto.WorkerDTO;
import edu.colostate.cs415.model.Company;
import edu.colostate.cs415.model.Qualification;
import edu.colostate.cs415.model.Worker;
import edu.colostate.cs415.model.Project;
import edu.colostate.cs415.model.ProjectSize;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.util.*;

import org.junit.*;

public class RestControllerTest {
    @Test
    public void test() {
        assert (true);
    }

    private RestController controller;

    private static class StubDBConnector extends DBConnector {
        private Company stubCompany;

        public StubDBConnector(Company company) {
            this.stubCompany = company;
        }

        @Override
        public Company loadCompanyData() {
            return stubCompany;
        }
    }

    @Before
    public void setup() {
        Company company = new Company("Test Company");
        Qualification java = company.createQualification("Java");
        Set<Qualification> qualifications = new HashSet<>();
        qualifications.add(java);
        company.createWorker("Allison", qualifications, 1000.0);
        company.createWorker("Graham", qualifications, 1000.0);

        DBConnector stubConnector = new stubConnector(company);
        controller = new RestController(0, stubConnector);
        controller.start();
    }

    @Test
    public void testGetWorkersReturnsCorrectDTOs() {
        WorkerDTO[] workers = controller.getWorkers();

        assertEquals(2, workers.length);
        Set<String> names = new HashSet<>();
        for (WorkerDTO dto : workers) {
            names.add(dto.getName());
        }
        assertTrue(names.contains("Allison"));
        assertTrue(names.contains("Graham"));
    }

}
