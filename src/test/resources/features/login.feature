Feature: Login

  Scenario: Valid user logs in
    Given the user is on the login page
    When the user logs in with valid credentials
    Then the products page is shown

  Scenario: Wrong password shows an error
    Given the user is on the login page
    When the user logs in with username "standard_user" and password "secret_sauce1"
    Then the error message contains "do not match"

  Scenario: Empty username shows an error
    Given the user is on the login page
    When the user logs in with username "" and password "secret_sauce"
    Then the error message contains "Username is required"

  Scenario: Locked out user shows an error
    Given the user is on the login page
    When the user logs in with username "locked_out_user" and password "secret_sauce"
    Then the error message contains "locked out"