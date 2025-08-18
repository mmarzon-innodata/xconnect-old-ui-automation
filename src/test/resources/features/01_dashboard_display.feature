Feature: Dashboard Display

  As an admin user
  I want to see the dashboard after logging in
  So that I can access my tools and information quickly

  Background:
    Given logged-in user as 'admin'

  @admin @dashboard
  Scenario: Display the admin dashboard after login
    Then the admin dashboard should be displayed