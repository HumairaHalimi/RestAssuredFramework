Feature: Validation of Location API with set of data
  Scenario Outline: Verify the location is added successfully by using post call in API
    Given create API request with "<name>" "<phone-number>" "<address>" for adding a  location
    When Do  post call with query parameters
    Then verify status as OK
    And also verify scope as APP

    Examples:
      | name    | phone-number | address    |
      | Humaira | 00000        | Kabul      |
      | Omar    | 11111        | California |
