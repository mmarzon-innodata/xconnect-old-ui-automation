Feature: Access Rights for Resource Pool Feature

  As an admin user with permission to manage the Resource Pool,
  I want to access and use functionalities like For Assessment, Hire, Decline, Auto-Decline, and Interview,
  So that I can efficiently manage candidate processing and hiring workflows.

  As a system enforcing role-based access controls,
  I want to restrict visibility and interaction with Resource Pool functionalities,
  So that only users with appropriate permissions can view or perform actions like hiring or declining candidates.


  Background:
    Given logged-in user as 'admin'
    And the user has access to the Resource Pool functionality
      |adminEmail|accessRight|
      |j3d@innodata.com|ResourcePool|

  @admin @access_resource_pool @smoke
  Scenario: Verify that a user with the "Resource Pool" access right can view and access the menu
    When the user navigates to the main menu
    Then the "Resource Pool" menu should be visible and accessible

  @admin @access_resource_pool @smoke
  Scenario Outline: Verify that a user without "Resource Pool" access cannot view or access the menu
    And the user does not have "Resource Pool" access
      |adminEmail|accessRight|
      |<adminEmail>|<accessRight>|
    When the user navigates to the main menu
    Then the "Resource Pool" menu should not be visible
    Examples:
      |adminEmail|accessRight|
      |j3d@innodata.com|ResourcePool|

  @admin @access_for_assessment
  Scenario Outline: Verify that a user without "For Assessment" access cannot view or access the functionality
    Then the user does not have "For Assessment" access
      |adminEmail|accessRight|
      |<adminEmail>|<accessRight>|
    When the user navigates to the Resource Pool page
    And the "For Assessment" button should not be visible
      |freelancerFirstName|freelancerLastName|jobTitle|
      |<freelancerFirstName>|<freelancerLastName>|<jobTitle>|
    Examples:
      |adminEmail|accessRight|freelancerFirstName|freelancerLastName|jobTitle|
      |j3d@innodata.com|Assessment|Marvin           |Marzon        |SQA Tester 10|

  @admin @access_for_assessment
  Scenario Outline: Verify that a user with the "For Assessment" access right can access and use the "For Assessment" functionality
    When the user navigates to the Resource Pool page
    And the "For Assessment" button should be visible and accessible
      |freelancerFirstName|freelancerLastName|jobTitle|
      |<freelancerFirstName>|<freelancerLastName>|<jobTitle>|
    Examples:
      |freelancerFirstName|freelancerLastName|jobTitle|
      |Marvin          |Marzon       |SQA Tester 10|

  @admin @access_hire
  Scenario Outline: Verify that a user with the "Resource Pool - Hire" access right can access and use the "Hire" functionality
    When the user navigates to the Resource Pool page
    Then the "Hire" button should be visible and accessible
      |freelancerFirstName|freelancerLastName|jobTitle|
      |<freelancerFirstName>|<freelancerLastName>|<jobTitle>|
    Examples:
      |freelancerFirstName|freelancerLastName|jobTitle|
      |Marvin           |Marzon        |SQA Tester 10|

  @admin @access_hire
  Scenario Outline: Verify that a user without "Resource Pool - Hire" access cannot view or access the functionality
    Then the user does not have "Resource Pool - Hire" access
      |adminEmail|accessRight|
      |<adminEmail>|<accessRight>|
    When the user navigates to the Resource Pool page
    Then the "Hire" button should not be visible
      |freelancerFirstName|freelancerLastName|jobTitle|
      |<freelancerFirstName>|<freelancerLastName>|<jobTitle>|
    Examples:
      |adminEmail|accessRight|freelancerFirstName|freelancerLastName|jobTitle|
      |j3d@innodata.com|Resource-Hire|Marvin           |Marzon        |SQA Tester 10|

  @admin @access_decline
  Scenario Outline: Verify that a user with the "Resource Pool - Decline" access right can access and use the "Decline" functionality
    When the user navigates to the Resource Pool page
    Then the "Decline" button should be visible and accessible
      |freelancerFirstName|freelancerLastName|jobTitle|
      |<freelancerFirstName>|<freelancerLastName>|<jobTitle>|
    Examples:
      |freelancerFirstName|freelancerLastName|jobTitle|
      |Marvin           |Marzon        |SQA Tester 10|

  @admin @access_decline
  Scenario Outline: Verify that a user without "Resource Pool - Decline" access cannot view or access the functionality
    Then the user does not have "Resource Pool - Decline" access
      |adminEmail|accessRight|
      |<adminEmail>|<accessRight>|
    When the user navigates to the Resource Pool page
    Then the "Decline" button should not be visible
      |freelancerFirstName|freelancerLastName|jobTitle|
      |<freelancerFirstName>|<freelancerLastName>|<jobTitle>|
    Examples:
      |adminEmail|accessRight|freelancerFirstName|freelancerLastName|jobTitle|
      |j3d@innodata.com|Resource-Decline|Marvin           |Marzon       |SQA Tester 10|

#/** COULD NOT BE TESTED DUE TO UNAVAILABLE FUNCTIONALITY
#  @admin @auto_decline
#  Scenario: Verify that a user with the "Resource Pool - Auto-Decline" access right can access and use the "Auto-Decline" functionality
#    Given the user has "Resource Pool - Auto-Decline" access
#    When the user navigates to the Resource Pool page
#    Then the "Auto-Decline" button should be visible and accessible
#
#  @admin @auto_decline
#  Scenario: Verify that a user without "Resource Pool - Auto-Decline" access cannot view or access the functionality
#    Given the user does not have "Resource Pool - Auto-Decline" access
#    When the user navigates to the Resource Pool page
#    Then the "Auto-Decline" button should not be visible
#**/

  @admin @access_for_interview
  Scenario Outline: Verify that a user with the "Resource Pool - Interview" access right can access and use the "Interview" functionality
    When the user navigates to the Resource Pool page
    Then the "Interview" button should be visible and accessible
      |freelancerFirstName|freelancerLastName|jobTitle|
      |<freelancerFirstName>|<freelancerLastName>|<jobTitle>|
    Examples:
      |freelancerFirstName|freelancerLastName|jobTitle|
      |Marvin           |Marzon        |Software Engineer|

  @admin @access_for_interview
  Scenario Outline: Verify that a user without "Resource Pool - Interview" access cannot view or access the functionality
    Then the user does not have "Resource Pool - Interview" access
      |adminEmail|accessRight|
      |<adminEmail>|<accessRight>|
    When the user navigates to the Resource Pool page
    Then the "Interview" button should not be visible
      |freelancerFirstName|freelancerLastName|jobTitle|
      |<freelancerFirstName>|<freelancerLastName>|<jobTitle>|
    Examples:
      |adminEmail|accessRight|freelancerFirstName|freelancerLastName|jobTitle|
      |j3d@innodata.com|Resource-Interview|Chris           |benasa        |Software Engineer|
