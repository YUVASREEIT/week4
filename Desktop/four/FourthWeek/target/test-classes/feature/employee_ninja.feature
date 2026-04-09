@emp
Feature: CRUD operations on employee

Background:
Given Base URI is set for emp

Scenario Outline: Full CRUD flow

When I send POST request with "<designation>", "<dob>", "<email>", "<empName>", <experience>, "<mobileNo>", "<project>", "<role>", "<username>"
Then We validate the status code 201

When I send GET request to fetch employee
Then We validate the status code 200

When I send PUT request with "<designation>", "<dob>", "<email>", "<empName>", <experience>, "<mobileNo>", "<project>", "<role>", "<username>"
Then We validate the status code 200

When I send DELETE request to delete employee
Then We validate the status code 204

Examples:
| designation | dob        | email            | empName    | experience | mobileNo   | project    | role  | username   |
| Tester      | 12/05/2000 | subha@gmail.com  | Subha      | 2          | 9876543210 | Banking    | user  | erbha01    |
| HR          | 23/08/1998 | madhu@gmail.com  | Madhumitha | 3          | 9123456780 | Healthcare | user  | qbg2    |
| QA          | 15/01/1995 | mannhh@gmail.com | Karthika   | 5          | 9988776655 | Finance    | Admin | jwsd3 |