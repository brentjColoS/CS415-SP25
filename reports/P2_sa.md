# P2 Static Analysis Reports/Improvements
#### Contents
1. Initial PMD Report
2. What we fixed/reflection (PMD)
3. Final PMD Report
4. Initial Spotbugs Report
5. What we fixed/reflection (Spotbugs)
6. Final Spotbugs Report


## Initial PMD Report
![Initial PMD Report](report-images/P2InitialPMD.PNG)

## What we fixed/reflection (PMD)
There were multiple unnecessary imports which were easy fixes. Partially through the project we also used this tool to identify extraneous/useless parenthesis in one of our classes, which was also an easy fix. We were told not to modify ProjectSize.java, so that error will stay. The empty if statements in Company are used similar to 'pass' in Python. We could add a lone semicolon in between, but it's functionally the same so we chose not to do anything. The "issues" with the RestController.java class in the final report seem to be very very minor, so they have been put in the icebox for the time being.

## Final PMD Report
![Final PMD Report](report-images/P2FinalPMD.png)

## Initial Spotbugs Report
The full text dump for our initial spotbugs run is available in (reports/report-images/P2initial_spotbugs_textdump.txt).  
![Initial Spotbugs Report](report-images/P2SpotbugsInitial.PNG)

## What we fixed/reflection (Spotbugs)
We had some issues getting Spotbugs up and running at the beginning of the sprint because we had issues picking the correct version. We finally found a version that worked and used that for our initial report, off of which we based most of our attempts to fix the bugs. Fortunately, Professor Ghosh was gracious enough to point out in our teams channel that we were using an incorrect version and pointed us to the correct version. This was unfortunately after we had done some of our fixes, and running it with the updated version yielded even more bugs to be fixed. We were still able to fix most of the bugs that were in our control and we lowered the number of bugs from 44 (plus the extras we got from fixing the version, ~20) down to 29. Most of the remaining bugs are with classes we were instructed not to touch, primarily the DTO classes. We learned interesting things from using this tool, such as the importance of obfuscating the content returned by getters to improve security.

## Final spotbugs Report
The full text dump for our final spotbugs run is available in (reports/report-images/P2final_spotbugs_textdump.txt).  
![Final Spotbugs Report](report-images/P2SpotbugsInitial.PNG)