Feature: Login

  Scenario: Valid user logs in
    Given the user is on the login page
    When the user logs in with valid credentials
    Then the products page is shown

  Scenario Outline: Wrong login shows an error
    Given the user is on the login page
    When the user logs in with username "<username>" and password "<password>"
    Then the error message contains "<message>"

    Examples:
      | username        | password      | message              |
      | standard_user   | secret_sauce1 | do not match         |
      |                 | secret_sauce  | Username is required |
      | locked_out_user | secret_sauce  | locked out           |