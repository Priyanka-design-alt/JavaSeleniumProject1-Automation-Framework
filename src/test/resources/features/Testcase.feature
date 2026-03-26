Feature: TestcasePage Test
@TestcasePage
Scenario: Test Testcasepage landed successfully

Given User landed to "http://automationexercise.com"
When Home page should visible

Then Click on Test Cases button
And Verify user is navigated to test case page successfully