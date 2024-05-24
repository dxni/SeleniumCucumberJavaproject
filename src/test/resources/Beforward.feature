@beforward
Feature:beforward UI and API Test

Rule: This a good place toput which bussines rules we are testing with this Feature

Scenario: As an user, I can see all the car marcas on the Marcas dropdown
    Given I navigate to the beforward Page
    Then I can verify that the number of car marcas is 138

@SearchAmount
Scenario Outline: As an user, I can validate that each make has the rigt amount on
    Given I navigate to the beforward Page
    When I select the car "<Make>"
    Then I can see it has "<Amount>" records in the results

        Examples:
            | Make | Amount|
            |Volvo  | 2,350 | 
            | Caterham | 1  | 
            | KING LONG | 13  | 
            | MITSUBISHI NICHIYU  | 13  | 


    