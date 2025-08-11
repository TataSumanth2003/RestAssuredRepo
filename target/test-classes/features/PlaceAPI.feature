Feature: To validate the Rahul Shetty endpoints with the given request

Scenario: To validate the post request
  Given Enter the baseuri and post request
  When validate the post response
  Then log the results of post

Scenario: to validate the get request
  Given Post request should be called 
  When Enter the baseuri and get request
  Then Validate the get response
  And log the results of get

Scenario: to validate the put request
  Given Call the post request before put
  When Enter the baseuri and put request
  Then Validate the put response
  And log the results of put

Scenario: to validate the delete request
  Given Call post request before delete
  When Enter the baseuri and delete request
  Then Validate the delete response
  And log the results of delete