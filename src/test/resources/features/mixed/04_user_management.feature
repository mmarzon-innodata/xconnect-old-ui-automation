Feature: Access Rights for User Management Feature

  As an admin with user management permissions,
  I want to view and interact with User Management functionalities,
  So that I can manage user access, accounts, and statuses efficiently.

  As a system enforcing role-based access,
  I want to restrict access to user management operations,
  So that only authorized users can view or perform actions like adding or updating users.

  Background:
    Given the user is logged into the application

  # Access to User Management Menu
  Scenario: Verify that a user with the "User Management" access right can view and access the menu
    Given the user has "User Management" access
    When the user navigates to the main menu
    Then the "User Management" menu should be visible and accessible

  Scenario: Verify that a user without "User Management" access cannot view or access the menu
    Given the user does not have "User Management" access
    When the user navigates to the main menu
    Then the "User Management" menu should not be visible or accessible

  # Approve Functionality (from Task Management)
  Scenario: Verify that a user with the "Task Management - Approve" access right can access the "Approve" button
    Given the user has "Task Management - Approve" access
    When the user navigates to the "Task Management" section
    Then the "Approve" button should be visible and accessible

  Scenario: Verify that a user without the "Task Management - Approve" access right cannot access or see the "Approve" button
    Given the user does not have "Task Management - Approve" access
    When the user navigates to the "Task Management" section
    Then the "Approve" button should not be visible or accessible

  # Add User
  Scenario: Verify that a user with the "User Management - AddUser" access right can access and use the "AddUser" button
    Given the user has "User Management - AddUser" access
    When the user navigates to the "User Management" section
    Then the "AddUser" button should be visible and accessible

  Scenario: Verify that a user without the "User Management - AddUser" access right cannot access or see the "AddUser" button
    Given the user does not have "User Management - AddUser" access
    When the user navigates to the "User Management" section
    Then the "AddUser" button should not be visible or accessible

  # Update User
  Scenario: Verify that a user with the "User Management - Update" access right can access and use the "Update" button
    Given the user has "User Management - Update" access
    When the user navigates to the "User Management" section
    Then the "Update" button should be visible and accessible

  Scenario: Verify that a user without the "User Management - Update" access right cannot access or see the "Update" button
    Given the user does not have "User Management - Update" access
    When the user navigates to the "User Management" section
    Then the "Update" button should not be visible or accessible

  # Set as Inactive
  Scenario: Verify that a user with the "User Management - Set as Inactive" access right can access and use the "Set as Inactive" button
    Given the user has "User Management - Set as Inactive" access
    When the user navigates to the "User Management" section
    Then the "Set as Inactive" button should be visible and accessible

  Scenario: Verify that a user without the "User Management - Set as Inactive" access right cannot access or see the "Set as Inactive" button
    Given the user does not have "User Management - Set as Inactive" access
    When the user navigates to the "User Management" section
    Then the "Set as Inactive" button should not be visible or accessible

  # Upload Photo and e-Signature
  Scenario: Verify that the user is able to upload photo and e-Signature
    Given the user is on the "Add User" page under User Management
    When the user selects a file for photo and signature
    Then the photo and e-signature should be uploaded successfully

  # Update Added User Details
  Scenario: Verify that the user can update the added user details
    Given the user is on the "User Management" section
    When the user selects a user from the list
    And clicks the "Update" button
    And edits and saves the details
    Then the updated user details should be reflected in the user list

  # Set User as Inactive
  Scenario: Verify setting a user account to Inactive
    Given the user is on the "User Management" section
    When the user selects a user from the list
    And clicks the "Set as Inactive" button
    Then the selected user's status should change to "Inactive"
