# P2 Mutation Reports/Reflection
#### Contents
1. Initial Coverage Table
2. Initial Coverage Screenshot
3. Final Coverage Table
4. Final Coverage Screenshot
5. Reflection

## Initial Coverage Table
| Class | Line Coverage | Mutation Coverage | Test Strength |
| -------- | -------- | -------- | -------- |
| Total | 258/289 (89%) | 137/174 (79%) | 137/156 (88%) |
| Company | 98/117 (84%) | 64/67 (84%) | 64/68 (94%) |
| Project | 56/60 (93%) | 33/41 (80%) | 33/36 (92%) |
| ProjectSize | 6/7 (86%) | 1/1 (100%) | 1/1 (100%) |
| Qualification | 28/29 (97%) | 13/15 (87%) | 13/14 (93%) |
| Worker | 70/76 (92%) | 26/41 (63%) | 26/37 (70%) |

## Initial Coverage Screenshot
![EvoSuite Generation/Run Proof](report-images/P2InitialMutationAnalysis.PNG)

## Final Coverage Table
| Class | Line Coverage | Mutation Coverage | Test Strength |
| -------- | -------- | -------- | -------- |
| Total | 258/289 (87%) | 137/172 (80%) | 137/152 (90%) |
| Company | 105/127 (83%) | 70/82 (85%) | 70/74 (95%) |
| Project | 56/59 (95%) | 26/33 (79%) | 26/29 (90%) |
| ProjectSize | 6/7 (86%) | 1/1 (100%) | 1/1 (100%) |
| Qualification | 28/29 (97%) | 14/15 (93%) | 14/14 (100%) |
| Worker | 63/73 (86%) | 26/41 (63%) | 26/34 (76%) |

## Final Coverage Screenshot
![EvoSuite Generation/Run Proof](report-images/P2FinalMutationAnalysis.PNG)

## Reflection
Starting out, we had pretty good mutation coverage. We went through and changed our tests so they would kill more mutants, which raised our mutation score. This helped us discover a few bugs we hadn't found yet, as well as making our implementation and test suite more robust. However, we were unable to discover why PIT claimed that certain lines weren't covered in our mutation testing. The Jacoco tool claims that the lines are covered, and when we changed our codebase to reflect a few of the mutations out of curiousity, our tests would always kill those mutants. This proves that the lines were covered, but the tool didn't give us credit for it. We brought this issue to one of the TAs as well as Professor Ghosh, and we were collectively unable to figure out what was wrong. As a result, our line coverage did not improve very much, or in some cases even went down.