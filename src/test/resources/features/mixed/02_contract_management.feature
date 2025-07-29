Feature: Access Rights for Contract Management Feature

  As an admin user with Contract Management access rights,
  I want to access and use functionalities such as viewing the Contract Management menu, downloading contracts, exporting Excel reports, amending contracts, creating templates, updating, and deleting contract records,
  So that I can efficiently manage the contract lifecycle and perform my role effectively.

  As a system that enforces role-based access controls,
  I want to restrict visibility and interaction with Contract Management features such as Download Contracts, Export Excel, Amend, New Template, Update, and Delete,
  So that only authorized users can perform sensitive actions, and users without the appropriate permissions cannot see or access those functionalities.

  Background:
    Given logged-in user as 'admin'
    When the user has access to the Contract Management functionality
      |adminEmail|accessRight|
      |j3d@innodata.com|ContractManagement|

  # Access to Contract Management Menu
  @admin @contract_management
  Scenario: Verify that a user with the "Contract Management" access right can view and access the menu
    Then the user navigates to the main menu
    And the "Contract Management" menu should be visible and accessible

  @admin @contract_management
  Scenario Outline: Verify that a user without "Contract Management" access cannot view or access the menu
    Then the user does not have "Contract Management" access
      |adminEmail|accessRight|
      |<adminEmail>|<accessRight>|
    When the user navigates to the main menu
    Then the "Contract Management" menu should not be visible or accessible
    Examples:
      |adminEmail|accessRight|
      |j3d@innodata.com|ContractManagement|

  # Download Contracts
  @admin @download_contracts
  Scenario: Verify that a user with the "Download Contracts" access right can access and use the functionality
    Then the user navigates to the "Contract Management" section
    And the "Download Contracts" button should be visible and accessible

  @admin @download_contracts
  Scenario Outline: Verify that a user without "Download Contracts" access cannot view or access the functionality
    Then the user does not have "Contract Management - Download Contracts" access
      |adminEmail|accessRight|
      |<adminEmail>|<accessRight>|
    When the user navigates to the "Contract Management" section
    And the "Download Contracts" button should not be visible or accessible
    Examples:
      |adminEmail|accessRight|
      |j3d@innodata.com|Contract-Download|

  # Export Excel
  Scenario: Verify that a user with the "Export Excel" access right can access and use the functionality
    Given the user has "Contract Management - Export Excel" access
    When the user navigates to the "Contract Management" section
    Then the "Export Excel" button should be visible and accessible

  Scenario: Verify that a user without "Export Excel" access cannot view or access the functionality
    Given the user does not have "Contract Management - Export Excel" access
    When the user navigates to the "Contract Management" section
    Then the "Export Excel" button should not be visible or accessible

#  # Amend Contracts
#  Scenario: Verify that a user with the "Amend" access right can access and use the functionality
#    Given the user has "Contract Management - Amend" access
#    When the user navigates to the "Contract Management" section
#    Then the "Amend" button should be visible and accessible
#
#  Scenario: Verify that a user without "Amend" access cannot view or access the functionality
#    Given the user does not have "Contract Management - Amend" access
#    When the user navigates to the "Contract Management" section
#    Then the "Amend" button should not be visible or accessible
#
#  # New Template
#  Scenario: Verify that a user with the "New Template" access right can access and use the functionality
#    Given the user has "Contract Management - New Template" access
#    When the user navigates to the "Contract Management" section
#    Then the "New Template" button should be visible and accessible
#
#  Scenario: Verify that a user without "New Template" access cannot view or access the functionality
#    Given the user does not have "Contract Management - New Template" access
#    When the user navigates to the "Contract Management" section
#    Then the "New Template" button should not be visible or accessible
#
#  # Update Contracts
#  Scenario: Verify that a user with the "Update" access right can update contract details
#    Given the user has "Contract Management - Update" access
#    When the user navigates to the "Contract Management" section
#    And clicks the "Update" button
#    And updates the contract fields and saves
#    Then the changes should be saved successfully
#
#  Scenario: Verify that a user without "Update" access cannot view or access the update functionality
#    Given the user does not have "Contract Management - Update" access
#    When the user navigates to the "Contract Management" section
#    Then the "Update" button should not be visible or accessible
#
#  # Delete Contracts
#  Scenario: Verify that a user with the "Delete" access right can delete a contract
#    Given the user has "Contract Management - Delete" access
#    When the user navigates to the "Contract Management" section
#    And clicks the "Delete" button
#    Then the contract should be successfully deleted
#
#  Scenario: Verify that a user without "Delete" access cannot view or access the delete functionality
#    Given the user does not have "Contract Management - Delete" access
#    When the user navigates to the "Contract Management" section
#    Then the "Delete" button should not be visible or accessible
