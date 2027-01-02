package edu.colostate.cs415.server;

import com.google.gson.Gson;
import edu.colostate.cs415.db.DBConnector;
import edu.colostate.cs415.dto.AssignmentDTO;
import edu.colostate.cs415.dto.ProjectDTO;
import edu.colostate.cs415.dto.QualificationDTO;
import edu.colostate.cs415.dto.WorkerDTO;
import edu.colostate.cs415.model.Company;
import edu.colostate.cs415.model.Qualification;
import edu.colostate.cs415.model.Worker;
import spark.Spark;
import edu.colostate.cs415.model.Project;
import edu.colostate.cs415.model.ProjectSize;
import edu.colostate.cs415.model.ProjectStatus;


import org.apache.hc.client5.http.HttpResponseException;
import org.apache.hc.client5.http.fluent.Request;
import org.apache.hc.client5.http.fluent.Response;
import org.apache.hc.client5.http.impl.classic.CloseableHttpResponse;
import org.apache.hc.core5.http.ContentType;
import org.apache.hc.core5.http.HttpStatus;
import org.apache.hc.core5.http.io.entity.EntityUtils;
import org.junit.*;

import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

public class RestControllerTest {

    private static RestController controller;
    private static DBConnector mockConnector;
    private static final int PORT = 4568;
    private static final Gson gson = new Gson();

    @BeforeClass
    public static void setup() {
        Spark.ipAddress("127.0.0.1");
        mockConnector = mock(DBConnector.class);
        controller = new RestController(PORT, mockConnector);
    }

    @AfterClass 
    public static void tearDown() {
        controller.stop();
        Spark.awaitStop();
    }

    @Test
    public void testGetWorkersMockedCompany() throws Exception {
        Company company = new Company("MockedCompany");
        Qualification java = company.createQualification("Java");
        Set<Qualification> qualifications = new HashSet<>();
        qualifications.add(java);
        company.createWorker("Allison", qualifications, 100000);
        company.createWorker("Graham", qualifications, 99999);
        when(mockConnector.loadCompanyData()).thenReturn(company);
        controller.start();
        Thread.sleep(300);
        
        String json = Request.get("http://localhost:" + PORT + "/api/workers").execute().returnContent().asString();

        
        WorkerDTO[] workers = gson.fromJson(json, WorkerDTO[].class);

        assertEquals(2, workers.length);
        Set<String> names = new HashSet<>();
        for (WorkerDTO dto : workers) names.add(dto.getName());

        assertTrue(names.contains("Allison"));
        assertTrue(names.contains("Graham"));
    }

    @Test
    public void testGetQualificationsMockedCompany() throws Exception {
        Company company = new Company("MockedCompany");
        Qualification java = company.createQualification("Java");
        Qualification Cplus = company.createQualification("C++");
        Qualification ood = company.createQualification("OOD");
        Set<Qualification> qualifications = new HashSet<>();
        qualifications.add(java);
        qualifications.add(Cplus);
        qualifications.add(ood);
        when(mockConnector.loadCompanyData()).thenReturn(company);
        controller.start();
        Thread.sleep(300);
        
        String json = Request.get("http://localhost:" + PORT + "/api/qualifications").execute().returnContent().asString();

        
        QualificationDTO[] qualDTOs = gson.fromJson(json, QualificationDTO[].class);

        assertEquals(3, qualDTOs.length);
        Set<String> desc = new HashSet<>();
        for (QualificationDTO dto : qualDTOs) desc.add(dto.getDescription());

        assertTrue(desc.contains("Java"));
        assertTrue(desc.contains("C++"));
        assertTrue(desc.contains("OOD"));
    }

    @Test
    public void testGetQualificationMockedCompany() throws Exception {
        Company company = new Company("MockedCompany");
        Qualification java = company.createQualification("Java");
        Qualification Cplus = company.createQualification("C++");
        Qualification ood = company.createQualification("OOD");
        Set<Qualification> qualifications = new HashSet<>();
        qualifications.add(java);
        qualifications.add(Cplus);
        qualifications.add(ood);
        when(mockConnector.loadCompanyData()).thenReturn(company);
        controller.start();
        Thread.sleep(300);
        
        String json = Request.get("http://localhost:" + PORT + "/api/qualifications/Java").execute().returnContent().asString();

        
        QualificationDTO qualDTOs = gson.fromJson(json, QualificationDTO.class);

        assertTrue(qualDTOs.getDescription().equals("Java"));
    }

    @Test
    public void testGetProjectsMockedCompany() throws Exception {
        Company company = new Company("MockedCompany");
        Qualification java = company.createQualification("Java");
        Qualification Cplus = company.createQualification("C++");
        Qualification ood = company.createQualification("OOD");
        Set<Qualification> qualifications = new HashSet<>();
        qualifications.add(java);
        qualifications.add(Cplus);
        qualifications.add(ood);
        Project game = company.createProject("game", qualifications, ProjectSize.MEDIUM);
        Project accounting = company.createProject("accounting", qualifications, ProjectSize.MEDIUM);
        when(mockConnector.loadCompanyData()).thenReturn(company);
        controller.start();
        Thread.sleep(300);
        
        String json = Request.get("http://localhost:" + PORT + "/api/projects").execute().returnContent().asString();

        
        ProjectDTO[] projDTOs = gson.fromJson(json, ProjectDTO[].class);

        assertEquals(2, projDTOs.length);
        Set<String> names = new HashSet<>();
        for (ProjectDTO dto : projDTOs) names.add(dto.getName());

        assertTrue(names.contains("game"));
        assertTrue(names.contains("accounting"));
    }

    @Test
    public void testGetProjectMockedCompany() throws Exception {
        Company company = new Company("MockedCompany");
        Qualification java = company.createQualification("Java");
        Qualification Cplus = company.createQualification("C++");
        Qualification ood = company.createQualification("OOD");
        Set<Qualification> qualifications = new HashSet<>();
        qualifications.add(java);
        qualifications.add(Cplus);
        qualifications.add(ood);
        Project game = company.createProject("game", qualifications, ProjectSize.MEDIUM);
        Project accounting = company.createProject("accounting", qualifications, ProjectSize.MEDIUM);
        when(mockConnector.loadCompanyData()).thenReturn(company);
        controller.start();
        Thread.sleep(300);
        
        String json = Request.get("http://localhost:" + PORT + "/api/projects/accounting").execute().returnContent().asString();

        
        ProjectDTO projDTO = gson.fromJson(json, ProjectDTO.class);

        assertTrue(projDTO.getName().equals("accounting"));
    }
    
    @Test
    public void testGetWorkerMockedCompany() throws Exception {
        Company company = new Company("MockedCompany");
        Qualification java = company.createQualification("Java");
        Qualification Cplus = company.createQualification("C++");
        Qualification ood = company.createQualification("OOD");
        Set<Qualification> qualifications = new HashSet<>();
        qualifications.add(java);
        qualifications.add(Cplus);
        qualifications.add(ood);
        Project game = company.createProject("game", qualifications, ProjectSize.MEDIUM);
        Project accounting = company.createProject("accounting", qualifications, ProjectSize.MEDIUM);
        Worker worker1 = company.createWorker("Ella", qualifications, 100000);
        Worker worker2 = company.createWorker("Graham", qualifications, 99999);

        // company.assign(worker2, game);
        // company.assign(worker1,accounting);
        
        when(mockConnector.loadCompanyData()).thenReturn(company);
   

        controller.start();
    
        String url = "http://localhost:" + PORT + "/api/workers/Ella";
        String json = Request.get(url).execute().returnContent().asString();

        WorkerDTO retrievedWorker = gson.fromJson(json, WorkerDTO.class);


        assertNotNull(retrievedWorker);
        assertEquals("Ella", retrievedWorker.getName());
        assertEquals(100000.0, retrievedWorker.getSalary(), 0.001);  // Use double for salary
    }

    @Test(expected = HttpResponseException.class)  // Worker isn't in company
    public void testGetWorkerNotInMockedCompany() throws Exception {
        Company company = new Company("MockedCompany");
        Qualification java = company.createQualification("Java");
        Qualification Cplus = company.createQualification("C++");
        Qualification ood = company.createQualification("OOD");
        Set<Qualification> qualifications = new HashSet<>();
        qualifications.add(java);
        qualifications.add(Cplus);
        qualifications.add(ood);
        Project game = company.createProject("game", qualifications, ProjectSize.MEDIUM);
        Project accounting = company.createProject("accounting", qualifications, ProjectSize.MEDIUM);
        //Worker worker1 = company.createWorker("Ella", qualifications, 100000);
        Worker worker2 = company.createWorker("Graham", qualifications, 99999);

        // company.assign(worker2, game);
        // company.assign(worker1,accounting);
        
        when(mockConnector.loadCompanyData()).thenReturn(company);
   

        controller.start();
    
        String url = "http://localhost:" + PORT + "/api/workers/Ella";
        String json = Request.get(url).execute().returnContent().asString();

        WorkerDTO retrievedWorker = gson.fromJson(json, WorkerDTO.class);


        assertNotNull(retrievedWorker);
        assertEquals("Ella", retrievedWorker.getName());
        assertEquals(100000.0, retrievedWorker.getSalary(), 0.001);  // Use double for salary
    }

    @Test
     public void testCreateWorker_Success() throws Exception {
         Company company = new Company("MockedCompany");
         Qualification java = company.createQualification("Java");
         when(mockConnector.loadCompanyData()).thenReturn(company);
         controller.start();
         Thread.sleep(300);
 
         WorkerDTO workerDTO = new WorkerDTO("Alice", 75000, 0, new String[]{}, new String[]{"Java"});
         String requestBody = gson.toJson(workerDTO);
 
         String response = Request.post("http://localhost:" + PORT + "/api/workers/Alice")
                 .bodyString(requestBody, ContentType.APPLICATION_JSON)
                 .execute()
                 .returnContent()
                 .asString();
 
         assertEquals("OK", response);
 
         Set<Worker> workers = company.getEmployedWorkers();
         assertEquals(1, workers.size());
         Worker createdWorker = workers.iterator().next();
         assertEquals("Alice", createdWorker.getName());
         assertEquals(75000, createdWorker.getSalary(), 0.01);
         assertEquals(1, createdWorker.getQualifications().size());
         assertTrue(createdWorker.getQualifications().contains(java));
     }

    @Test
    public void testCreateProject_InvalidSize() throws Exception {
        Company company = new Company("MockedCompany");
        Qualification java = company.createQualification("Java");
        when(mockConnector.loadCompanyData()).thenReturn(company);

        controller.start();
        Thread.sleep(300);

        ProjectDTO projectDTO = new ProjectDTO();
        projectDTO.setName("InvalidProject");
        projectDTO.setSize(null); // Invalid size
        projectDTO.setQualifications(new String[]{"Java"});
        projectDTO.setStatus(ProjectStatus.PLANNED);
        projectDTO.setWorkers(new String[]{});
        projectDTO.setMissingQualifications(new String[]{});

        String requestBody = gson.toJson(projectDTO);

        org.apache.hc.client5.http.classic.methods.HttpPost post =
            new org.apache.hc.client5.http.classic.methods.HttpPost("http://localhost:" + PORT + "/api/projects/InvalidProject");
        post.setEntity(new org.apache.hc.core5.http.io.entity.StringEntity(requestBody, ContentType.APPLICATION_JSON));

        org.apache.hc.client5.http.impl.classic.CloseableHttpClient client =
            org.apache.hc.client5.http.impl.classic.HttpClients.createDefault();
        CloseableHttpResponse response = client.execute(post);

        int statusCode = response.getCode();
        String body = EntityUtils.toString(response.getEntity());

        client.close();

        assertEquals(HttpStatus.SC_INTERNAL_SERVER_ERROR, statusCode);
        assertEquals("KO", body);
    }

        

    @Test
    public void testCreateQualification() throws Exception {
        Company company = new Company("MockedCompany");
        when(mockConnector.loadCompanyData()).thenReturn(company);
        controller.start();
        Thread.sleep(300);

        String[] workers = {"bob"};
        QualificationDTO qualDTO = new QualificationDTO("test", workers);
        String requestBody = gson.toJson(qualDTO);

        String response = Request.post("http://localhost:" + PORT + "/api/qualifications/test")
        .bodyString(requestBody, ContentType.APPLICATION_JSON)
        .execute()
        .returnContent()
        .asString();

        assertEquals("OK", response);
        Qualification expected = new Qualification("test");
        assertTrue(company.getQualifications().contains(expected));
    }

    @Test
    public void testUnassignWorkerMockedCompany() throws Exception {
        Company company = new Company("MockedCompany");
        Qualification java = company.createQualification("Java");
        Set<Qualification> qualifications = new HashSet<>();
        qualifications.add(java);
        Project project = company.createProject("Codebase Cleanup Project", qualifications, ProjectSize.BIG);
        Worker worker = company.createWorker("Ralph", qualifications, 99999);
        company.assign(worker, project);
        when(mockConnector.loadCompanyData()).thenReturn(company);
        controller.start();
        Thread.sleep(300);

        assertTrue(project.getWorkers().contains(worker));
        assertTrue(worker.getProjects().contains(project));
        
        AssignmentDTO dto = new AssignmentDTO("Ralph", "Codebase Cleanup Project");
        String body = gson.toJson(dto);

        String response = Request.put("http://localhost:" + PORT + "/api/unassign")
        .bodyString(body, ContentType.APPLICATION_JSON)
        .execute()
        .returnContent()
        .asString();

        assertEquals("OK", response);
        assertFalse(project.getWorkers().contains(worker));
        assertFalse(worker.getProjects().contains(project));
        assertTrue(company.getAvailableWorkers().contains(worker));
        assertFalse(company.getAssignedWorkers().contains(worker));
    }

    @Test
    public void testAssignWorkerMockedCompany() throws Exception {
        Company company = new Company("MockedCompany");
        Qualification java = company.createQualification("Java");
        Set<Qualification> qualifications = new HashSet<>();
        qualifications.add(java);
        Project project = company.createProject("NASA Artemis Mission", qualifications, ProjectSize.SMALL);
        Worker worker = company.createWorker("Buzz", qualifications, 99999);
        when(mockConnector.loadCompanyData()).thenReturn(company);
        controller.start();
        Thread.sleep(300);

        assertFalse(project.getWorkers().contains(worker));
        assertTrue(company.getAvailableWorkers().contains(worker));
        
        AssignmentDTO dto = new AssignmentDTO("Buzz", "NASA Artemis Mission");
        String body = gson.toJson(dto);

        String response = Request.put("http://localhost:" + PORT + "/api/assign")
        .bodyString(body, ContentType.APPLICATION_JSON)
        .execute()
        .returnContent()
        .asString();

        assertEquals("OK", response);
        assertTrue(project.getWorkers().contains(worker));
        assertTrue(worker.getProjects().contains(project));
        assertTrue(company.getAssignedWorkers().contains(worker));
        assertTrue(company.getAvailableWorkers().contains(worker));
    }

    @Test
    public void testCreateProjectMockedCompany() throws Exception {
        Company company = new Company("MockedCompany");
        Qualification qual = company.createQualification("Java");
        when(mockConnector.loadCompanyData()).thenReturn(company);
        controller.start();
        Thread.sleep(300);

        String name = "test";
        ProjectSize projSize = ProjectSize.MEDIUM;
        ProjectStatus projStatus = ProjectStatus.ACTIVE;
        String[] workers = {"Bob"};
        String[] qualifications = {"Java"};
        String[] missingQualifications = {"Cpp"};

        ProjectDTO projDTO = new ProjectDTO(name, projSize, projStatus, workers, qualifications, missingQualifications);
        String requestBody = gson.toJson(projDTO);

        String response = Request.post("http://localhost:" + PORT + "/api/projects/test")
            .bodyString(requestBody, ContentType.APPLICATION_JSON)
            .execute()
            .returnContent()
            .asString();

        assertEquals("OK", response);
        Set<Qualification> quals = new HashSet<>();
        quals.add(qual);

        Project expected = new Project(name, quals, projSize);
        assertTrue(company.getProjects().contains(expected));
    }

    @Test
    public void testFinishProjectMockedCompany() throws Exception {
        Company company = new Company("MockedCompany");
        Qualification java = company.createQualification("Java");
        Set<Qualification> qualifications = new HashSet<>();
        qualifications.add(java);

        Project project = company.createProject("NASA Orion Mission", qualifications, ProjectSize.BIG);
        Worker worker = company.createWorker("Neil", qualifications, 200000);

        company.assign(worker, project);
        company.start(project);

        when(mockConnector.loadCompanyData()).thenReturn(company);
        controller.start();
        Thread.sleep(300);

        assertEquals(ProjectStatus.ACTIVE, project.getStatus());
        assertTrue(project.getWorkers().contains(worker));

        String name = "NASA Orion Mission";
        ProjectSize projSize = ProjectSize.BIG;
        ProjectStatus projStatus = ProjectStatus.ACTIVE;
        String[] quals = {"Java"};
        String[] workers = {"Neil"};
        String[] missingQualifications = {};

        ProjectDTO dto = new ProjectDTO(name, projSize, projStatus, workers, quals, missingQualifications);
        String body = gson.toJson(dto);

        String response = Request.put("http://localhost:" + PORT + "/api/finish")
            .bodyString(body, ContentType.APPLICATION_JSON)
            .execute()
            .returnContent()
            .asString();

        assertEquals("OK", response);
        assertEquals(ProjectStatus.FINISHED, project.getStatus());
        assertFalse(project.getWorkers().contains(worker));
        assertFalse(company.getAssignedWorkers().contains(worker));
        assertTrue(company.getAvailableWorkers().contains(worker));
    }

    @Test
    public void testStartProjectMockedCompany() throws Exception {
        Company company = new Company("MockedCompany");
        Qualification java = company.createQualification("Java");
        Set<Qualification> qualifications = new HashSet<>();
        qualifications.add(java);

        Project project = company.createProject("NASA Orion Mission", qualifications, ProjectSize.BIG);
        Worker worker = company.createWorker("Neil", qualifications, 200000.0);

        company.assign(worker, project);

        when(mockConnector.loadCompanyData()).thenReturn(company);
        controller.start();
        Thread.sleep(300);

        String name = "NASA Orion Mission";
        ProjectSize projSize = ProjectSize.BIG;
        ProjectStatus projStatus = ProjectStatus.PLANNED;
        String[] quals = {"Java"};
        String[] workers = {"Neil"};
        String[] missingQualifications = {};

        ProjectDTO dto = new ProjectDTO(name, projSize, projStatus, workers, quals, missingQualifications);
        String body = gson.toJson(dto);

        String response = Request.put("http://localhost:" + PORT + "/api/start")
            .bodyString(body, ContentType.APPLICATION_JSON)
            .execute()
            .returnContent()
            .asString();

        assertEquals("OK", response);
        assertEquals(ProjectStatus.ACTIVE, project.getStatus());
    }

}
