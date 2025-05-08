package edu.colostate.cs415.server;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.logging.Logger;

import com.google.gson.Gson;

import edu.colostate.cs415.db.DBConnector;
import edu.colostate.cs415.dto.AssignmentDTO;
import edu.colostate.cs415.dto.ProjectDTO;
import edu.colostate.cs415.dto.QualificationDTO;
import edu.colostate.cs415.dto.WorkerDTO;
import edu.colostate.cs415.model.Company;
import edu.colostate.cs415.model.Project;
import edu.colostate.cs415.model.Qualification;
import edu.colostate.cs415.model.Worker;
import spark.Request;
import spark.Response;
import spark.Spark;
import static spark.Spark.after;
import static spark.Spark.exception;
import static spark.Spark.get;
import static spark.Spark.options;
import static spark.Spark.path;
import static spark.Spark.port;
import static spark.Spark.post;
import static spark.Spark.put;
import static spark.Spark.redirect;



public class RestController {

    private static Logger log = Logger.getLogger(RestController.class.getName());
    private static String OK = "OK";
    private static String KO = "KO";


    private DBConnector dbConnector;
    private Company company;
    private Gson gson;


    public RestController(int port, DBConnector dbConnector) {
        port(port);
        this.dbConnector = dbConnector;
        gson = new Gson();
    }


    public void start() {
        // Load data from DB
        company = dbConnector.loadCompanyData();


        // Redirect
        redirect.get("/", "/helloworld");


        // Logging
        after("/*", (req, res) -> logRequest(req, res));
        exception(Exception.class, (exc, req, res) -> handleException(exc, res));


        // Hello World
        get("/helloworld", (req, res) -> helloWorld());


        // API
        path("/api", () -> {
            // Enable CORS
            options("/*", (req, res) -> optionsCORS(req, res));
            after("/*", (req, res) -> enableCORS(res));


            // Qualifications
            path("/qualifications", () -> {
                get("", (req, res) -> getQualifications(), gson::toJson);
                get("/:description", (req, res) -> getQualification(req.params("description")),
                        gson::toJson);
                post("/:description", (req, res) -> createQualification(req));
            });


            path("/workers", () -> {
                get("", (req, res) -> getWorkers(), gson::toJson);
                get("/:name", (req, res) -> getWorker(req.params("name")),
                        gson::toJson);
                post("/:name", (req, res) -> createWorker(req));
            });


            path("/projects", () -> {
                get("", (req, res) -> getProjects(), gson::toJson);
                get("/:name", (req, res) -> getProject(req.params("name")),
                        gson::toJson);
                post("/:name", (req, res) -> createProject(req));
            });

            put("/start", (req, res) -> startProject(req)); // Do these need to be put into their own paths?, no read the assignment page api/start not api/company/start
            put("/unassign", (req, res) -> unassignWorker(req));
            put("/assign", (req, res) -> assignWorker(req));
            put("/finish", (req, res) -> finishProject(req));    
        });
    }


    public void stop() {
        Spark.stop();
    }


    private String helloWorld() {
        return "Hello World!";
    }


    private QualificationDTO[] getQualifications() { //COMPLETE
			List<QualificationDTO> dtoList = new ArrayList<>();
			for (Qualification qual : company.getQualifications()) {
				QualificationDTO dto = qual.toDTO();
				if (dto != null) {
					dtoList.add(dto);
				}
			}
			return dtoList.toArray(new QualificationDTO[0]);
    }
    

    private QualificationDTO getQualification(String description) { //COMPLETE
        for (Qualification qual : company.getQualifications()) {
            if (qual.toString().equals(description)) {
                return qual.toDTO();
            }
        }
        return null;
    }


    private String createQualification(Request request) { //COMPLETE
      QualificationDTO assignmentDTO = gson.fromJson(request.body(), QualificationDTO.class);
      if (request.params("description").equals(assignmentDTO.getDescription())) {
        company.createQualification(assignmentDTO.getDescription());
      } else
        throw new RuntimeException("Qualification descriptions do not match.");
      return OK;
    }


    private WorkerDTO[] getWorkers() { // COMPLETE
        Set<Worker> workers = company.getEmployedWorkers();
        WorkerDTO[] assignmentDTOs = new WorkerDTO[workers.size()];
        Iterator<Worker> iterator = workers.iterator();
        for (int i = 0; i < workers.size(); i++){
            assignmentDTOs[i] = iterator.next().toDTO();
        }
        return assignmentDTOs;
    }


    private WorkerDTO getWorker(String name) { //COMPLETE
        WorkerDTO assignmentDTO = new WorkerDTO();
        Set<Worker> workers = company.getEmployedWorkers();
        for(Worker worker : workers){
            if(worker.getName().equals(name)){
                assignmentDTO = worker.toDTO();
                return assignmentDTO;
            }
        }
        throw new RuntimeException("Worker name is not in Company.");
    }


    private String createWorker(Request request) { //COMPLETE
        WorkerDTO assignmentDTO = gson.fromJson(request.body(), WorkerDTO.class);
        if (request.params("name").equals(assignmentDTO.getName())) {
            String[] qualificationStrings = assignmentDTO.getQualifications();
            Set<Qualification> qualifications = company.getQualifications();
            Set<Qualification> workerQualifications = new HashSet<>();
    
            for (String qualificationString : qualificationStrings) {
                for (Qualification q : qualifications) {
                    if (q.toString().equals(qualificationString)) {
                        workerQualifications.add(q);
                        break;
                    }
                }
            }
    
            company.createWorker(assignmentDTO.getName(), workerQualifications, assignmentDTO.getSalary());
        } else
            throw new RuntimeException("Worker failed to create.");
        return OK;
    }    
    

    private ProjectDTO[] getProjects() { // COMPLETE
        Set<Project> projects = company.getProjects();
        ProjectDTO[] assignmentDTOs = new ProjectDTO[projects.size()];
        Iterator<Project> iterator = projects.iterator();
        for (int i = 0; i < projects.size(); i++){
            assignmentDTOs[i] = iterator.next().toDTO();
        }
        return assignmentDTOs;
    }


    private ProjectDTO getProject(String name) { //COMPLETE
        ProjectDTO assignmentDTO = new ProjectDTO();
        Set<Project> projects = company.getProjects();
        for(Project project : projects){
            if(project.getName().equals(name)){
                assignmentDTO = project.toDTO();
            }
        }
        return assignmentDTO;
    }


    private String createProject(Request request) {
        ProjectDTO assignmentDTO = gson.fromJson(request.body(), ProjectDTO.class);
        if (request.params("name").equals(assignmentDTO.getName())) {
            String[] qualificationStrings = assignmentDTO.getQualifications();
            Set<Qualification> qualifications = company.getQualifications();
            Set<Qualification> projectQualifications = new HashSet<>();
            for (String qualificationString : qualificationStrings) {
                Qualification temp = new Qualification(qualificationString);
                if (qualifications.contains(temp)) {
                    projectQualifications.add(temp);
                }
            }
            // Validate project size
            if (assignmentDTO.getSize() == null) {
                throw new RuntimeException("Invalid project size");
            }
            company.createProject(assignmentDTO.getName(), projectQualifications, assignmentDTO.getSize());
        } else {
            throw new RuntimeException("Project failed to create."); // Corrected error message "project" instead of "worker"
        }
        return OK;
    }


    private String startProject(Request request) {//COMPLETE
        ProjectDTO dto = gson.fromJson(request.body(), ProjectDTO.class);
    
        if (dto.getName() == null || dto.getName().isEmpty()) {
            throw new RuntimeException("Missing Project name");
        }
    
        Project target = null;
        for (Project p : company.getProjects()) {
            if (p.getName().equals(dto.getName())) {
                target = p;
                break;
            }
        }
    
        if (target == null) {
            throw new RuntimeException("Project not found.");
        }
    
        company.start(target);
        return OK;
    }


    private String unassignWorker(Request request){
        AssignmentDTO dto = gson.fromJson(request.body(), AssignmentDTO.class);
        Worker worker = null;
        for (Worker w : company.getEmployedWorkers()){
            if ( w.getName().equals(dto.getWorker())){
                worker = w;
                break;
            }
        }
        if (worker == null){
            throw new RuntimeException("Can't find worker");
        }
        
        Project project = null;
        for( Project p : company.getProjects()){
            if(p.getName().equals(dto.getProject())){
                project = p;
                break;
            }
        }
        if (project == null){
            throw new RuntimeException("Project not found");
        }
        company.unassign(worker, project);
        return OK;
    }
    

    private String assignWorker(Request request){
        AssignmentDTO dto = gson.fromJson(request.body(), AssignmentDTO.class);
        Worker worker = null;
        for (Worker w : company.getEmployedWorkers()){
            if ( w.getName().equals(dto.getWorker())){
                worker = w;
                break;
            }
        }
        if (worker == null){
            throw new RuntimeException("Can't find worker");
        }
        
        Project project = null;
        for( Project p : company.getProjects()){
            if(p.getName().equals(dto.getProject())){
                project = p;
                break;
            }
        }
        if (project == null){
            throw new RuntimeException("Project not found");
        }
        company.assign(worker, project);
        return OK;
    }

    
    private String finishProject(Request request) {
        ProjectDTO dto = gson.fromJson(request.body(), ProjectDTO.class);
    
        if (dto.getName() == null) {
            throw new RuntimeException("Missing project name");
        }
    
        Project project = null;
        for (Project p : company.getProjects()) {
            if (p.getName().equals(dto.getName())) {
                project = p;
                break;
            }
        }
    
        if (project == null) {
            throw new RuntimeException("Project not found");
        }
    
        company.finish(project);
        return OK;
    }
    

    // Logs every request received
    private void logRequest(Request request, Response response) {
        log.info(request.requestMethod() + " " + request.pathInfo() + "\nREQUEST:\n" + request.body() + "\nRESPONSE:\n"
                + response.body());
    }


    // Exception handling
    private void handleException(Exception exception, Response response) {
        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);
        exception.printStackTrace();
        exception.printStackTrace(pw);
        log.severe(sw.toString());
        response.body(KO);
        response.status(500);
    }


    // Enable CORS
    private void enableCORS(Response response) {
        response.header("Access-Control-Allow-Origin", "*");
    }


    // Enable CORS
    private String optionsCORS(Request request, Response response) {
        String accessControlRequestHeaders = request.headers("Access-Control-Request-Headers");
        if (accessControlRequestHeaders != null)
            response.header("Access-Control-Allow-Headers", accessControlRequestHeaders);


        String accessControlRequestMethod = request.headers("Access-Control-Request-Method");
        if (accessControlRequestMethod != null)
            response.header("Access-Control-Allow-Methods", accessControlRequestMethod);
        return OK;
    }
}