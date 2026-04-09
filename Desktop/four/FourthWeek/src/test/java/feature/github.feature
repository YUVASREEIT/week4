#Author: Subha sree
Feature: CRUD operations on github
Background:
Given Baseuri is set

Scenario: CRUD operations on repo
When I send post request to create a repo
Then I validate the statuscode 201

When I send get request to get a repo
Then I validate the statuscode 200

When I send patch request to update a repo
Then I validate the statuscode 200

When I send delete request to delete a repo
Then I validate the statuscode 204

