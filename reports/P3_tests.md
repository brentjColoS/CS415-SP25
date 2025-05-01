Test Scenarios
Use Case: View Company Projects

Test: Get all projects
Description: Fetch the list of company projects and verify they are sorted by name.
Input: API returns projects: [{ name: "Website Redesign", size: "LARGE", status: "IN_PROGRESS", workers: ["Sarah", "Mike"], qualifications: ["React", "CSS"] }, { name: "Inventory System", size: "MEDIUM", status: "PLANNED", workers: ["Emma"], qualifications: ["SQL", "Java"] }]
Action: Call getProjects()
Outcome: Returns projects sorted by name: [{ name: "Inventory System", size: "MEDIUM", status: "PLANNED", workers: ["Emma"], qualifications: ["SQL", "Java"] }, { name: "Website Redesign", size: "LARGE", status: "IN_PROGRESS", workers: ["Sarah", "Mike"], qualifications: ["React", "CSS"] }]


Test: Handle empty project list
Description: Check behavior when no projects exist.
Input: API returns an empty list: []
Action: Call getProjects()
Outcome: Returns an empty array: []


Test: Handle server error
Description: Verify error handling when the server is unreachable.
Input: API throws an error (e.g., "Failed to connect to server")
Action: Call getProjects()
Outcome: Rejects with error message: "Failed to connect to server"


// worker test

Test : Create a new worker
Description: Successfully create a new worker with name, salary, and qualifications.
Input: Name: "bobby", Salary: 55000, Qualifications: "React, SQL"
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