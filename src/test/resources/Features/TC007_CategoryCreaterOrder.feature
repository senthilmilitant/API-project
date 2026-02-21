@CategoryCreateOrder
Feature: Create Order from Category Selection via API
  This feature validates the complete flow of selecting a product from a category,
  adding it to the cart, managing address, and successfully placing an order.

  @Login
  Scenario: Get User logtoken from login endpoint
    Given User adds required login headers
    When User adds basic authentication for login
    And User sends "POST" request to the login endpoint
    Then User should verify the status code is 200
    And User should verify the login response body contains firstName "Senthil" and save the logtoken

  @cart @clear
  Scenario: Verify cart is already empty
    Given User sets bearer authorization for ClearCart endpoint
    When User sends "GET" request to the ClearCart endpoint
    Then Verify the response status code is 400
    And Verify the ClearCart response message is "Currently Your Cart is empty"

  @category @fetch
  Scenario: Get Category List and Save Grocery > Fruit & Nuts Subcategory
    Given User sets headers for category list
    When User sends "GET" request to the CategoryList endpoint
    Then User should verify the status code is 200
    And User should verify the category response message is "OK"
    And User saves the category ID for main category "Grocery" and subcategory "Fruit & Nuts"

  @product @fetch
  Scenario: Get Product List for selected category
    GivenUser sets headers for product list

    When User sets request body with saved category ID and page number "0"
    And User sends "POST" request to the ProductList endpoint
    Then Verify the response status code is 200
    And User saves the variant ID of product "Happilo 100% Natural Premium California Almonds | Premium Badam Giri"
    And User should verify the specification is "500 g"

  @cart @add
  Scenario: Add product to cart
    Given User sets bearer authorization to AddToCart endpoint
    When User sets request body and using saved variant ID
    And User sends "POST" request to  AddToCart endpoint
    Then User should verify the status code is 200
    And Verify the response message is "Product added in cart"

  @cart @get
  Scenario: Retrieve cart and save cart ID
    Given User sets bearer authorization for GetCart endpoint
    When User sends "GET" request to the GetCart endpoint
    Then User should verify the status code is 200
    And Verify the GetCart response message is "OK" Save the cart ID

  @address @add
  Scenario Outline: Add new address for order
    Given User adds headers and bearer authorization for accessing address endpoints
    When User adds request body for add new address "<first_name>","<last_name>","<mobile>","<apartment>","<state>","<city>","<country>","<zipcode>","<address>","<address_type>"
    Then User should verify the status code is 200
    And User sends "POST" request to addUserAddress endpoint
    And User should verify the addUserAddress response message matches "Address added successfully" and save the address id

    Examples:
      | first_name | last_name | mobile     | apartment | state | city | country | zipcode | address         | address_type |
      | Senthil    | Kumar     | 9944152058 | Apt-123   | 35    | 4440 | 101     | 600100  | 123, OMR Street | Home         |

  @address @set
  Scenario: Set address for the cart
    Given User sets bearer authorization for SetAddress endpoint
    When User sets request body with saved address ID and cart ID
    And User sends "POST" request to the SetAddress endpoint
    Then User should verify the status code is 200
    And Verify the SetAddress response message is "Cart updated successfully"

  @order @create
  Scenario Outline: Place order using payment details
    Given User sets bearer authorization for Create Order endpoint
    When User sets request body to create order with "<payment_method>", "<card_no>", "<card_type>", "<month>", "<year>", "<cvv>"
    And User sends "POST" request to the Create Order endpoint
    Then Verify the response status code is 200
    And Verify the response message is "Order created successfully" and save the order id

    Examples:
      | payment_method | card_no          | card_type | month | year | cvv |
      | debit_card     | 5555555555552222 | visa      | 03    | 2024 | 123 |

  Scenario: Verify cart is already empty After the order
    Given User sets bearer authorization for ClearCart endpoint after the order
    When User sends "GET" request to the ClearCart endpoint after the order
    Then User should verify the status code is 200
    And Verify the ClearCart response message is "Cart has been cleared." after the order
