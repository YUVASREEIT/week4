Feature: CRUD Operations on petstore

Scenario: Perform CRUD operations
  Given Base URI is set
  When I send POST request to create a pet
  Then validate status code 200

  When I send GET request to fetch pet
  Then validate status code 200

  When I send PUT request to update pet
  Then validate status code 200

  When I send DELETE request
  Then validate status code 200