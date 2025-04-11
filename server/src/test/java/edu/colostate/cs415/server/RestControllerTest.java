package edu.colostate.cs415.server;

import com.google.gson.Gson;
import edu.colostate.cs415.db.DBConnector;
import edu.colostate.cs415.dto.ProjectDTO;
import edu.colostate.cs415.dto.QualificationDTO;
import edu.colostate.cs415.dto.WorkerDTO;
import edu.colostate.cs415.model.Company;
import edu.colostate.cs415.model.Qualification;
import edu.colostate.cs415.model.Worker;
import edu.colostate.cs415.model.Project;
import edu.colostate.cs415.model.ProjectSize;

import org.apache.hc.client5.http.fluent.Request;
import org.junit.*;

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
        mockConnector = mock(DBConnector.class);
        controller = new RestController(PORT, mockConnector);
    }

    @AfterClass 
    public static void tearDown() {
        controller.stop();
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

        verify(mockConnector, times(3)).loadCompanyData();

       
    }

}
