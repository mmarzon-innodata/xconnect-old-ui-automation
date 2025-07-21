Feature: Profile Documents Tab Feature

  As a freelancer
  I want to manage my profile attachments
  So that I can upload, view, and delete my documents

  Background:
    Given logged-in user as 'freelancer'
    When I am in the profile documents tab

  @freelancer
  Scenario Outline: Verify that the user is able to upload attachments
    Then added new attachment document for the profile
      | attachment | documentType | validityDate|
      |<attachment>|<documentType>|<validityDate>|
    Then verify the uploaded document
      | attachment | documentType |
      |<attachment>|<documentType>|

    Examples:
      | attachment | documentType | validityDate |
      | [MARVIN_MARZON] Resume (1).pdf | Resume | 10/10/2030 |

  @freelancer
  Scenario Outline: Verify that the user can view the uploaded attachments
    Then verify the uploaded document
      | attachment | documentType |
      |<attachment>|<documentType>|

    Examples:
      | attachment | documentType | validityDate |
      | [MARVIN_MARZON] Resume (1).pdf | Resume | 10/10/2030 |

  @freelancer
  Scenario Outline: Verify that the user can delete uploaded attachments
    And deleted the document attached
      | attachment | documentType |
      |<attachment>|<documentType>|
    Then the deleted attachment should be remove
      | attachment | documentType |
      |<attachment>|<documentType>|

    Examples:
      | attachment | documentType | validityDate |
      | [MARVIN_MARZON] Resume (1).pdf | Resume | 10/10/2030 |