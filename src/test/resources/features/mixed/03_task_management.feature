Feature: Access Rights for Task Management Feature

  As an admin user with specific Task Management access rights,
  I want to view and use functionalities such as Create Task, New Invoice, and Approve Payment,
  So that I can perform project and task-related operations efficiently based on my role.

  As a system enforcing role-based access controls,
  I want to restrict visibility and interaction with Task Management features,
  So that only users with appropriate permissions can access, view, or perform actions like creating tasks or approving payments.

  Background:
    Given the user is logged in

  # ----------------------
  # Task Management Menu
  # ----------------------

  Scenario: Verify that a user with the "Task Management" access right can view and access the menu
    Given the user has "Task Management" access rights
    When the user navigates to the main menu
    Then the "Task Management" menu should be visible and accessible

  Scenario: Verify that a user without the "Task Management" access right cannot view or access the menu
    Given the user does not have "Task Management" access rights
    When the user navigates to the main menu
    Then the "Task Management" menu should not be visible or accessible

  # ----------------------
  # Create Task Access
  # ----------------------

  Scenario: Verify that a user with the "Task Management - Create Task" access right can use the "Create Task" feature
    Given the user has "Task Management - Create Task" access rights
    When the user navigates to the "Task Management" section
    Then the "Create Task" button should be visible and clickable

  Scenario: Verify that a user without the "Project Creation - New Project" access right cannot see the "New Project" button
    Given the user does not have "Project Creation - New Project" access rights
    When the user navigates to the "Project Creation" section
    Then the "New Project" button should not be visible

  # ----------------------
  # New Invoice Access
  # ----------------------

  Scenario: Verify that a user with the "Task Management - New Invoice" access right can use the "New Invoice" functionality
    Given the user has "Task Management - New Invoice" access rights
    When the user navigates to the "Task Management" section
    Then the "New Invoice" button should be visible and functional

  Scenario: Verify that a user without the "Task Management - New Invoice" access right cannot access the "New Invoice" button
    Given the user does not have "Task Management - New Invoice" access rights
    When the user navigates to the "Task Management" section
    Then the "New Invoice" button should not be visible

  # ----------------------
  # Approve Payment Access
  # ----------------------

  Scenario: Verify that a user with the "Task Management - Approve Payment" access right can use the "Approve Payment" functionality
    Given the user has "Task Management - Approve Payment" access rights
    When the user navigates to the "Task Management" section
    Then the "Approve Payment" button should be visible and functional

  Scenario: Verify that a user without the "Task Management - Approve Payment" access right cannot access the "Approve Payment" button
    Given the user does not have "Task Management - Approve Payment" access rights
    When the user navigates to the "Task Management" section
    Then the "Approve Payment" button should not be visible
