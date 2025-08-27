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
  @admin @download_contracts
  Scenario Outline: Verify that the user can download contracts
    When the user selects a contract from the list
      | jobName   | projectCode   | freelancerName   |
      | <jobName> | <projectCode> | <freelancerName> |
    And clicks the "Download Contracts" button
      | jobName   | projectCode   | freelancerName   |
      | <jobName> | <projectCode> | <freelancerName> |
    Then the contract file should download successfully
      | jobName   | projectCode   | freelancerName   |
      | <jobName> | <projectCode> | <freelancerName> |
    And the downloaded file should contain relevant contract data
      | jobName   | projectCode   | freelancerName   |
      | <jobName> | <projectCode> | <freelancerName> |
    Examples:
      | jobName | projectCode | freelancerName |
      | SQA Tester 12 | SQA TEST 03 | Marvin Marzon |

  # Export to Excel
  @admin @export_excel
  Scenario Outline: Verify that the user can export data to Excel
    When the user clicks the "Export to Excel" button
    Then an Excel file should be downloaded
    And the file should contain the relevant contract data
      | jobName   | projectCode   | freelancerName   |
      | <jobName> | <projectCode> | <freelancerName> |
    Examples:
      | jobName | projectCode | freelancerName |
      | SQA Tester 12 | SQA TEST 03 | Marvin Marzon |

  # Filter by Project and Job
  @admin @filter_contracts
  Scenario Outline: Verify that the user is able to filter by project and job
    When the user applies filter by selecting a project '<projectCode>' and a job '<jobName>'
    Then only contracts matching the selected project and job should be displayed
      | projectCode   | jobName   |
      | <projectCode> | <jobName> |
    Examples:
      | projectCode | jobName       |
      | SQA TEST 03 | SQA Tester 12 |

  @admin @filter_multiple_jobs
  Scenario Outline: Verify that the user is able to filter projects with multiple jobs
    When the user selects a project '<projectCode>' and selects multiple job '<jobName>'
    Then only contracts matching the selected project and jobs should be displayed
      | projectCode   | jobName   |
      | <projectCode> | <jobName> |
    Examples:
      | projectCode | jobName       |
      | SQA TEST 03 | SQA Tester 12 |
      | SQA TEST 03 | SQA Tester 10 |

  # Contract History
  @admin @contract_history @smoke
  Scenario Outline: Verify that the user can filter contracts based on date range
    When the user navigates to the "Contract History" tab
    And selects Date From '<dateFrom>' and Date To '<dateTo>'
    Then only contracts within the specified date range should be displayed
      | dateFrom   | dateTo   |
      | <dateFrom> | <dateTo> |
    Examples:
      | dateFrom | dateTo |
      | 08/01/2025     | 08/30/2025   |


  # Expiring Contracts
  @admin @expiring_contracts @smoke
  Scenario: Verify that contracts expiring within the next month are displayed in the "Expiring Contracts" tab
    When the user navigates to the "Expiring Contracts" tab
    Then only contracts expiring within the next month should be listed

#"""
### NOT IMPLEMENTED YET
#  # Contract Templates
#  Scenario Outline: Verify that the new template button is accessible and functional
#    When the user navigates to the "Contract Template" tab
#    And clicks the "New Template" button
#    And enters a template name and content
#      | templateName   | location   | branchCode | contractSignatory | templateContent   |
#      | <templateName> | <location> |<branchCode>|<contractSignatory>| <templateContent> |
#    And clicks "Save"
#    Then the new contract template should be saved and visible in the list
#      | templateName   | location   |
#      | <templateName> | <location> |
#    Examples:
#      | templateName | location | branchCode | contractSignatory | templateContent |
#      | Test Automation Sample Contract Template | Philippines |TEST-AUTO-PHI-1 |  empty |This is a sample content from a test automation. |
#
#  Scenario Outline: Verify that the user can update the added template
#    When the user navigates to the "Contract Template" tab
#    And selects a template to edit
#      | templateName   | location   |
#      | <templateName> | <location> |
#    And clicks the "Update" of '<templateName>' button
#    And modifies the template details
#      | templateName   | location   | branchCode | contractSignatory | templateContent   |
#      | <templateName> | <location> |<branchCode>|<contractSignatory>| <templateContent> |
#    And clicks "Save"
#    Then the changes should be reflected in the template list
#      | templateName   | location   |
#      | <templateName> | <location> |
#    Examples:
#      | templateName | location | branchCode | contractSignatory | templateContent |
#      | Test Automation Sample Contract Template | Philippines |TEST-AUTO-PHI-1 | [empty] | This is an updated sample content from a test automation. |
#
#  Scenario Outline: Verify that the user can delete the added template
#    When the user navigates to the "Contract Template" tab
#    And selects a template to delete
#      | templateName   | location   |
#      | <templateName> | <location> |
#    And clicks the "Delete" of '<templateName>' button
#    Then the template should be removed from the list
#      | templateName   | location   |
#      | <templateName> | <location> |
#    Examples:
#      | templateName | location |
#      | Test Automation Sample Contract Template | Philippines |
#"""

  # Archive Contract
  @admin @archive_contract
  Scenario Outline: Verify that the user has an option to archive a contract
    When the user navigates to the "Expiry Contracts" tab
    And clicks the "Archive" button on a contract
      | jobName   | projectCode   | freelancerName   |
      | <jobName> | <projectCode> | <freelancerName> |
    And navigates to the "Archive Contract" tab
    Then the archived contract should be listed there
      | jobName   | projectCode   | freelancerName   |
      | <jobName> | <projectCode> | <freelancerName> |
    Examples:
      | jobName | projectCode | freelancerName |
      | SQA Tester 12 | SQA Tester 03 | Marvin Marzon |

  @admin @filter_archived_contracts @smoke
  Scenario Outline: Verify that the user can filter archived contracts based on date range
    When the user navigates to the "Archive Contract" tab
    And selects "Start Date" and "End Date" for filtering
      | dateFrom   | dateTo   |
      | <dateFrom> | <dateTo> |
    Then only archived contracts within the specified date range should be displayed
      | dateFrom   | dateTo   |
      | <dateFrom> | <dateTo> |
    Examples:
      | dateFrom | dateTo |
      | 08/01/2025 | 08/30/2025 |
