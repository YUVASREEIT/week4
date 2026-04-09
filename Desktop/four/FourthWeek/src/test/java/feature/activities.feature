#Author subha sree
Feature: CRUD operations on fakerest api

Scenario: Creating activity
Given Base URI is set for activity
When I send a POST request to create a activity
Then validate the status code 200

Scenario: Fetching activity
Given Base URI is set for activity
When I send a GET request to fetch a activity
Then validate the status code 200

Scenario: Updating activity
Given Base URI is set for activity
When I send a PUT request to update a activity
Then validate the status code 200

Scenario: Deleting activity
Given Base URI is set for activity
When I send a DELETE request to delete a activity
Then validate the status code 200