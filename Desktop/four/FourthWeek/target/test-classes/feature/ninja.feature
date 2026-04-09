#author: Subha

Feature: Create Project using Data Driven Testing 

Scenario Outline: Create multiple projects
 
 Given base url is set for project
 When I send POST request with "<createdBy>" "<projectName>" "<status>" <teamSize>
 Then validate status Code as 201 for project
 
 Examples:

 |createdBy | projectName | status    | teamSize |
 |subha      | de_pro1  | OnGoing   |   0      |
 |subha     | de_pro2  | Completed |   0      |
 |subha     | de_pro3  | OnGoing   |   0      |
 |subha      | de_pro4  | Created   |   0      |
 |subha      | de_pro5  | OnGoing   |   0      |