Feature: See Public View Feature

  Scenario: Verify user can view their public profile
    Given I am logged in and on the Profile page
    When I click the See Public View button
    Then a new tab should open displaying the public profile
    And the public profile information should be visible

  Scenario: Verify public profile shows all necessary sections
    Given I am logged in and on the Profile page
    When I click the See Public View button
    Then the following public profile sections should be visible
      | Full Name           |
      | Position/Location   |
      | Schedule            |
      | Location            |
      | Language Known      |
      | Project Assignment  |
      | Logged-in Info      |
      | Skills              |
      | Education           |
      | Employment History  |
      | Assessment          |
