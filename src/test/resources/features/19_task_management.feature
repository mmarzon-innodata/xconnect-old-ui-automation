Feature: Access Rights for Task Management Feature

  As an admin user with specific Task Management access rights,
  I want to view and use functionalities such as Create Task, New Invoice, and Approve Payment,
  So that I can perform project and task-related operations efficiently based on my role.

  As a system enforcing role-based access controls,
  I want to restrict visibility and interaction with Task Management features,
  So that only users with appropriate permissions can access, view, or perform actions like creating tasks or approving payments.

  Background:
    Given logged-in user as 'admin'
    When the user has access to the Task Management functionality
      |adminEmail|accessRight|
      |j3d@innodata.com|TaskManagement|

  # ----------------------
  # Task Management Menu
  # ----------------------

    @admin @task_management_menu @smoke
  Scenario: Verify that a user with the "Task Management" access right can view and access the menu
    Then the user navigates to the main menu
    And the "Task Management" menu should be visible and accessible

  @admin  @no_task_management_menu @smoke
  Scenario: Verify that a user without the "Task Management" access right cannot view or access the menu
    Given the user does not have "Task Management" access rights
      |adminEmail|accessRight|
      |j3d@innodata.com|TaskManagement|
    When the user navigates to the main menu
    Then the "Task Management" menu should not be visible or accessible

  # ----------------------
  # Create Task Access
  # ----------------------
  @admin @create_task @smoke
  Scenario: Verify that a user with the "Task Management - Create Task" access right can use the "Create Task" feature
    Then the user navigates to the "Task Management" section
    And the "Create Task" button should be visible and clickable

  @admin @create_task
  Scenario: Verify that a user without the "Task Management - Create Task" access right cannot see the "Create Task" button
    Given the user does not have "Task Management - Create Task" access rights
      |adminEmail|accessRight|
      |j3d@innodata.com|Task-Create|
    When the user navigates to the "Task Management" section
    Then the "Create Task" button should not be visible

  # ----------------------
  # Approve Access
  # ----------------------
  @admin @task_management_approve @smoke
  Scenario: Verify that a user with the "Task Management - Approve" access right can use the "Approve" functionality
    Then the user navigates to the "Task Management" section
    And the "Task Management - Approve" button should be visible and functional

  @admin @task_management_approve
  Scenario: Verify that a user without the "Task Management - Approve" access right cannot access the "Approve" button
    Given the user does not have "Task Management - Approve" access rights
      |adminEmail|accessRight|
      |j3d@innodata.com|Task-Approve|
    When the user navigates to the "Task Management" section
    Then the "Task Management - Approve" button should not be visible


  # ----------------------
  # New Invoice Access
  # ----------------------
  @admin @task_management_new_invoice @smoke
  Scenario: Verify that a user with the "Task Management - New Invoice" access right can use the "New Invoice" functionality
    Then the user navigates to the "Task Management" section
    And the "Task Management - New Invoice" button should be visible and functional

  @admin @task_management_new_invoice
  Scenario: Verify that a user without the "Task Management - New Invoice" access right cannot access the "New Invoice" button
    Given the user does not have "Task Management - New Invoice" access rights
      |adminEmail|accessRight|
      |j3d@innodata.com|Task-View|
    When the user navigates to the "Task Management" section
    Then the "Tak Management - New Invoice" button should not be visible

  # ----------------------
  # Approve Payment Access
  # ----------------------
  @admin @task_management_approve_payment @smoke
  Scenario: Verify that a user with the "Task Management - Approve Payment" access right can use the "Approve Payment" functionality
    Then the user navigates to the "Task Management" section
    And the "Task Management - Approve Payment" button should be visible and functional

  @admin @task_management_approve_payment
  Scenario: Verify that a user without the "Task Management - Approve Payment" access right cannot access the "Approve Payment" button
    Given the user does not have "Task Management - Approve Payment" access rights
      |adminEmail|accessRight|
      |j3d@innodata.com|Task-ApprovePayment|
    When the user navigates to the "Task Management" section
    Then the "Task Management - Approve Payment" button should not be visible

  # ----------------------
  # Unhold Access
  # ----------------------

#  Scenario: Verify that a user with the "Task Management - Unhold" access right can use the "Unhold" functionality
#    Then the user navigates to the "Task Management" section
#    And the "Task Management - Unhold" button should be visible and functional
#
#  Scenario: Verify that a user without the "Task Management - Unhold" access right cannot access the "Unhold" button
#    Given the user does not have "Task Management - Unhold" access rights
#      |adminEmail|accessRight|
#      |j3d@innodata.com |Task-Unhold|
#    When the user navigates to the "Task Management" section
#    Then the "Task Management - Unhold" button should not be visible

