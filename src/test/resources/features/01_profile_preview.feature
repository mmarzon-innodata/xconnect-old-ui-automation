Feature: Profile Feature Save And Preview/See Public View

  As a freelancer user with access to the profile page
  I want to save and preview my profile
  So that I can verify the public-facing information

  Background:
    Given logged-in user as 'freelancer'
    When I am in the profile page

  @freelancer
  Scenario: 1 - Verify the information in the save and preview
    Then update the job title 'Quality Analyst'
    And update the profile overview to 'This a third test update of the profile overview'
    And upload the profile photo 'pexels-rodolfoclix-1615776.jpg'
    Then I fill-in the personal details
      |firstName|lastName|birthDate|gender|civilStatus|
      |Marvin|Marzon|10/23/1994|Male|Single|
    And I fill-in the contacts details
      |phoneNumber|
      |0956231245123|
    And I fill-in the address details
      |country|city|postCode|
      |Philippines|Cebu City|6000|
    And I click the next button and verify
    Then I click Add New Language
    And I enter language details
      |language |proficiency|speakerType|
      |Filipino |Advanced|Native|
    And I click save in language form
    And click the next button of language tab
    Then I fill-in the availability details
      |hoursPerDay|schedule|
      |15|Night Shift|
    And I select job interests
      |jobInterests|
      |Accounting|
      |Agriculture|
    And I fill-in the rate details
      |rate|ratePref|
      |100|per Hour|
    And click the next button of work pref and verify
    Then I click Add button
    And I fill-in all the fields
      |jobTitle|companyName|dateJoined|dateLeft|jobDescription|
      |Automated Tester|Innodata Knowledge Services Inc.|2023|2025|Performed QA automation|
    And I will click the save button
    And click the close button of work experience
    And click the next button of work experience
    Then add the new skill by clicking the add new button
    And filling up the add new skill form
      |skill|proficiency|
      |tango|Advanced|
    And click the close button of skills training
    And click the next button of skill training
    Then I click Add New Education button
    And I input all the fields
      |school|address|course|major|field|highestLevel|gpa|yearGraduated|
      |CTU|Cebu City|BSIT|Computer Programming|Information Technology|Bachelor|90|2023|
    And I click on save button
    And click the close button of education
    And click the next button of education
    Then I enter all the fields
      |beneficiaryName|beneficiaryAddress|accountNumber|bankName|bankAddress|swiftCode|
      |John Doe|123 Elm Street|1234567890|ABC Bank|456 Oak Avenue|ABCDUS33|
    And I am going to click save button
    Then added new attachment document for the profile
      |attachment|documentType|validityDate|
      |Marvin Marzon's Resume.pdf|Resume|10/10/2030|
    And click the save and preview button of documents tab
    Then switch to the profile preview window
    And verify the main profile section
      |firstName|lastName|photoProfile|profileOverview|jobTitle|
      |Marvin|Marzon|pexels-rodolfoclix-1615776.jpg|This a third test update of the profile overview|Quality Analyst|
    And verify the language information
      |language|proficiency|speakerType|
      |Filipino|Advanced|Native      |
    And verify the preference information
      |hoursPerDay|schedule|rate|ratePref|
      |15|Night Shift|100|per Hour|
    And verify the skill information
      |skill|proficiency|
      |tango|Advanced|
    And verify the education information
      |school|address|course|major|field|highestLevel|gpa|yearGraduated|
      |CTU|Cebu City|BSIT|Computer Programming|Information Technology|Bachelor|90|2023|


  @freelancer
  Scenario: 2 - Verify the information in the see public view
    Then navigate to the see public view
    And verify the main profile section
      |firstName|lastName|photoProfile|profileOverview|jobTitle|
      |Marvin|Marzon|pexels-rodolfoclix-1615776.jpg|This a third test update of the profile overview|Quality Analyst|
    And verify the language information
      |language|proficiency|speakerType|
      |Filipino|Advanced|Native      |
    And verify the preference information
      |hoursPerDay|schedule|rate|ratePref|
      |15|Night Shift|100|per Hour|
    And verify the skill information
      |skill|proficiency|
      |tango|Advanced|
    And verify the education information
      |school|address|course|major|field|highestLevel|gpa|yearGraduated|
      |CTU|Cebu City|BSIT|Computer Programming|Information Technology|Bachelor|90|2023|