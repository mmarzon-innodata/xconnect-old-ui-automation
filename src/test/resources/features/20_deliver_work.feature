Feature: Deliver Work Feature

  As a freelancer assigned with jobs,
  I want to manage my work by starting, completing, holding, or uploading timesheets,
  So that I can efficiently deliver and track my tasks through the platform.

  Background:
    Given logged-in user as 'freelancer'
    And I am in the freelancer landing page

  @active_jobs
  Scenario Outline: Verify that the user can view all assigned active jobs
    Then switch user as a/an 'admin'
    And the user has access to the Task Management functionality
      |adminEmail|accessRight|
      |<adminEmail>|<accessRight>|
    And create a task for a specific user
      |projectCode|jobName|taskDescription|freelancerName|
      |<projectCode>|<jobName>|<taskDescription>|<freelancerName>|
    And logged-in user as 'freelancer'
    When the user navigates to the "Active Job" tab
    Then the list should display all active jobs assigned to the user
      |taskDescription|
      |<taskDescription>|
    Examples:
      |adminEmail|accessRight|projectCode|jobName|taskDescription|freelancerName|
      |j3d@innodata.com|TaskManagement|SQA TEST 03|SQA Tester 16|Task - Sample Feature 10|Marvin Marzon|
      |j3d@innodata.com|TaskManagement|SQA TEST 03|SQA Tester 16|Task - Sample Feature 11|Marvin Marzon|

  @start_job
  Scenario Outline: Verify that the user can start an assigned job
    When the user navigates to the "Active Job" tab
    And clicks the "Start" button for a task '<taskDescription>'
    Then the job details should be displayed '<taskDescription>'

    Examples:
      |taskDescription|
      |Task - Sample Feature 10|

  @start_job_status
  Scenario Outline: Verify that clicking "Start" updates the job status to "On-Going"
    When the user navigates to the "Active Job" tab
    And clicks the "Start" button for a task '<taskDescription>'
    Then the task status should be updated to '<taskStatus>'
    Examples:
      |taskDescription|taskStatus|
      |Task - Sample Feature 10|On-going|

#/** NOT APPLICABLE AND NOT IMPLEMENTED
#  @complete_job_validation
#  Scenario: Verify that the user cannot complete the job if the output field is empty
#    When the user starts a job
#    And leaves the "output" field empty
#    And clicks the "Complete" button
#    Then the system should prevent job completion
#    And an error message should be displayed
#
#  @completed_output_check
#  Scenario: Verify that completed job displays the correct value in the output field
#    When the user navigates to the "Completed Jobs" tab
#    Then the job details should include the value entered in the "output" field
#
#*/

  @pending_job
  Scenario Outline: Verify that the user can set a job as pending
    When the user navigates to the "Active Job" tab
    And clicks the "Start" button for a task '<taskDescription>'
    And clicks the 'Pending' button of Task Modal
    Then the active task should be updated to '<taskStatus>' for the task '<taskDescription>'
    Examples:
      |taskDescription|taskStatus|
      |Task - Sample Feature 10|Pending|

  @resume_pending_job
  Scenario Outline: Verify that the user can resume a pending job
    Given a task '<taskDescription>' is in 'Pending' status
    And clicks the "Resume" button for a task '<taskDescription>'
    Then the job status should revert to '<taskStatus>'
    Examples:
      |taskDescription|taskStatus|
      |Task - Sample Feature 10|On-going|

  @hold_job
  Scenario Outline: Verify that the user can set a job as hold
    When clicks the "Start" button for a task '<taskDescription>'
    And enters a value '<remarks>' in the "remarks" field
    And clicks the 'Hold' button of Task Modal
#    Then the task status should be updated to '<taskStatus>'
    And the task '<taskDescription>' should appear in the "Hold" tab
    Examples:
      |taskDescription|remarks|
      |Task - Sample Feature 10|this is a tests remarks|

  @hold_job_remarks
  Scenario Outline: Verify that the hold job displays the entered remarks
    When the user navigates to the "Hold" tab
    Then the task '<taskDescription>' should include the value '<remarks>' from the "remarks" field
    Examples:
      |taskDescription|remarks|
      |Task - Sample Feature 10|this is a tests remarks|

  @complete_job
  Scenario Outline: Verify that the user can complete a job with all required fields filled
    When clicks the "Start" button for a task '<taskDescription>'
    And enters a value '<remarks>' in the "remarks" field
    And clicks the 'Complete' button of Task Modal
    And the task '<taskDescription>' should appear in the "Completed" tab
    Examples:
      |taskDescription|remarks|
      |Task - Sample Feature 11|this is a tests remarks|

  @completed_jobs
  Scenario Outline: Verify that the Completed tab contains all completed jobs
    When the user navigates to the "Completed Jobs" tab
    Then the tab should list all task '<taskDescription>' marked as completed
    Examples:
      |taskDescription|
      |Task - Sample Feature 11|

#/** NOT APPLICABLE IN TEST AUTOMATION
#  @timesheet_template
#  Scenario: Verify that the user can download the timesheet template
#    When the user navigates to the "Upload Timesheet" panel
#    And clicks the "Download Template" button
#    Then the template should be downloaded with required information
#
#  @upload_timesheet
#  Scenario: Verify that the user can upload a timesheet
#    When the user navigates to the "Upload Timesheet" panel
#    And selects a file
#    And clicks the "Upload" button
#    Then the timesheet should be uploaded successfully
#    And a confirmation message should be displayed
#**/