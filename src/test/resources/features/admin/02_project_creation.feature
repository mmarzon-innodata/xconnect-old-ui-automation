Feature: Project Creation Feature

  As an admin user
  I want to create, update, and manage project entries
  So that project tracking and assignment are handled efficiently

  Background:
    Given logged-in user as 'admin'
    When I am in the Project Creation page

  @admin
  Scenario Outline: Verify that the user can add new project
    And I click the New Project button
    Then I enter the project details
    |projectCode|projectName|projectDescription|projectManager|clientName|deliveryUnit|bUHead|
    |<projectCode>|<projectName>|<projectDescription>|<projectManager>|<clientName>|<deliveryUnit>|<bUHead>|
    Then I select contract approver
    |approverName|
    |Abegail Minoza|
    |Marvin Marzon|
    Then I should see the added contract approver
      |approverName|
      |Abegail Minoza|
      |Marvin Marzon|
    Then I click on the save button
    And wait for the success notification disappear

    Examples:
      |projectCode|projectName|projectDescription|projectManager|clientName|deliveryUnit|bUHead|
      |SQA01      |Software QA|Testing purposes only|Rhysand|Feyre  |FleetFloot  |Bat Boys     |

    @admin
    Scenario Outline: Verify that the user cannot add duplicate project
      And I click the New Project button
      Then I enter the project details
        |projectCode|projectName|projectDescription|projectManager|clientName|deliveryUnit|bUHead|
        |<projectCode>|<projectName>|<projectDescription>|<projectManager>|<clientName>|<deliveryUnit>|<bUHead>|
      Then I select contract approver
        |approverName|
        |Abegail Minoza|
        |Marvin Marzon|
      And I click on the save button
      Then I should see an error message when adding duplicate project

      Examples:
        |projectCode|projectName|projectDescription|projectManager|clientName|deliveryUnit|bUHead|
        |SQA01      |Software QA|Testing purposes only|Rhysand|Feyre  |FleetFloot  |Bat Boys     |

      @admin
      Scenario Outline: Verify that the user can update the project
        Then I search the project code
          |projectCode|
          |<projectCode>|
        And I click Update button
          |projectCode|
          |<projectCode>|
        Then I update the project code details
         |projectName|projectDescription|projectManager|clientName|deliveryUnit|bUHead|
         |<projectName>|<projectDescription>|<projectManager>|<clientName>|<deliveryUnit>|<bUHead>|
        And I click save button to update changes
        Then I search the project code
          |projectCode|
          |<projectCode>|
        Then I should see the updated project code details
          |projectName|projectDescription|projectManager|clientName|deliveryUnit|bUHead|
          |<projectName>|<projectDescription>|<projectManager>|<clientName>|<deliveryUnit>|<bUHead>|

        Examples:
          |projectCode|projectName|projectDescription|projectManager|clientName|deliveryUnit|bUHead|
          |SQA01      |Software Quality Assurance|Automation Testing|Pochi|FoodPanda  |Urban Corp  |Chichi     |



    @admin
    Scenario Outline: Verify that the user can delete project creation
      Then I search the project code
      |projectCode|
      |<projectCode>|
      And I delete the project code
      Then The deletion should be successful

      Examples:
        |projectCode|
        |SQA01      |









