Feature: Logout Test
@Logout
Scenario: Logout User

Given Navigates to "http://automationexercise.com"
When User landed on home page

Then User click on 'Login' button
And 'Login to your account' should be visible

When Enter valid email and password
And User click on the login button
Then User logged in and 'Logged in as username' should be visible

And Click 'Logout' button
Then Verify that user is navigated to login page