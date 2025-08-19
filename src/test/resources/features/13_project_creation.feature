Feature: Project Creation Feature

  As a system administrator or access control manager,
  I want the system to restrict access to Project Creation functionalities (menu, create, update, delete) based on user permissions,
  So that only authorized users can view and perform specific project-related actions.

  Background:
    Given logged-in user as 'admin'
    When the user has access to the Project Management functionality
        |adminEmail|accessRight|
        |j3d@innodata.com|ProjectCreation|

  # ------------------------
  # Project Creation Menu Visibility
  # ------------------------
  @admin @project_creation_menu @smoke
  Scenario: User with "Project Creation" right can view the menu
    When the user navigates to the main menu
    Then the "Project Creation" menu should be visible and accessible

  @admin  @no_project_creation_menu @smoke
  Scenario: User without "Project Creation" right cannot view the menu
    Given the user has no "Project Creation" access
      |adminEmail|accessRight|
      |j3d@innodata.com|ProjectCreation|
    When the user navigates to the main menu
    Then the "Project Creation" menu should not be visible

  # ------------------------
  # Project Creation - New Project
  # ------------------------
  @admin @new_project @smoke
  Scenario: User without "Project Creation - New Project" right cannot see new project button
    Given the user has no "Project Creation - New Project" access
      |adminEmail|accessRight|
      |j3d@innodata.com|Proj-New|
    When the user navigates to Project Creation
    Then the "Create New Project" button should not be visible

  @admin @new_project
  Scenario Outline: Verify that the user can add new project
    Then the user navigates to Project Creation
    And I click the New Project button
    Then I enter the project details
      | projectCode   | projectName   | projectDescription   | projectManager   | clientName   | deliveryUnit   | bUHead   |
      | <projectCode> | <projectName> | <projectDescription> | <projectManager> | <clientName> | <deliveryUnit> | <bUHead> |
    Then I select contract approver
      | approverName   |
      | Abegail Minoza |
      | Marvin Marzon  |
    Then I should see the added contract approver
      | approverName   |
      | Abegail Minoza |
      | Marvin Marzon  |
    Then I click on the save button
    And wait for the success notification disappear

    Examples:
      | projectCode | projectName | projectDescription    | projectManager | clientName | deliveryUnit | bUHead   |
      | SQA01       | Software QA | Testing purposes only | Rhysand        | Feyre      | FleetFloot   | Bat Boys |

  @admin @duplicate_project
  Scenario Outline: Verify that the user cannot add duplicate project
    Then the user navigates to Project Creation
    And I click the New Project button
    Then I enter the project details
      | projectCode   | projectName   | projectDescription   | projectManager   | clientName   | deliveryUnit   | bUHead   |
      | <projectCode> | <projectName> | <projectDescription> | <projectManager> | <clientName> | <deliveryUnit> | <bUHead> |
    Then I select contract approver
      | approverName   |
      | Abegail Minoza |
      | Marvin Marzon  |
    And I click on the save button
    Then I should see an error message when adding duplicate project

    Examples:
      | projectCode | projectName | projectDescription    | projectManager | clientName | deliveryUnit | bUHead   |
      | SQA01       | Software QA | Testing purposes only | Rhysand        | Feyre      | FleetFloot   | Bat Boys |

  # ------------------------
  # Project Creation - Update
  # ------------------------
  @admin @update_project @smoke
  Scenario: User without "Project Creation - Update" right cannot see update button
    Given the user has no "Project Creation - Update" access
      |adminEmail|accessRight|
      |j3d@innodata.com|Proj-Update|
    When the user navigates to Project Creation
    Then the "Update" button should not be visible

  @admin @update_project
  Scenario Outline: Verify that the user can update the project
    When the user navigates to Project Creation
    Then I search the project code
      | projectCode   |
      | <projectCode> |
    And I click Update button
      | projectCode   |
      | <projectCode> |
    Then I update the project code details
      | projectName   | projectDescription   | projectManager   | clientName   | deliveryUnit   | bUHead   |
      | <projectName> | <projectDescription> | <projectManager> | <clientName> | <deliveryUnit> | <bUHead> |
    And I click save button to update changes
    Then I search the project code
      | projectCode   |
      | <projectCode> |
    Then I should see the updated project code details
      | projectName   | projectDescription   | projectManager   | clientName   | deliveryUnit   | bUHead   |
      | <projectName> | <projectDescription> | <projectManager> | <clientName> | <deliveryUnit> | <bUHead> |

    Examples:
      | projectCode | projectName                | projectDescription | projectManager | clientName | deliveryUnit | bUHead |
      | SQA01       | Software Quality Assurance | Automation Testing | Pochi          | FoodPanda  | Urban Corp   | Chichi |

  # ------------------------
  # Project Creation - Delete
  # ------------------------
  @admin @delete_project @smoke
  Scenario: User without "Project Creation - Delete" right cannot see delete button
    Given the user has no "Project Creation - Delete" access
        |adminEmail|accessRight|
        |j3d@innodata.com|Proj-Delete|
    When the user navigates to Project Creation
    Then the "Delete" button should not be visible

  @admin @delete_project
  Scenario Outline: Verify that the user can delete project creation
    When the user navigates to Project Creation
    Then I search the project code
      | projectCode   |
      | <projectCode> |
    And I delete the project code
    Then The deletion should be successful

    Examples:
      | projectCode |
      | SQA01       |









