Feature: Job Management Feature

  As an admin user with permission to post jobs
  I want to access and use the Post Job feature
  So that I can create new job listings in the system

  As a system enforcing role-based permissions
  I want to restrict or allow access to Job Management functionalities
  So that only authorized users can view and perform specific job-related actions

  Background:
    Given logged-in user as 'admin'
    And the user has access to the Post Job functionality

  @admin @jobm
  Scenario: Verify that a user with "Post Job" access can access and use the Post Job functionality
    When I am in the Job Management page
    And I click Post Job button
    Then I enter the job details
    |jobName|projectCode|jobType|jobDescription|jobOverview|
    |SQA Tester|SQATEST_02|Ongoing|The SQA Tester will execute test cases, identify and document defects, and verify fixes to ensure software meets quality standards.|We're seeking a meticulous SQA Tester to play a critical role in our product development lifecycle, ensuring the delivery of high-quality software to our users.|
    Then I enter preference details
    |numOfHeads|dueDate|paymentModel|rateInUSD|weeklyLimit|durationInDays|experienceLevel|workSched|
    |5|8/30/2025|Fixed|10|15 hours/week|7|Beginner|Flexible|
    And I enter education details
    |levelAttained|course|
    |Phd|Computer Science|
    Then I enter skills
    |skillsProficiency|skills|
    |Beginner         |Unit Testing|
    |Expert           |Integration Testing|
    Then I select location
    |location|
    |Philippines|
    Then I enter language and proficiency
    |language|proficiency|
    |English|Advanced|
    And I select assessment name
    |assessmentName|
    |Testing|
    Then I enter tools
    |appName|link|
    |Sample App|sample link|
    And I select interviewer
    |interviewerName|
    |Abegail Minoza|
    |Lyca Alien Roslinda|
    Then I select a contract approver
    |contractApproverName|
    |Marvin Marzon|
    Then I save the job
    And I should see a success message after posting the job

  @admin
  Scenario: Verify that user without Post Job access cannot view the "Post Job" button
    Then the user is logged in without Job Management access
    When the user navigates to the main menu
    Then the 'Post A Job' menu should not be visible
    And the 'Post Job' button should not be visible or accessible

  @admin
  Scenario: Verify that a user with "Match Candidate" access can access and use the Match Candidate functionality
    And the user navigates to the Job Management menu
    Then the "Match Candidate" button should be visible and accessible
      |jobName|
      |SQA Tester|
    When the user clicks the "Match Candidate" button
      |jobName|
      |SQA Tester|
    Then the Match Candidate page should be displayed

#  Scenario: Verify that a user without "Match Candidate" access cannot view or access the Match Candidate functionality
#    Then the user is logged in without Job Management access
#    When the user navigates to the Job Management menu
#    Then the "Match Candidate" button should not be visible or accessible






