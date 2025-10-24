Feature: Remove Product from cart

  This feature validates the complete flow of selecting a product from a category,
  Remove it from the cart
  
  
  @Login
  Scenario: Get User logtoken from login endpoint
    Given User adds required login headers
    When User adds basic authentication for login
    And User sends "POST" request to the login endpoint
    Then User should verify the status code is 200
    And User should verify the login response body contains firstName "Soumya" and save the logtoken


  @cart @clear
  Scenario: Verify cart is already empty
    Given User sets bearer authorization for ClearCart endpoint
    When User sends "GET" request to the ClearCart endpoint
    Then Verify the response status code is 400
    And Verify the response message is "Currently Your Cart is empty"

  @category @fetch
  Scenario: Get Category List and Save Grocery > Fruit & Nuts Subcategory
    Given User sets headers for CategoryList
    When User sends "GET" request to the CategoryList endpoint
    Then Verify the response status code is 200
    And Verify the response message is "OK"
    And Save the category ID for main category "Grocery" and subcategory "Fruit & Nuts"

  @product @fetch
  Scenario: Get Product List for selected category
    Given User sets headers for ProductList
    When User sets request body with category ID and page no "0"
    And User sends "POST" request to the ProductList endpoint
    Then Verify the response status code is 200
    And Verify the response contains product "Happilo 100% Natural Premium California Almonds | Premium Badam Giri"
    And Save the variant ID with specification "500 g"

  @cart @add
  Scenario: Remove product from cart
    Given User sets bearer authorization for AddToCart endpoint
    When User sets request body using saved variant ID
    And User sends "POST" request to the AddToCart endpoint
    Then Verify the response status code is 200
    And Verify the response message is "Product removed from cart"
