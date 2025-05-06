Use Case Name: View company qualifications
Summary: User views a list of all qualifications within a given company
Actor: User of company management platform
Precondition: User on home page of application
Description:
- Start on home screen
- Click on qualifications tab
- View all present qualifications within company
Alternatives:
- Can return to home after viewing qualifications to restart process
Postcondition: User can see list of company qualifications

Use Case Name: View company qualification details
Actor: User of company management platform
Precondition: User on Qualifications Tab
Description:
- Start on Qualifications tab
- Click on a listed qualification
- Qualification expands to show workers that have that qualification.

Alternatives:  
- If the user clicks on another qualification, the previously expanded qualification collapses, and the new one expands.  
- The user can return to the home page or navigate to another tab without affecting the expanded state.  

Postcondition:  
- The user can see the details of the selected qualification, including the list of workers associated with it.  



Use Case Name: View company employed workers
Summary: User views a list of all employed workers within a given company
Actor: User of company management platform
Precondition: User on home page of application
Description:
- Start on home screen
- Click on workers tab
- View table containing employed workers
Alternatives:
- If no employed workers, show empty table
- If user returns to another page after workers tab, can return back to view
Postcondition: User can see a list of all employed workers in company

Use Case Name: View company projects
Summary: User views a list of all company projects
Actor: User of company management platform
Precondition: User on home page of application
Description:
- Start on home screen
- Click on projects tab
- View table containing all company projects
Alternatives:
- If no projects, show empty table
- If user returns to another page after projects tab, can return back to view
Postcondition: User can see a list of all company projects

Use Case Name: Create new worker
Summary: User creates a new worker record in the company system
Actor: User of company management platform
Precondition: User on home page of application
Description:
- Start on home screen
- Click on workers tab
- Enter worker name in input box
- Enter salary in input box
- Enter qualifications in input box
- Click “Create Worker” button
- See confirmation or updated worker list showing new entry
Alternatives:
- If user cancels the process, no worker is created and they remain on the page
- If salary is negative or invalid, show error
- If required fields are blank, show error
Postcondition: New worker is added to the company’s employed workers list

Use Case Name: View worker detail
Summary: User views workers information
Actor: User of company management platform
Precondition: User on home page of application
Description:
- Start on home screen
- Click on workers tab
- View Worker information from display table
Alternatives:
- If no workers, show empty table
- If user navigates away from detail view, they can return by click worker page
Postcondition: User can see all available details of current workers.