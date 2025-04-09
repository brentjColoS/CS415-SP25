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

import java.util.*;

import org.junit.*;
import static org.junit.Assert.*;

public class RestControllerTest {
    @Test
    public void test() {
        assert (true);
    }

    private RestController controller;

    private static class StubDBConnector extends DBConnector {
        @Override
        public Company loadCompanyData() {
            return new DBConnector().loadCompanyData();
        }
    }

    @Before
    public void setup() {
        DBConnector stubConnector = new stubConnector(company);
        controller = new RestController(0, stubConnector);
        controller.start();
    }

    @Test
    public void testGetWorkersReturnsCorrectDTOs() {
        WorkerDTO[] workers = controller.getWorkers();

        assertEquals(12, workers.length);

        Set<String> names = new HashSet<>();
        for (WorkerDTO dto : workers) {
            names.add(dto.getName());
        }

        assertTrue(names.contains("Gene Robertson"));
        assertTrue(names.contains("Nina Banks"));
        assertTrue(names.contains("Ron Logan"));
    }
}
