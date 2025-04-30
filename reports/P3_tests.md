Test Scenarios
Use Case 3: View Company Projects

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



