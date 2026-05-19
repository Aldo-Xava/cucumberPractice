Feature: User Login
    @positive
    Scenario: Successful Login
      Given the user is on the nopCommerce login page
      When the user enters valid credentials (username:"aldoTest", password:"1234")
      And the user clicks on the Login button
      Then the user should be redirected to the My Account page
      And the user should see a welcome message (message:"Hola Esto es una prueba")
    @smoke
    Scenario:
      Given put the pointer in the field
      When user enter text (mytext:"wololo")
      And user clicks enter
      Then User watch an image