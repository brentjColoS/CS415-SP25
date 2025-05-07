Test Scenarios
Use Case: View Company Projects

Test: Get all projects
Description: Fetch the list of company projects and verify they are sorted by name.
Input: API returns projects: [{ name: "Website Redesign", size: "LARGE", status: "IN_PROGRESS", workers: ["Sarah", "Mike"], qualifications: ["React", "CSS"] }, { name: "Inventory System", size: "MEDIUM", status: "PLANNED", workers: ["Emma"], qualifications: ["SQL", "Java"] }]
Action: Call getProjects()
Outcome: Returns projects sorted by name: [{ name: "Inventory System", size: "MEDIUM", status: "PLANNED", workers: ["Emma"], qualifications: ["SQL", "Java"] }, { name: "Website Redesign", size: "LARGE", status: "IN_PROGRESS", workers: ["Sarah", "Mike"], qualifications: ["React", "CSS"] }]

Test: Create New Project
Description: Input values for a new project (name, required qualifications, and size of project). Then, create that project within the company.
Input: Form Submits projectData: { name: "Test", qualifications: ["React", "CSS"], size: "SMALL" }
Action: Call createProject(projectData), Call getProjects()
Outcome: Returns projects sorted by name: [{ name: "Test", size: "SMALL", status: "PLANNED", workers: [], qualifications: ["React", "CSS"] }]

Test: Handle empty worker list
Description: Check behavior when no workers are assigned to a project.
Input: Form Submits projectData: { name: "Test", qualifications: ["React", "CSS"], size: "SMALL" }
Action: Call createProject(projectData), Call getProjects()
Outcome: Returns projects sorted by name: [{ name: "Test", size: "SMALL", status: "PLANNED", workers: [], qualifications: ["React", "CSS"] }]


Test: Handle empty project list
Description: Check behavior when no projects exist.
Input: API returns an empty list: []
Action: Call getProjects()
Outcome: Returns an empty array: []

Test: Finish project success
Description: Mark a project as finished and verify the status is updated.
Input: Project name: "Website Redesign"
Action: Call finishProject("Website Redesign"), Call getProjects()
Outcome: Returns projects with updated status: [{ name: "Website Redesign", size: "LARGE", status: "FINISHED", workers: [], qualifications: ["React", "CSS"] }] 

on success unasign all worker from that project.

Test: Finish project not in system
Description: Try finishing a project that is not in the company’s project list.
Input:
Project: { name: "Unknown Project", status: [], workers: [] }
Action: Call finish(project)
Outcome:
Throws IllegalArgumentException with message: "Project not found"

Test: Finish suspended project
Description: Try finishing a project that is already marked as SUSPENDED (no change happens).
Input: Project name: "Website Redesign" (status: SUSPENDED, workers: ["Sarah", "Minny"])
Action: Call finishProject("Website Redesign"), Call getProjects()
Outcome: Returns projects unchanged: [{ name: "Website Redesign", size: "LARGE", status: "SUSPENDED", workers: ["Sarah", "Minny"], qualifications: ["React", "CSS"] }]

Test: Finish already finished project
Description: Try finishing a project that is already marked as FINISHED (no change happens).
Input: Project name: "Website Redesign" (status: FINISHED)
Action: Call finishProject("Website Redesign"), Call getProjects()
Outcome: Returns projects unchanged: [{ name: "Website Redesign", size: "LARGE", status: "FINISHED", workers: [], qualifications: ["React", "CSS"] }]

finished project must don't have any worker inside before we call

Test: Handle server error
Description: Verify error handling when the server is unreachable.
Input: API throws an error (e.g., "Failed to connect to server")
Action: Call getProjects()
Outcome: Rejects with error message: "Failed to connect to server"

Worker test

Test : Create a new worker
Description: Successfully create a new worker with name, salary, and qualifications.
Input: Name: "bobby", Salary: 55000, Qualifications: "React, SQL"
Action: Submit the create worker form
Outcome: API returns success; alert shows “Worker created successfully!”; 

Test: Create a new worker with large salary
Description: Successfully create a new worker with name, very large salary, and qualifications.
Input: Name: "Bobby", Salary: 9999999, Qualifications: "React, SQL"
Action: Submit the create worker form
Outcome: API returns success; alert shows “Worker created successfully!”;

Test : Handle missing name or salary
Description: Check that the system blocks worker creation if name or salary is missing.
Input: Leave name or salary empty in the form
Action: Submit the create worker form
Outcome: Alert shows “Need name and salary.”; no API call is made.

Test : Assign worker to project
Description: Assign a worker to a project using project ID.
Input: Select worker “Alice”; enter Project ID: 123
Action: Click “Assign to Project”
Outcome: API returns success; alert shows “Assigned.”

Test : Handle missing project ID on assignment
Description: Check that assignment fails if no project ID is entered.
Input: Leave Project ID blank; select worker “Alice”
Action: Click “Assign to Project”
Outcome: Alert shows “Need project ID”; no API call is made.

Test : Handle API failure on worker creation
Description: Verify error handling when API fails during worker creation.
Input: Name: "Alex", Salary: 200, Qualifications: "React, SQL"; API returns error
Action: Submit the create worker form
Outcome: Alert shows “Failed to create worker.”

Test : Assign worker with invalid project
Description: Check that non-numeric project IDs are caught.
Input: Select worker “Tommy”; enter Project “ABC”
Action: Click “Assign to Project”
Outcome: alert shows “Invalid project ID”;

Test: Assign worker with multiple qualifications to project
Description: Successfully assign a worker who has multiple qualifications to a project using project ID.
Input: Select worker “Charlie” (qualifications: React, SQL, Java, Python, Ruby, C++); enter Project ID: 456
Action: Click “Assign to Project”
Outcome: API returns success; alert shows “Assigned.”

Test: Unassign worker from project
Description: Unassign a worker from a project using project ID.
Input: Select worker “Aimie”; enter Project ID: 123
Action: Click “Unassign from Project”
Outcome: API returns success; alert shows “Unassigned.”

Test : Unassign with missing project ID
Description: Check behavior when no project ID is entered.
Input: Leave Project ID blank; select worker “Alice”
Action: Click Unassign from Project
Outcome: Alert shows “Need project ID”; 

Test : Unassign from non assigned project
Description: Try unassigning a worker from a project they’re not assigned to.
Input: Select worker “Charlie”; enter Project ID: 9998889999888 
Action: Click Unassign from Project
Outcome: API returns error; alert shows “Failed to unassign.”

Test : Unassign with invalid project ID
Description: Verify system blocks non-numeric project IDs.
Input: Select worker “Bob”; enter Project ID: “ABCabcEFGefgjaasiawdi”
Action: Click Unassign from Project
Outcome: Alert shows “Invalid project ID”; no API call is made.

end of unassign

Manage Qualifications

Test: Create a new skill 
Description: Successfully create a new skill for worker assignments. 
Input: Skill name: "Java" 
Action: Submit the create qualification form 
Outcome: API returns success; alert shows “Skill created successfully!”

Test: Handle duplicate skill 
Description: Check that the system blocks creating a skill that already exists. 
Input: Skill name: "Java" (already exists) 
Action: Submit the create qualification form 
Outcome: Alert shows “Skill already exists.” and API call fails.

Test: Handle empty skill name 
Description: Check that the system blocks creating a skill with an empty name. 
Input: Skill name: "" (empty) 
Action: Submit the create qualification form 
Outcome: Alert shows “Skill name cannot be empty.” and no API call is made.

