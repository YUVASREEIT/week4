#Author Subha sree
Feature: CRUD operations on ninja_hrm
Scenario: Perform CRUD operations
Given Base URI is set for ninja

When I send POST request to create a project
Then validating status code 201

When I send GET request to fetch a project
Then validating status code 200

When I send PUT request to update a project
Then validating status code 200

When I send DELETE request to delete a project
Then validating status code 204
