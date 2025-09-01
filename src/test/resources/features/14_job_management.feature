Feature: Job Management Feature

  As an admin user with permission to post jobs
  I want to access and use the Post Job feature
  So that I can create new job listings in the system

  As a system enforcing role-based permissions
  I want to restrict or allow access to Job Management functionalities
  So that only authorized users can view and perform specific job-related actions

  Background:
    Given logged-in user as 'admin'
    And the user has access to the Job Management functionality
      | adminEmail       | accessRight   |
      | j3d@innodata.com | JobManagement |

  @admin @post_job
  Scenario Outline: Verify that a user with "Post Job" access can access and use the Post Job functionality
    When I am in the Job Management page
    And I click Post Job button
    Then I enter the job details
      | jobName | projectCode | jobType | jobDescription | jobOverview |
      |<jobName>|<projectCode>|<jobType>|<jobDescription>|<jobOverview>|
    Then I enter preference details
      | numOfHeads | dueDate | paymentModel | rateInUSD | weeklyLimit | durationInDays | experienceLevel | workSched |
      |<numOfHeads>|<dueDate>|<paymentModel>|<rateInUSD>|<weeklyLimit>|<durationInDays>|<experienceLevel>|<workSched>|
    And I enter education details
      | levelAttained | course |
      |<levelAttained>|<course>|
    Then I enter skills
      |  skillsProficiency |  skills |
      |<skillsProficiency1>|<skills1>|
      |<skillsProficiency2>|<skills2>|
    Then I select location
      | location |
      |<location>|
    Then I enter language and proficiency
      | language | proficiency |
      |<language>|<proficiency>|
    And I select assessment name
      | assessmentName |
      |<assessmentName>|
    Then I enter tools
      | appName | link |
      |<appName>|<link>|
    And I select interviewer
      | interviewerName  |
      |<interviewerName2>|
    Then I select a contract approver
      | contractApproverName |
      |<contractApproverName>|
    Then I fill-in the contract exhibit
      | DESC_SERVICES_PLACEHOLDER | DELIVERABLES_PLACEHOLDER | FEE_SCHEDULE_PLACEHOLDER | MATERIALS_PLACEHOLDER|
      |<DESC_SERVICES_PLACEHOLDER>|<DELIVERABLES_PLACEHOLDER>|<FEE_SCHEDULE_PLACEHOLDER>|<MATERIALS_PLACEHOLDER>|
    Then I save the job
    And I should see a success message after posting the job
    Examples:
      |jobName|projectCode|jobType|jobDescription|jobOverview|numOfHeads|dueDate|paymentModel|rateInUSD|weeklyLimit|durationInDays|experienceLevel|workSched|levelAttained|course|skillsProficiency1|skills1|skillsProficiency2|skills2|language|proficiency|location|assessmentName|appName|link|interviewerName1|interviewerName2|contractApproverName|DESC_SERVICES_PLACEHOLDER|DELIVERABLES_PLACEHOLDER|FEE_SCHEDULE_PLACEHOLDER|MATERIALS_PLACEHOLDER|
      |SQA Tester 09|SQA TEST 03|Ongoing|The SQA Tester will execute test cases, identify and document defects, and verify fixes to ensure software meets quality standards.|We're seeking a meticulous SQA Tester to play a critical role in our product development lifecycle, ensuring the delivery of high-quality software to our users.|5|8/30/2025|Fixed|10|15 hours/week|7|Beginner|Flexible|Phd|Computer Science|Beginner|Unit Testing|Expert|Integration Testing|English|Advanced|Philippines|Testing|Sample App|sample link|Lyca Alien Roslinda|Abegail Minoza|Marvin Marzon|This is the detailed description of the services.|Final Report (Dec 31, 2025)<br>2. Source Code<br>3. Documentation|$5,000 fixed price for the project|Laptop, Project Access Credentials, Test Environment|
      |SQA Tester 10|SQA TEST 03|Ongoing|The SQA Tester will execute test cases, identify and document defects, and verify fixes to ensure software meets quality standards.|We're seeking a meticulous SQA Tester to play a critical role in our product development lifecycle, ensuring the delivery of high-quality software to our users.|5|8/30/2025|Fixed|10|15 hours/week|7|Beginner|Flexible|Phd|Computer Science|Beginner|Unit Testing|Expert|Integration Testing|English|Advanced|Philippines|Testing|Sample App|sample link|Lyca Alien Roslinda|Abegail Minoza|Marvin Marzon|This is the detailed description of the services.|Final Report (Dec 31, 2025)<br>2. Source Code<br>3. Documentation|$5,000 fixed price for the project|Laptop, Project Access Credentials, Test Environment|
      |SQA Tester 11|SQA TEST 03|Ongoing|The SQA Tester will execute test cases, identify and document defects, and verify fixes to ensure software meets quality standards.|We're seeking a meticulous SQA Tester to play a critical role in our product development lifecycle, ensuring the delivery of high-quality software to our users.|5|8/30/2025|Fixed|10|15 hours/week|7|Beginner|Flexible|Phd|Computer Science|Beginner|Unit Testing|Expert|Integration Testing|English|Advanced|Philippines|Testing|Sample App|sample link|Lyca Alien Roslinda|Abegail Minoza|Marvin Marzon|This is the detailed description of the services.|Final Report (Dec 31, 2025)<br>2. Source Code<br>3. Documentation|$5,000 fixed price for the project|Laptop, Project Access Credentials, Test Environment|
      |SQA Tester 12|SQA TEST 03|Ongoing|The SQA Tester will execute test cases, identify and document defects, and verify fixes to ensure software meets quality standards.|We're seeking a meticulous SQA Tester to play a critical role in our product development lifecycle, ensuring the delivery of high-quality software to our users.|5|8/30/2025|Fixed|10|15 hours/week|7|Beginner|Flexible|Phd|Computer Science|Beginner|Unit Testing|Expert|Integration Testing|English|Advanced|Philippines|Testing|Sample App|sample link|Lyca Alien Roslinda|Abegail Minoza|Marvin Marzon|This is the detailed description of the services.|Final Report (Dec 31, 2025)<br>2. Source Code<br>3. Documentation|$5,000 fixed price for the project|Laptop, Project Access Credentials, Test Environment|
      |SQA Tester 13|SQA TEST 03|Ongoing|The SQA Tester will execute test cases, identify and document defects, and verify fixes to ensure software meets quality standards.|We're seeking a meticulous SQA Tester to play a critical role in our product development lifecycle, ensuring the delivery of high-quality software to our users.|5|8/30/2025|Fixed|10|15 hours/week|7|Beginner|Flexible|Phd|Computer Science|Beginner|Unit Testing|Expert|Integration Testing|English|Advanced|Philippines|Testing|Sample App|sample link|Lyca Alien Roslinda|Abegail Minoza|Marvin Marzon|This is the detailed description of the services.|Final Report (Dec 31, 2025)<br>2. Source Code<br>3. Documentation|$5,000 fixed price for the project|Laptop, Project Access Credentials, Test Environment|
      |SQA Tester 14|SQA TEST 03|Ongoing|The SQA Tester will execute test cases, identify and document defects, and verify fixes to ensure software meets quality standards.|We're seeking a meticulous SQA Tester to play a critical role in our product development lifecycle, ensuring the delivery of high-quality software to our users.|5|8/30/2025|Fixed|10|15 hours/week|7|Beginner|Flexible|Phd|Computer Science|Beginner|Unit Testing|Expert|Integration Testing|English|Advanced|Philippines|Testing|Sample App|sample link|Lyca Alien Roslinda|Abegail Minoza|Marvin Marzon|This is the detailed description of the services.|Final Report (Dec 31, 2025)<br>2. Source Code<br>3. Documentation|$5,000 fixed price for the project|Laptop, Project Access Credentials, Test Environment|
      |SQA Tester 15|SQA TEST 03|Ongoing|The SQA Tester will execute test cases, identify and document defects, and verify fixes to ensure software meets quality standards.|We're seeking a meticulous SQA Tester to play a critical role in our product development lifecycle, ensuring the delivery of high-quality software to our users.|5|8/30/2025|Fixed|10|15 hours/week|7|Beginner|Flexible|Phd|Computer Science|Beginner|Unit Testing|Expert|Integration Testing|English|Advanced|Philippines|Testing|Sample App|sample link|Lyca Alien Roslinda|Abegail Minoza|Marvin Marzon|This is the detailed description of the services.|Final Report (Dec 31, 2025)<br>2. Source Code<br>3. Documentation|$5,000 fixed price for the project|Laptop, Project Access Credentials, Test Environment|
      |SQA Tester 16|SQA TEST 03|Ongoing|The SQA Tester will execute test cases, identify and document defects, and verify fixes to ensure software meets quality standards.|We're seeking a meticulous SQA Tester to play a critical role in our product development lifecycle, ensuring the delivery of high-quality software to our users.|5|8/30/2025|Fixed|10|15 hours/week|7|Beginner|Flexible|Phd|Computer Science|Beginner|Unit Testing|Expert|Integration Testing|English|Advanced|Philippines|Testing|Sample App|sample link|Lyca Alien Roslinda|Abegail Minoza|Marvin Marzon|This is the detailed description of the services.|Final Report (Dec 31, 2025)<br>2. Source Code<br>3. Documentation|$5,000 fixed price for the project|Laptop, Project Access Credentials, Test Environment|

  @admin @access_post_job @smoke
  Scenario: Verify that a user without "Post Job" access cannot view or access the Post Job functionality
    Then the user is logged in without Job Post access
      | adminEmail       | accessRight |
      | j3d@innodata.com | Job-Post    |
    When the user navigates to the main menu
    Then the 'Post A Job' navigation is clicked
    And the 'Post Job' button should not be visible or accessible

  @admin @access_match_candidate
  Scenario Outline: Verify that a user with "Match Candidate" access can access and use the Match Candidate functionality
    And the user navigates to the Job Management menu
    Then the "Match Candidate" button should be visible and accessible
    When the user clicks the "Match Candidate" button
      | jobName |
      |<jobName>|
    Then the Match Candidate page should be displayed
    Examples:
      | jobName    |
      | SQA Tester 09 |

  @admin @access_match_candidate @smoke
  Scenario: Verify that a user without "Match Candidate" access cannot view or access the Match Candidate functionality
    Then the user is logged in without Match Candidate access
      | adminEmail       | accessRight |
      | j3d@innodata.com | Job-Match   |
    When the 'Post A Job' navigation is clicked
    Then the "Match Candidate" button should not be visible or accessible

  @admin @access_update_job
  Scenario Outline: Verify that a user with the "Update Job" access right can see and use the Update functionality
    And the user navigates to the Job Management menu
    Then the "Update" button should be visible and accessible
    When the user clicks the "Update" button
      | jobName |
      |<jobName>|
    And updates the job fields
      | jobName | projectCode | jobType | jobDescription | jobOverview |
      |<jobName>|<projectCode>|<jobType>|<jobDescription>|<jobOverview>|
    And clicks the save button
    Then the changes should be successfully saved and reflected
    Examples:
      | jobName    | projectCode | jobType | jobDescription                                                                                                            | jobOverview                                                                                                                              |
      | SQA Tester 09 | SQA TEST 03 | Ongoing | The SQA Tester is responsible for executing test cases, logging defects, and validating fixes to ensure software quality. | We're looking for a detail-oriented SQA Tester to ensure high-quality software delivery through thorough validation and defect tracking. |

  @admin @access_update_job @smoke
  Scenario: Verify that a user without the "Update Job" access right cannot see or use the Update functionality
    And the user does not have "Update Job" access rights
      | adminEmail       | accessRight |
      | j3d@innodata.com | Job-Update  |
    When the user navigates to the Job Management menu
    Then the "Update" button should not be visible or accessible

  @admin @access_delete_job @smoke
  Scenario: Verify that a user without the "Delete Job" access right cannot see or use the Delete functionality
    And the user does not have "Delete Job" access
      | adminEmail       | accessRight |
      | j3d@innodata.com | Job-Delete  |
    When the user navigates to the Job Management menu
    Then the "Delete" button should not be visible or accessible

  @admin @access_delete_job
  Scenario Outline: Verify that a user with the "Delete Job" access right can see and use the Delete functionality
    And the user navigates to the Job Management menu
    Then the "Delete" button should be visible and accessible
    When the user clicks the "Delete" button for a job
      | jobName |
      |<jobName>|
    And a confirmation or success message should appear
#    Then the job should be successfully deleted
    Examples:
      | jobName    |
      | SQA Tester 09 |

#/** COULD NOT TESTED DUE TO UNAVAILABLE FUNCTIONALITY
#  Scenario: Verify that a user with the "Job Hold" access right can access and use the "Hold" functionality
#    And the user navigates to the Job Management menu
#    Then the "Hold" button should be visible and accessible
#      |jobName|
#      |SQA Tester|
#    And the user clicks the "Hold" button
#      |jobName|
#      |SQA Tester|
#    Then the selected project should be marked as "On Hold"
#      |jobName|
#      |SQA Tester|
#
#  Scenario: Verify that a user without the "Job Hold" access right cannot view or access the "Hold" functionality
#    Then the user does not have "Job Management - Hold" access
#    When the user navigates to the job management menu
#    Then the "Hold" button should not be visible or accessible
#**/







