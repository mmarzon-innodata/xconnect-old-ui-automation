Feature: Access Rights for Resource Pool Feature

  As an admin user with permission to manage the Resource Pool,
  I want to access and use functionalities like For Assessment, Hire, Decline, Auto-Decline, and Interview,
  So that I can efficiently manage candidate processing and hiring workflows.

  As a system enforcing role-based access controls,
  I want to restrict visibility and interaction with Resource Pool functionalities,
  So that only users with appropriate permissions can view or perform actions like hiring or declining candidates.


  Background:
    Given logged-in user as 'admin'
    And the user management settings have been configured

  @access
  Scenario: Verify that a user with the "Resource Pool" access right can view and access the menu
    Given the user has "Resource Pool" access
    When the user navigates to the main menu
    Then the "Resource Pool" menu should be visible and accessible

  @access
  Scenario: Verify that a user without "Resource Pool" access cannot view or access the menu
    Given the user does not have "Resource Pool" access
    When the user navigates to the main menu
    Then the "Resource Pool" menu should not be visible

  @access
  Scenario: Verify that a user with the "Resource Pool - For Assessment" access right can access and use the "For Assessment" functionality
    Given the user has "Resource Pool - For Assessment" access
    When the user navigates to the Resource Pool page
    Then the "For Assessment" button should be visible and accessible

  @access
  Scenario: Verify that a user without "Resource Pool - For Assessment" access cannot view or access the functionality
    Given the user does not have "Resource Pool - For Assessment" access
    When the user navigates to the Resource Pool page
    Then the "For Assessment" button should not be visible

  @access
  Scenario: Verify that a user with the "Resource Pool - Hire" access right can access and use the "Hire" functionality
    Given the user has "Resource Pool - Hire" access
    When the user navigates to the Resource Pool page
    Then the "Hire" button should be visible and accessible

  @access
  Scenario: Verify that a user without "Resource Pool - Hire" access cannot view or access the functionality
    Given the user does not have "Resource Pool - Hire" access
    When the user navigates to the Resource Pool page
    Then the "Hire" button should not be visible

  @access
  Scenario: Verify that a user with the "Resource Pool - Decline" access right can access and use the "Decline" functionality
    Given the user has "Resource Pool - Decline" access
    When the user navigates to the Resource Pool page
    Then the "Decline" button should be visible and accessible

  @access
  Scenario: Verify that a user without "Resource Pool - Decline" access cannot view or access the functionality
    Given the user does not have "Resource Pool - Decline" access
    When the user navigates to the Resource Pool page
    Then the "Decline" button should not be visible

  @access
  Scenario: Verify that a user with the "Resource Pool - Auto-Decline" access right can access and use the "Auto-Decline" functionality
    Given the user has "Resource Pool - Auto-Decline" access
    When the user navigates to the Resource Pool page
    Then the "Auto-Decline" button should be visible and accessible

  @access
  Scenario: Verify that a user without "Resource Pool - Auto-Decline" access cannot view or access the functionality
    Given the user does not have "Resource Pool - Auto-Decline" access
    When the user navigates to the Resource Pool page
    Then the "Auto-Decline" button should not be visible

  @access
  Scenario: Verify that a user with the "Resource Pool - Interview" access right can access and use the "Interview" functionality
    Given the user has "Resource Pool - Interview" access
    When the user navigates to the Resource Pool page
    Then the "Interview" button should be visible and accessible

  @access
  Scenario: Verify that a user without "Resource Pool - Interview" access cannot view or access the functionality
    Given the user does not have "Resource Pool - Interview" access
    When the user navigates to the Resource Pool page
    Then the "Interview" button should not be visible
