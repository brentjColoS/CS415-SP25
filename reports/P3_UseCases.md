<<<<< Use-Case-Base
<<# Frontend Use Case Tables

## Use Case 1: View Company Qualifications
**Precondition:** User is on the home screen of the application.

| Actor Action                    | System Response                                  |
|---------------------------------|--------------------------------------------------|
| Click on qualifications tab     | Frontend sends GET request to `/qualifications`  |
| View qualifications list        | Backend returns and UI displays qualifications   |
| Return to home page (optional)  | UI updates to home view                          |

**Postcondition:** User can see a list of company qualifications.

**Alternative Paths:**
- If the backend fails to respond, display an error message.
- If no qualifications exist, show an empty state message.

---

## Use Case 2: View Company Employed Workers
**Precondition:** User is on the home screen of the application.

| Actor Action                   | System Response                                 |
|--------------------------------|-------------------------------------------------|
| Click on workers tab           | Frontend sends GET request to `/workers`        |
| View table of workers          | Backend returns data; UI displays workers       |
| View empty table (if none)     | UI shows empty state message                    |
| Return to view from other page | UI updates to previous state                    |

**Postcondition:** User can see all employed workers in the company.

**Alternative Paths:**
- If the backend request fails, display an error message.
- If no workers exist, show an empty table with a note like "No workers found."

---

## Use Case 3: View Company Projects
**Precondition:** User is on the home screen of the application.

| Actor Action               | System Response                                |
|----------------------------|------------------------------------------------|
| Click on projects tab      | Frontend sends GET request to `/projects`      |
| View project list          | Backend returns data; UI displays projects     |
| View empty table (if none) | UI shows empty state message                   |
| Return to projects tab     | UI updates and displays current project list   |

**Postcondition:** User can see a list of all company projects.

**Alternative Paths:**
- If no projects are found, UI displays a message like “No projects available.”
- If network fails, show appropriate error message.

---

## Use Case 4: View Qualification Details
**Precondition:** User is on the home screen of the application.

| Actor Action                     | System Response                                          |
|----------------------------------|----------------------------------------------------------|
| Select qualification from list   | Frontend sends GET request to `/qualifications/:name`    |
| Backend returns qualification    | UI displays description and related workers              |

**Postcondition:** User sees qualification description and linked workers.

**Alternative Paths:**
- If qualification doesn't exist, display “Qualification not found.”
- If workers list is empty, show “No workers hold this qualification.”

---

## Use Case 5: View Worker Details
**Precondition:** User is on the home screen of the application.

| Actor Action              | System Response                                              |
|---------------------------|--------------------------------------------------------------|
| Click on a worker name    | Frontend sends GET request to `/workers/:name`               |
| Backend returns worker    | UI displays salary, workload, projects, and qualifications   |
| Navigate back to list     | UI updates to previous view                                  |

**Postcondition:** User can see detailed information for a selected worker.

**Alternative Paths:**
- If the worker is not found, show a "Worker not found" error.
- If any worker data is incomplete, UI should still load with placeholders.

---

## Use Case 6: View Project Details
**Precondition:** User is on the home screen of the application.

| Actor Action                 | System Response                                                                 |
|------------------------------|---------------------------------------------------------------------------------|
| Select a project from list   | Frontend sends GET request to `/projects/:name`                                 |
| Backend returns project info | UI displays name, size, status, employees, required and missing qualifications  |

**Postcondition:** User can inspect detailed project information.

**Alternative Paths:**
- If the project doesn’t exist, show a not-found error.
- If any required qualifications are missing, display them clearly in red.

---

## Use Case 7: Create New Qualification
**Precondition:** User is on the home screen of the application.

| Actor Action                   | System Response                                  |
|--------------------------------|--------------------------------------------------|
| Fill form with name and desc   | Frontend sends POST request to `/qualifications` |
| Backend creates qualification  | UI updates to include new qualification          |

**Postcondition:** Qualification is stored and viewable via list.

**Alternative Paths:**
- If the name or description field is empty, UI shows form validation error.
- If the backend rejects the request, show an error and retry option.

---

## Use Case 8: Create New Worker
**Precondition:** User is on the home screen of the application.

| Actor Action                              | System Response                                      |
|-------------------------------------------|------------------------------------------------------|
| Click on workers tab                      | UI updates to worker view                            |
| Enter worker name, salary, qualifications | Form fields populated                                |
| Click "Create Worker"                     | Frontend sends POST request to `/workers`            |
| Backend creates new worker                | UI updates with new worker in list                   |
| Cancel form (optional)                    | No changes made; UI remains on page                  |
| Invalid input (e.g. blank or negative)    | UI displays validation error                         |

**Postcondition:** Worker is added and viewable in the company system.

**Alternative Paths:**
- If name or salary fields are invalid, prevent submission and show error.
- If backend rejects due to duplicate name, display a user-friendly message.

---

## Use Case 9: Create New Project
**Precondition:** User is on the home screen of the application.

| Actor Action                         | System Response                                      |
|--------------------------------------|------------------------------------------------------|
| Click on "Create Project"            | UI displays project form                             |
| Enter name, size, and qualifications | Data captured in form fields                         |
| Submit project                       | Frontend sends POST request to `/projects`           |
| Backend creates project              | UI updates with new project listed                   |

**Postcondition:** New project is stored and listed.

**Alternative Paths:**
- If required fields are missing, disable submit button and show error.
- If backend fails, display error and retain user input in the form.

---

## Use Case 10: Assign Worker
**Precondition:** User is on the home screen of the application.

| Actor Action                                | System Response                                                    |
|---------------------------------------------|--------------------------------------------------------------------|
| Select worker and project, click assign     | Frontend sends PUT request to `/projects/:name/assign/:workerName` |
| Backend assigns worker                      | UI updates project and worker details                              |

**Postcondition:** Worker is assigned to selected project.

**Alternative Paths:**
- If worker lacks required qualification, prevent assignment and show message.
- If already assigned, disable action or show "Already assigned" notice.

---

## Use Case 11: Unassign Worker
**Precondition:** User is on the home screen of the application.

| Actor Action                                  | System Response                                                      |
|-----------------------------------------------|----------------------------------------------------------------------|
| Click unassign on project/worker              | Frontend sends PUT request to `/projects/:name/unassign/:workerName` |
| Backend unassigns worker                      | UI updates project and worker details                                |

**Postcondition:** Worker is unassigned from selected project.

**Alternative Paths:**
- If worker is not assigned to project, show an error or disable option.
- If unassigning causes project to suspend, reflect that in the UI.

---

## Use Case 12: Start Project
**Precondition:** User is on the home screen of the application.

| Actor Action           | System Response                                       |
|------------------------|-------------------------------------------------------|
| Click "Start Project"  | Frontend sends PUT request to `/projects/:name/start` |
| Backend updates project| UI updates project status to "Active"                 |

**Postcondition:** Project status is updated to active.

**Alternative Paths:**
- If project has missing qualifications or unassigned roles, block action.
- If project already started, disable or hide “Start” option.

---

## Use Case 13: Finish Project
**Precondition:** User is on the home screen of the application.

| Actor Action            | System Response                                        |
|-------------------------|--------------------------------------------------------|
| Click "Finish Project"  | Frontend sends PUT request to `/projects/:name/finish` |
| Backend finishes project| UI updates project status to "Finished"                |

**Postcondition:** Project is marked as finished.

**Alternative Paths:**
- If no workers are assigned, block action and notify user.
- If already finished, disable or remove the “Finish” button.
=======

---

## Use Case 14: Create New Qualification
**Precondition:** User is on the home screen of the application.

| Actor Action                  | System Response                                        |
|-------------------------------|--------------------------------------------------------|
| Click on Qualifications tab   | UI displays Qualification form                         |
| Enter Qualification name      | Data captured in form fields                           |
| Submit Qualification          | Frontend sends POST request to `/qualifications/:name` |
| Backend creates qualification | UI updates with new Qualification in list              |

**Postcondition:** New Qualification is created in Company

**Alternative Paths:**
- If missing or invalid name, submit fails and error message
- If Qualification already exists, submit fails and error message
- If backend fails, display error and retain user input in the form.
=======

---
