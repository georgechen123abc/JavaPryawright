Feature: Template Feature

  Scenario: As a user, I can see the template list after I click the template button
    Given I login as user on home site
    When I click template button on home page
    Then I should see the template list


  Scenario: As a user, I can see the template details after I click the template name
    Given I login as user on home site
    When I click template button on home page
    When I click the template name on the template list
    Then I should see the template details

