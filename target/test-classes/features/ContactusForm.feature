Feature: ContactUsForm Test
@ContactForm
Scenario: 

Given verify user navigates to "http://automationexercise.com"
When verify home page is visible
And verify user click on 'Contact Us' button

Then verify 'GET IN TOUCH' is visible
And enter name, email, subject and message

And Click on upload file
And Click on 'Submit' button
And Click on 'Ok' button

Then Verify success message 'Success! Your details have been submitted successfully.' is visible
And Click 'Home' button and verify that landed to home page successfully


