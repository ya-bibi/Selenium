@loginFeature
Feature: Test login functionality
 
 @validUserCred
  Scenario Outline: Check login is successful with valid credentials
    Given browser is open
    And user is on login page
    When user enters <username> and <password>
    And user clicks on login
    Then user is navigated to the home page
   Then user verify url is having text "practicetestautomation.com/logged-in-successfully/"
 
    Examples:
      | username | password    |
      | student  | Password123 |

@invalidUserNameCred
        Scenario Outline: Check login is successful with valid credentials
    Given browser is open
    And user is on login page
    When user enters <username> and <password>
    And user clicks on login
    Then user is navigated to the home page
   Then user verify message is having text "Your username is invalid!"
 
    Examples:
      | username | password     |
      | student1  | Password123 |
      
      @invalidPasswordCred
        Scenario Outline: Check login is successful with valid credentials
    Given browser is open
    And user is on login page
    When user enters <username> and <password>
    And user clicks on login
    Then user is navigated to the home page
   Then user verify message is having text "Your password is invalid!"
 
    Examples:
      | username | password    |
      | student  | Password12  |
    