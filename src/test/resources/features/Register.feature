Feature: User Registration
@Register
Scenario: Register a new user successfully

Given User launches the browser
And User navigates to "http://automationexercise.com"
Then Home page should be visible

When User click on 'SignupLogin' button
Then 'New User Signup!' should be visible

When User enters name and email address
And User click 'Signup' button
Then 'ENTER ACCOUNT INFORMATION' should be visible 

When User fills account details
And User selects 'Sign up for our newsletter'
And User selects 'Receive special offers from our partners!'

And User fill address details
And User click on 'Create Account button'

Then ACCOUNT CREATED! message should be visible
When User click on 'Continue' button

Then User should be logged in as 'username'

When User click on 'Delete Account' button
Then 'ACCOUNT DELETED!' message should be visible
And User clicks 'Continue' button

Given User launches the browser
And User navigates to "http://automationexercise.com"
Then Home page should be visible

When User click on 'SignupLogin' button
Then 'New User Signup!' should be visible

And User Enter name and already registered email address
And User click 'Signup' button
Then Verify error 'Email address already exist!' is visible