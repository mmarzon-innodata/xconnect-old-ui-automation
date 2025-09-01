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
  @admin @contract_management @smoke
  Scenario: Verify that a user with the "Contract Management" access right can view and access the menu
    Then the user navigates to the main menu
    And the "Contract Management" menu should be visible and accessible

  @admin @contract_management @smoke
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
  @admin @download_contracts @smoke
  Scenario: Verify that a user with the "Download Contracts" access right can access and use the functionality
    Then the user navigates to the "Contract Management" section
    And the "Download Contracts" button should be visible and accessible

  @admin @download_contracts @smoke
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
  @admin @export_excel @smoke
  Scenario: Verify that a user with the "Export Excel" access right can access and use the functionality
    When the user navigates to the "Contract Management" section
    Then the "Export Excel" button should be visible and accessible

  @admin @export_excel @smoke
  Scenario Outline: Verify that a user without "Export Excel" access cannot view or access the functionality
    Then the user does not have "Contract Management - Export Excel" access
      |adminEmail|accessRight|
      |<adminEmail>|<accessRight>|
    When the user navigates to the "Contract Management" section
    Then the "Export Excel" button should not be visible or accessible
    Examples:
      |adminEmail|accessRight|
      |j3d@innodata.com|Contract-Export|


  # Amend Contracts
  @admin @contract_amend @smoke
  Scenario: Verify that a user with the "Amend" access right can access and use the functionality
    Then the user navigates to the "Contract Management" section
    And the "Amend" button should be visible and accessible

  @admin @contract_amend @smoke
  Scenario Outline: Verify that a user without "Amend" access cannot view or access the functionality
    Then the user does not have "Contract Management - Amend" access
      |adminEmail|accessRight|
      |<adminEmail>|<accessRight>|
    When the user navigates to the "Contract Management" section
    And the "Amend" button should not be visible or accessible
    Examples:
      |adminEmail|accessRight|
      |j3d@innodata.com|Contract-Amend|

  # New Template
  @admin @new_template @smoke
  Scenario: Verify that a user with the "New Template" access right can access and use the functionality
    Then the user navigates to the "Contract Management" section
    And the "New Template" button should be visible and accessible

  @admin @new_template @smoke
  Scenario Outline: Verify that a user without "New Template" access cannot view or access the functionality
    Then the user does not have "Contract Management - New Template" access
      |adminEmail|accessRight|
      |<adminEmail>|<accessRight>|
    When the user navigates to the "Contract Management" section
    And the "New Template" button should not be visible or accessible
    Examples:
      |adminEmail|accessRight|
      |j3d@innodata.com|Contract-New|

#/** NOT IMPLEMENTED YET
#  # Update Contracts
#  @admin @update_template
#  Scenario Outline: Verify that a user with the "Update" access right can update contract details
#    Then the user navigates to the "Contract Management" section
#    Then clicks the "Update" button for the template name '<templateName>'
#    When updates the contract fields and saves
#      |newTemplateName|location|templateContentAdded|
#      |<newTemplateName>|<location>|<templateContentAdded>|
#    Then the changes should be saved successfully
#    Examples:
#      |templateName|newTemplateName|location|templateContentAdded|
#      |SQA Update|SQA Update|Philippines|Random Text added|
#**/

  @admin @update_template @smoke
  Scenario Outline: Verify that a user without "Update" access cannot view or access the update functionality
    Then the user does not have "Contract Management - Update" access
      |adminEmail|accessRight|
      |<adminEmail>|<accessRight>|
    When the user navigates to the "Contract Management" section
    And the "Contract Template - Update" button should not be visible or accessible
    Examples:
      |adminEmail|accessRight|
      |j3d@innodata.com|Contract-Update|

#/** NOT IMPLEMENTED YET
#  # Delete Contracts
#  @admin @delete_template
#  Scenario Outline: Verify that a user with the "Delete" access right can delete a contract
#    When the user navigates to the "Contract Management" section
#    And clicks the "Delete" button of template name '<templateName>'
#    Then the contract template should be successfully deleted
#    Examples:
#    Examples:
#      |templateName|
#      |SQA Update  |
#**/

  @admin @delete_template @smoke
  Scenario Outline: Verify that a user without "Delete" access cannot view or access the delete functionality
    Then the user does not have "Contract Management - Delete" access
      |adminEmail|accessRight|
      |<adminEmail>|<accessRight>|
    When the user navigates to the "Contract Management" section
    And the "Contract Template - Delete" button should not be visible or accessible
    Examples:
      |adminEmail|accessRight|
      |j3d@innodata.com|Contract-Delete|
