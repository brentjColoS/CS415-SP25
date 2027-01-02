package edu.colostate.cs415.server;

import com.google.gson.Gson;
import edu.colostate.cs415.db.DBConnector;
import edu.colostate.cs415.dto.AssignmentDTO;
import edu.colostate.cs415.dto.ProjectDTO;
import edu.colostate.cs415.dto.WorkerDTO;
import edu.colostate.cs415.model.Company;
import edu.colostate.cs415.model.Project;
import edu.colostate.cs415.model.ProjectSize;
import edu.colostate.cs415.model.ProjectStatus;
import edu.colostate.cs415.model.Qualification;
import edu.colostate.cs415.model.Worker;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.apache.hc.client5.http.fluent.Request;
import org.apache.hc.core5.http.ContentType;
import org.junit.Test;
import spark.Spark;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

/** Portfolio walkthrough: exercise the original routes against one in-memory company. */
public class StaffingTourTest {
    private final Gson gson = new Gson();
    private final Company company = new Company("Demo");
    private final Set<Qualification> skills = Collections.singleton(company.createQualification("Java"));
    private final Worker worker = company.createWorker("Ari", skills, 80000);
    private final Project project = company.createProject("Atlas", skills, ProjectSize.BIG);
    private String api;

    @Test
    public void releaseAndRestoreTheOnlyQualifiedWorker() throws IOException {
        for (String name : Arrays.asList("Maps", "Search", "Billing")) {
            company.assign(worker, company.createProject(name, skills, ProjectSize.BIG));
        }
        DBConnector connector = mock(DBConnector.class);
        when(connector.loadCompanyData()).thenReturn(company);
        Spark.ipAddress("127.0.0.1");
        RestController controller = new RestController(0, connector);
        Logger log = Logger.getLogger(RestController.class.getName());
        Level previous = log.getLevel();
        try {
            log.setLevel(Level.WARNING);
            controller.start();
            Spark.awaitInitialization();
            api = "http://127.0.0.1:" + Spark.port() + "/api/";
            AssignmentDTO assignment = new AssignmentDTO(worker.getName(), project.getName());
            ProjectDTO target = new ProjectDTO().name(project.getName());

            check("Initial", ProjectStatus.PLANNED, 9, false);
            put("assign", assignment);
            check("Assign", ProjectStatus.PLANNED, 12, true);
            put("start", target);
            check("Start", ProjectStatus.ACTIVE, 12, true);
            put("unassign", assignment);
            check("Release", ProjectStatus.SUSPENDED, 9, false);
            put("assign", assignment);
            check("Reassign", ProjectStatus.SUSPENDED, 12, true);
            put("start", target);
            check("Restart", ProjectStatus.ACTIVE, 12, true);
            put("finish", target);
            check("Finish", ProjectStatus.FINISHED, 9, false);
        } finally {
            log.setLevel(previous);
            controller.stop();
            Spark.awaitStop();
        }
    }

    private void put(String route, Object payload) throws IOException {
        String result = Request.put(api + route)
                .bodyString(gson.toJson(payload), ContentType.APPLICATION_JSON)
                .execute().returnContent().asString();
        assertEquals(route, "OK", result);
    }

    private void check(String step, ProjectStatus status, int workload, boolean onAtlas) throws IOException {
        String workerJson = Request.get(api + "workers/Ari").execute().returnContent().asString();
        String projectJson = Request.get(api + "projects/Atlas").execute().returnContent().asString();
        WorkerDTO ari = gson.fromJson(workerJson, WorkerDTO.class);
        ProjectDTO atlas = gson.fromJson(projectJson, ProjectDTO.class);
        assertEquals(step, status, atlas.getStatus());
        assertEquals(step, workload, ari.getWorkload());
        assertEquals(step, onAtlas ? 4 : 3, ari.getProjects().length);
        assertTrue(step, Arrays.asList(ari.getProjects()).containsAll(Arrays.asList("Maps", "Search", "Billing")));
        assertEquals(step, onAtlas, Arrays.asList(ari.getProjects()).contains(project.getName()));
        assertEquals(step, onAtlas, project.getWorkers().contains(worker));
        assertArrayEquals(step, onAtlas ? new String[]{worker.toString()} : new String[0], atlas.getWorkers());
        assertArrayEquals(step, onAtlas ? new String[0] : new String[]{"Java"}, atlas.getMissingQualifications());
        assertTrue(step, company.getAssignedWorkers().contains(worker));
        assertEquals(step, workload < Worker.MAX_WORKLOAD, company.getAvailableWorkers().contains(worker));
        System.out.printf("%-17s | Atlas: %-9s | Ari: %2d/%d | %s%n",
                step, atlas.getStatus(), ari.getWorkload(), Worker.MAX_WORKLOAD,
                company.getAvailableWorkers().contains(worker) ? "Available" : "At capacity");
    }
}
