Feature: Login Feature

Scenario Outline: Login with valid credentials
    Given I am on the login page
    When I enter valid "<username>" and "<password>"
    Then I should be on the home page
    Examples:
  |username|password|
  |test|test|
  #| admin| admin123 |