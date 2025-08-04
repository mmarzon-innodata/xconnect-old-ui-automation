Feature: Contract Management Feature

  As an admin user,
  I want to manage, filter, download, and archive contracts,
  So that I can effectively maintain contract records and templates.

  Background:
    Given logged-in user as 'admin'
    And the user has access to the Contract Management functionality
      |adminEmail|accessRight|
      |j3d@innodata.com|ContractManagement|
    And the user navigates to the "Contract Management" section

  # Download Contracts
  Scenario: Verify that the user can download contracts
    When the user selects a contract from the list
    And clicks the "Download Contracts" button
    Then the contract file should download successfully
    And the downloaded file should contain relevant contract data

  # Export to Excel
  Scenario: Verify that the user can export data to Excel
    When the user clicks the "Export to Excel" button
    Then an Excel file should be downloaded
    And the file should contain the relevant contract data

  # Filter by Project and Job
  Scenario: Verify that the user is able to filter by project and job
    When the user applies filter by selecting a project and a job
    Then only contracts matching the selected project and job should be displayed

  Scenario: Verify that the user is able to filter projects with multiple jobs
    When the user selects a project
    And selects multiple jobs under the project
    Then only contracts matching the selected project and jobs should be displayed

  # Contract History
  Scenario: Verify that the user can filter contracts based on date range
    When the user navigates to the "Contract History" tab
    And selects "Date From" and "Date To"
    Then only contracts within the specified date range should be displayed

  # Expiring Contracts
  Scenario: Verify that contracts expiring within the next month are displayed in the "Expiring Contracts" tab
    Given there are contracts with expiry dates within the next month
    When the user navigates to the "Expiring Contracts" tab
    Then only contracts expiring within the next month should be listed

  # Contract Templates
  Scenario: Verify that the new template button is accessible and functional
    When the user navigates to the "Contract Template" tab
    And clicks the "New Template" button
    And enters a template name and content
    And clicks "Save"
    Then the new contract template should be saved and visible in the list

  Scenario: Verify that the user can update the added template
    When the user navigates to the "Contract Template" tab
    And selects a template to edit
    And clicks the "Update" button
    And modifies the template details
    And clicks "Save"
    Then the changes should be reflected in the template list

  Scenario: Verify that the user can delete the added template
    When the user navigates to the "Contract Template" tab
    And selects a template to delete
    And clicks the "Delete" button
    Then the template should be removed from the list

  # Archive Contract
  Scenario: Verify that the user has an option to archive a contract
    When the user navigates to the "Expiry Contracts" tab
    And clicks the "Archive" button on a contract
    And navigates to the "Archive Contract" tab
    Then the archived contract should be listed there

  Scenario: Verify that the user can filter archived contracts based on date range
    When the user navigates to the "Archive Contract" tab
    And selects "Start Date" and "End Date" for filtering
    Then only archived contracts within the specified date range should be displayed
