Feature: Access Rights for User Management Feature

  As an admin with user management permissions,
  I want to view and interact with User Management functionalities,
  So that I can manage user access, accounts, and statuses efficiently.

  As a system enforcing role-based access,
  I want to restrict access to user management operations,
  So that only authorized users can view or perform actions like adding or updating users.

  Background:
    Given logged-in user as 'admin'
    When the user has access to the User Management functionality
      |adminEmail|accessRight|
      |j3d@innodata.com|UserManagement|

  # Access to User Management Menu
  @admin @user_management
  Scenario: Verify that a user with the "User Management" access right can view and access the menu
    Then the user navigates to the main menu
    And the "User Management" menu should be visible and accessible

  @admin @user_management
  Scenario Outline: Verify that a user without "User Management" access cannot view or access the menu
    Then the user does not have "User Management" access
      |adminEmail|accessRight|
      |<adminEmail>|<accessRight>|
    When the user navigates to the main menu
    And the "User Management" menu should not be visible or accessible
    Examples:
      |adminEmail|accessRight|
      |j3d@innodata.com|UserManagement|

#  # Approve Functionality (from Task Management)
#  Scenario: Verify that a user with the "Task Management - Approve" access right can access the "Approve" button
#    When the user navigates to the "Task Management" section
#    Then the "Approve" button should be visible and accessible
#
#  Scenario: Verify that a user without the "Task Management - Approve" access right cannot access or see the "Approve" button
#    Given the user does not have "Task Management - Approve" access
#    When the user navigates to the "Task Management" section
#    Then the "Approve" button should not be visible or accessible

  # Add User
  @admin @add_user
  Scenario: Verify that a user with the "User Management - AddUser" access right can access and use the "AddUser" button
    Then the user navigates to the "User Management" section
    And the "Add User" button should be visible and accessible

  @admin @add_user
  Scenario Outline: Verify that a user without the "User Management - AddUser" access right cannot access or see the "AddUser" button
    Then the user does not have "User Management - AddUser" access
      |adminEmail|accessRight|
      |<adminEmail>|<accessRight>|
    When the user navigates to the "User Management" section
    And the "Add User" button should not be visible or accessible
    Examples:
      |adminEmail|accessRight|
      |j3d@innodata.com|User-AddUser|

  # Update User
  @admin @update_user
  Scenario: Verify that a user with the "User Management - Update" access right can access and use the "Update" button
    Then the user navigates to the "User Management" section
    And the "User Management - Update" button should be visible and accessible

  @admin @update_user
  Scenario Outline: Verify that a user without the "User Management - Update" access right cannot access or see the "Update" button
    Then the user does not have "User Management - Update" access
      |adminEmail|accessRight|
      |<adminEmail>|<accessRight>|
    When the user navigates to the "User Management" section
    And the "User Management - Update" button should not be visible or accessible
    Examples:
      |adminEmail|accessRight|
      |j3d@innodata.com|User-Update|

  # Set as Inactive
  @admin @inactive_user
  Scenario: Verify that a user with the "User Management - Set as Inactive" access right can access and use the "Set as Inactive" button
    Then the user navigates to the "User Management" section
    And the "Set as Inactive" button should be visible and accessible

  @admin @inactive_user
  Scenario Outline: Verify that a user without the "User Management - Set as Inactive" access right cannot access or see the "Set as Inactive" button
    Then the user does not have "User Management - Set as Inactive" access
      |adminEmail|accessRight|
      |<adminEmail>|<accessRight>|
    When the user navigates to the "User Management" section
    And the "Set as Inactive" button should not be visible or accessible
    Examples:
      |adminEmail|accessRight|
      |j3d@innodata.com|User-Set|

  # Upload Photo and e-Signature
  @admin @upload_photo_and_signature
  Scenario Outline: Verify that the user is able to upload photo and e-Signature
    Then the user is on the "Add User" page under User Management
    When the user selects a file for photo and signature
      |firstName|lastName|positionTitle|emailAddress|password|userType|photo|
      |<firstName>|<lastName>|<positionTitle>|<emailAddress>|<password>|<userType>|<photo>|
    And the photo and e-signature should be uploaded successfully
    Examples:
      |firstName|lastName|positionTitle|emailAddress|password|userType|photo|
      |SampleUser|Sample |Test Automation|sample12345@samle.com|23Six907|admin|pexels-rodolfoclix-1615776.jpg|

  # Update Added User Details
  @admin @update_user_details
  Scenario Outline: Verify that the user can update the added user details
    Then the user navigates to the "User Management" section
    When the user selects a user '<oldEmailAddress>' from the list
    And clicks the "Update" of user '<oldEmailAddress>' button
    And edits and saves the details of User Management
      |firstName|lastName|positionTitle|emailAddress|password|userType|photo|
      |<firstName>|<lastName>|<positionTitle>|<emailAddress>|<password>|<userType>|<photo>|
    Then the updated user details should be reflected in the user list
      |firstName|lastName|positionTitle|emailAddress|userType|
      |<firstName>|<lastName>|<positionTitle>|<emailAddress>|<userType>|
    Examples:
      |oldEmailAddress|firstName|lastName|positionTitle|emailAddress|password|userType|photo|
      |sample12345@example.com|SampleUser Update|Sample Updated|Test Automation Updated|sample12345@example.com|23Six907|admin|pexels-rodolfoclix-1615776.jpg|

  # Set User as Inactive
  @admin @set_user_as_inactive
  Scenario Outline: Verify setting a user account to Inactive
    Then the user navigates to the "User Management" section
    When the user selects a user '<emailAddress>' from the list
    And clicks the "Set as Inactive" button of user '<emailAddress>'
    Then the selected user '<emailAddress>' status should change to '<expectedStatus>'
    Examples:
      |emailAddress|expectedStatus|
      |sample12345@example.com|Inactive|
