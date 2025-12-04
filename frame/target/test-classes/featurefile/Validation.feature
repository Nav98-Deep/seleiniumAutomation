Feature: Check the functions of the salesforce
  @TC_01
  Scenario: User checks the login page
    Given launch
    When username "Naveen" & password"Nagarajan"
    Then click login
    And Check error message
  @TC_02
  Scenario: User checks the login page another inputs
    Given launch
    When username "Deiva" & password"Jyothi"
    Then click login
    And Check error message
  @TC_03@Regression_Testing
  Scenario: Multiple user validations
    Given launch
    When username "<Usernames>" & password"<Password>"
    Then click login
    And Check error message
    Examples:
      | Usernames  | Password  |
      | naveen     | nagarajan |
      | deiva      | Jyothi    |
      | 9994172967 | sekar     |

