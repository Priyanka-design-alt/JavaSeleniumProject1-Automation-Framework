Feature: Login Test
@Login
Scenario: Login with valid credentials

Given User navigates "http://automationexercise.com"
When User on home page

Then User click on 'Signup_Login' button
And User can view 'Login to your account'

When User enters correct email and password
And User clicks login button
Then User logged in and 'Logged in as username' is visible

When User Click 'Delete Account' button
Then User 'ACCOUNT DELETED!' is visible 

Given User navigates "http://automationexercise.com"
When User on home page

Then User click on 'Signup_Login' button
And User can view 'Login to your account'

When User enters incorrect email and password
And User clicks login button

And User should see error 'Your email or password is incorrect!'