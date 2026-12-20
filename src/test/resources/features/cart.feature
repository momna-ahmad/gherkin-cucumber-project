Feature: Shopping Cart
  As a customer
  I want to add, remove, and price items in my shopping cart
  So that totals, discounts, shipping, and errors behave accurately

  Background:
      Given the customer has an empty cart

  Scenario: Add one item to the cart
    Given the customer has an empty cart
    When the customer adds 1 "Pen"
    Then the subtotal should be $2.00
    And the total should be 7.00

  Scenario: Add the same item twice increases quantity
    Given the customer has an empty cart
    When the customer adds 2 "Notebook"
    And the customer adds 3 "Notebook"
    Then the subtotal should be $25.00

  Scenario: Remove an item from the cart
    Given the customer has an empty cart
    When the customer adds 1 "Backpack"
    And the customer removes "Backpack"
    Then the cart should not contain "Backpack"
    And the subtotal should be $0.00

  Scenario: Empty cart total is zero
    Given the customer has an empty cart
    Then the subtotal should be $0.00
    And the total should be 0.00

  Scenario: Subtotal of mixed items
    Given the customer has an empty cart
    When the customer adds 2 "Pen"
    And the customer adds 1 "Backpack"
    Then the subtotal should be $44.00

  Scenario: Shipping is charged below fifty and free at fifty or more
    Given the customer has an empty cart
    When the customer adds 1 "Backpack"
    Then the shipping cost should be 5.00
    When the customer adds 2 "Notebook"
    Then the total should be 50.00
    And the shipping cost should be $0.00

  Scenario: Apply SAVE10 discount code
    Given the customer has an empty cart
    When the customer adds 1 "Headphones"
    And the customer applies discount code "SAVE10"
    Then the subtotal should be $54.00
    And the shipping cost should be 0.00

Rule: Cart mutations and totals
  @regression
  Scenario: Add multiple items using a data table
    When the customer adds these items:
      | item     | quantity |
      | Backpack | 1        |
      | Notebook | 2        |
    Then the subtotal should be $50.00
    And the shipping cost should be $0.00

  @smoke @regression
  Scenario Outline: Discounts and shipping boundaries
    When the customer adds these items:
      | item       | quantity |
      | Headphones | <headphones> |
      | Backpack   | <backpack>   |
      | Notebook   | <notebook>   |
    And the customer applies code <promoCode>
    Then the subtotal should be <expectedSubtotal>
    And the shipping cost should be <expectedShipping>

    Examples:
      | headphones | backpack | notebook | promoCode | expectedSubtotal | expectedShipping |
      | 1          | 0        | 0        | SAVE10    | $54.00           | $0.00            |
      | 1          | 1        | 0        | SAVE20    | $80.00          | $0.00            |
      | 1          | 0        | 8        | SAVE20    | $80.00          | $0.00            |
      | 1          | 0        | 0        | NOPE      | $60.00           | $0.00            |
      | 0          | 1        | 1        | SAVE10    | $40.50           | $5.00            |
      | 0          | 1        | 2        | SAVE10    | $45.00           | $5.00            |

  @negative
  Scenario: Refuse zero quantity
    Given the customer has an empty cart
    When the customer adds 0 "Pen"
    Then the error message should be "Quantity must be at least 1"

Rule: Error rules
  @negative
  Scenario: Refuse adding an eleventh unit
    Given the customer has an empty cart
    When the customer adds 10 "Pen"
    And the customer adds 1 "Pen"
    Then the error message should be "Cannot exceed maximum quantity of 10 for Pen"

  @negative
  Scenario: Removed item must not appear in the cart
    Given the customer has an empty cart
    When the customer adds 1 "Headphones"
    And the customer removes "Headphones"
    Then the cart should not contain "Headphones"