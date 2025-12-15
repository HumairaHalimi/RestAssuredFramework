Feature: Validation of Location API
  Scenario: Verify the location is added successfully by using post call in API
    Given create API request for adding a  location
    When Do  post call with query parameters
    Then verify status as OK
    And also verify scope as APP
