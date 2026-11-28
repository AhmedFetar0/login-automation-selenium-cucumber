Feature: Login

  Background:
    Given I open the login page
  
  Scenario: Positive login test
    When I type username "student" into the Username field
    And I type password "Password123" into the Password field
    And I push the Submit button
    Then the page URL should contain "practicetestautomation.com/logged-in-successfully/"
    And the page should contain the text "Congratulations" or "successfully logged in"
    And the "Log out" button should be displayed

  Scenario Outline: Negative <field> test
    When I type username "<username>" into the Username field
    And I type password "<password>" into the Password field
    And I push the Submit button
    Then an error message should be displayed
    And the error message should be "<message>"

    Examples:
      | field    | username      | password          | message                   |
      | username | incorrectUser | Password123       | Your username is invalid! |
      | password | student       | incorrectPassword | Your password is invalid! |