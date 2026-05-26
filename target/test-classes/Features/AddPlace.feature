Feature: Validate add place api's 



@AddPlace @Regression
Scenario Outline: Validate adding place by using Add place api 

Given Add place payload "<name>" "<language>" "<address>"
When User calls "AddPlaceApi" with "POST" https method
Then API get success with status code 200
And  "status" in response body is "OK"
And "scope" in response body is "APP"
And verify placeid created maps to "<name>" using "GetPlaceApi"

Examples:
| name   | language  | address       |
| chetan | kANNADA   | BTM 2nd stage |


@deleteplace @Regression
Scenario: Delete the added place using delete api

Given Delete place payload
When User calls "DeletePlace" with "DELETE" https method
Then API get success with status code 200
And "status" in response body is "OK"

