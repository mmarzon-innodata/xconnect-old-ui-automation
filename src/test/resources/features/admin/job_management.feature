Feature: Post Job Functionality

  As an admin user with permission to post jobs
  I want to access and use the Post Job feature
  So that I can create new job listings in the system

  Background:
    Given logged-in user as 'admin'
    And the user has access to the Post Job functionality

  Scenario Outline: User with access can post a job
    When the user navigates to the Job Management menu
    Then the "Post Job" button should be visible and enabled

    When the user clicks the "Post Job" button
    And the user fills in the required job details

    And the user clicks the "Save" button
    Then the job should be successfully posted
    And a success notification should appear

    Examples:
      |jobName|projectCode|jobType|jobDescription|jobOverview|
      |SQA Tester|SQATEST_02|Ongoing|The SQA Tester will execute test cases, identify and document defects, and verify fixes to ensure software meets quality standards.|We're seeking a meticulous SQA Tester to play a critical role in our product development lifecycle, ensuring the delivery of high-quality software to our users.|5|8/30/2025|Fixed|10|15 hours/week|7|Beginner|Flexible|Phd|Computer Science|Philippines|Sample App|sample link|
