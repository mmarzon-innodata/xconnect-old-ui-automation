Feature: Job Management Feature

  As an admin user with permission to post jobs
  I want to access and use the Post Job feature
  So that I can create new job listings in the system

  Background:
    Given logged-in user as 'admin'
    And the user has access to the Post Job functionality

  @admin @jobm
  Scenario: Verify that the user can post job
    When I am in the Job Management page
    And I click Post Job button
    Then I enter the job details
    |jobName|projectCode|jobType|jobDescription|jobOverview|
    |SQA Tester|SQATEST_02|Ongoing|The SQA Tester will execute test cases, identify and document defects, and verify fixes to ensure software meets quality standards.|We're seeking a meticulous SQA Tester to play a critical role in our product development lifecycle, ensuring the delivery of high-quality software to our users.|
    Then I enter perference details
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





