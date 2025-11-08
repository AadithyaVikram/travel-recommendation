# travel-recommendation-platform

CASE-1:
As a backend developer, I want to implement a feature that automatically generates so that users can proceed with verifying their email as part of the account creation process.

Description
Given a user has successfully submitted a registration form with a valid email address,
When the registration endpoint is triggered,
Then the system should generate a six-digit numerical OTP,
And store the OTP with the user's email and an expiry time of 10 minutes in the database,
And send an email to the user containing the OTP with clear instructions for verification.

Acceptance
The OTP must be a six-digit numerical code.
The OTP, along with the user's email and expiry time (10 minutes from generation), must be stored securely in the database.
An email containing the OTP and clear instructions for verification must be sent immediately after OTP generation.
The system must handle email sending failures and ensure reliable delivery.

CASE-2:
As a backend developer, I want to create an endpoint to validate the OTP entered by the user, so that I can confirm the user's email address as verified if the OTP matches and is within the validity period.

Description
Given a user enters an OTP to validate their email,
When the OTP validation endpoint is triggered with the user's email and OTP,
Then the system should check that the OTP matches the one stored in the database for the given email,
And verify that the OTP is within its validity period,
And if valid, update the user's email status to "verified" in the database.
Acceptance
The endpoint must accept the OTP and the user's email as input.
The system must validate that the OTP matches the one stored in the database for the given email.
The system must check that the OTP is still within its validity period before confirming verification.
Upon successful validation, the user's email status should be updated to "verified" in the database.

CASE-3:
As a backend developer, I want to implement error handling for incorrect OTP entries, so that users are informed and can either retry or request a new OTP.

Description
Given a user enters an incorrect OTP,
When the OTP validation endpoint is triggered,
Then the system should identify the mismatch,
And respond with an appropriate error message,
And allow the user to retry entering the OTP or request a new one.

Acceptance
The system must identify and respond to incorrect OTP entries with an appropriate error message.
Users should be allowed a limited number of attempts before being temporarily blocked or required to request a new OTP.



