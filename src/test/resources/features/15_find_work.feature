Feature: Find Work Page Features

  As a freelancer using the platform,
  I want to search for jobs, apply to them, save relevant postings, and view my job application statuses via designated panels,
  So that I can efficiently manage job opportunities and track my engagement on the platform.

  Background:
    Given logged-in user as 'freelancer'
    When I am in the freelancer landing page

#  @admin
#  Scenario Outline: Pre-Conditions in Find Work Page - setting up the project, user access, and job post
#    Given I am in the admin landing page
#    Then setting-up the project for the admin user '<adminUser>' through the project creation
#    |projectCode|projectName|projectDescription|projectManager|clientName|deliveryUnit|buHead|contractApprover|
#    |TST_MRV|Test Automation Sample|A test automation test data|Marvin Marzon|Test Client|Test DU|Test BU|Marvin Marzon|
#    And setting-up the user access for the admin user '<adminUser>' through the user management
#    |firstName|lastName|email|projectCode|projectName|
#    |Marvin|Marzon|j3d@innodata.com|TST_MRV|Test Automation Sample|
#    Then setting-up the job post for the admin user '<adminUser>' through the job management
#    |jobName|projectCode|jobType|jobDescription|jobOverview|requiredNoHeads|dueData|paymentModel|rateInUSD|weeklyLimit|projectDuration|experienceLevel|workSchedule|educationAttainedLevel|educationCourseTaken|skillProficiency|skillName|location|languageName|languageProficiency|assessmentName|toolAppName|toolAppLink|interviewerLevel|interviewerName|contractLevel|contractApproverName|
#    |Test Automation Job|TST_MRV|Ongoing|Test automation data for job description|Test automation data for job overview|5|12/25/2026|Hourly|12|30 hours/week|365|Expert|Fixed|Masters|BS in Computer Science|Expert|Java|Philippines|Bahasa Indonesia|Advanced|General Topics Assessment|Playwright|https://sample.com|1|Abegail Minoza|1|Marvin Marzon|
#    Examples:
#    |adminUser|
#    |Marvin Marzon|

#  ## Search Job scenarios ##
#  @freelancer @match_keyword
#  Scenario Outline: Verify that the search function returns results based on partial keyword matches
#    And I enter '<keywords>' into the job search bar
#    Then job listings should include titles or descriptions containing the keyword '<keywords>'
#    Examples:
#    |keywords|
#    |soft    |
#    |Software|
#    |SQA Tester|
#    |SQA Tester 10|
#
#  @freelancer @match_keyword
#  Scenario Outline: Verify that the system handles cases where no jobs match the search query
#    And I enter an unlikely keyword '<keywords>' into the job search bar
#    Then no job listings should be displayed
#    And a message should indicate that no jobs match the search criteria
#    Examples:
#    |keywords|
#    |dsjfjkdshfj|
#    |dshfihsd   |
#
#  @freelancer @job_applications
#  Scenario Outline: Verify that the applied job will be displayed from the job application panel
#    Then a job application has already been submitted for '<jobTitle>'
#    And I navigate to the Job Application Panel
#    Then the job titled '<jobTitle>' should appear in the list of applied jobs
#    Examples:
#      |jobTitle|
#      |SQA Tester 10|
#      |SQA Tester 11|
#
#  ## Job Application Panel scenarios ##
#  @freelancer @job_applications
#  Scenario Outline: Verify that the Job Application Panel shows only jobs the user has applied for
#    Then the panel should display only the jobs the user applied for
#      |<jobTitle1>|
#      |<jobTitle2>|
#    And the panel should not display any jobs that were not applied for
#      |<notJobTitle1>|
#      |<notJobTitle2>|
#    Examples:
#      |jobTitle1|jobTitle2|notJobTitle1|notJobTitle2|
#      |SQA Tester 10|SQA Tester 11|Something that is not job|Something that is not|
#
#  ## Current Projects Scenarios
#  @freelancer @current_projects
#  Scenario Outline: Verify that the Current Project panel displays the correct active project only
#    Then apply for a specific job
#      |<jobTitle>|
#    And switch user as a/an 'admin'
#    Then the freelancer user has been hired for a project
#      |jobTitle|freelancerName|dateStarted|dateEnded|rateInUSD|contractTemplate|
#      |<jobTitle>|<freelancerName>|<dateStarted>|<dateEnded>|<rateInUSD>|<contractTemplate>|
#    And logged-in user as 'freelancer'
#    Then find and confirm the contract in Contract for confirmation panel
#      |jobTitle|signatureUpload|
#      |<jobTitle>|<signatureUpload>|
#    And navigate to the Current Project panel
#    Then the panel should display key details of the active project
#      |<projectName>|
#    Examples:
#      |jobTitle|projectName|freelancerName|dateStarted|dateEnded|rateInUSD|contractTemplate|signatureUpload|
#      |SQA Tester 12|Software Development in Tests|Marvin Marzon|07/22/2025|07/22/2026|10|tests|sample-signature.svg|

  @freelancer @current_projects
  Scenario Outline: Verify that the "Current Project" panel displays the correct active project and excludes unrelated projects
    And the user views the "Current Project" panel on the right side of the screen
    Then the panel should display the details of the active project
      |<jobTitle1>|
    And the panel should not display information about any other or inactive projects
      |<notJobTitle1>|
      |<notJobTitle2>|
    Examples:
      |jobTitle1|notJobTitle1|notJobTitle2|
      |SQA Tester 12|Something that is not job|Something that is not|

  @freelancer @job_invites
  Scenario: Verify that the "Job Invites" panel appropriately indicates when no job invites have been received
    And the user views the "Job Invites" panel on the right side of the screen
    Then the panel should indicate that there are no new job invites

  @freelancer @job_invites
  Scenario Outline: Verify that new job invites received by the user are displayed in the "Job Invites" panel
    Given switch user as a/an 'admin'
    Then the freelancer user has received new job invites
      |freelancerFirstName|freelancerLastName|jobTitle|
      |<freelancerFirstName>|<freelancerLastName>|<jobTitle>|
    And logged-in user as 'freelancer'
    When the user views the "Job Invites" panel on the right side of the screen
    Then the panel should list the new job invites '<jobTitle>'

    Examples:
      |freelancerFirstName|freelancerLastName|jobTitle|
      |Marvin           |Marzon        |SQA Tester 13|

  @freelancer @apply_job
  Scenario Outline: Verify that the user can apply to a job
    Then the user searches for or selects a job '<jobTitle>'
    And the user clicks the "Apply Now" button
    Then a message for successful application should appear
    Examples:
      |jobTitle|
      |SQA Tester 14|

  @freelancer @save_job
  Scenario Outline: Verify that the user can save a job
    When the user searches for or selects a job '<jobTitle>'
    And the user clicks the "Save Job" button
    Then the job '<jobTitle>' should appear in the "Saved Jobs" tab
    Examples:
      |jobTitle|
      |SQA Tester 15|