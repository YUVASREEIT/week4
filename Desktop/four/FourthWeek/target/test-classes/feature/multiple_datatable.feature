#Author Subha

@multi
Feature:CRUD ops on multiple data table

Background:
Given Base URI is set for multiple data table

Scenario:Creating project with data table multiple data

 When I send POST request with project details
    | createdBy |  projectName | status |teamSize  |
    | starkov  | folded      | Created | 0    |
    | starkov  | folded      | Completed | 0    |
    | starkov  | folded     | Created | 0    |
    | starkov  | folded       | Completed | 0    |
  Then response status code should be 201 for data multi