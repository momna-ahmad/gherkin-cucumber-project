Feature: Shopping Cart
  As a customer
  I want to add, remove, and price items in my shopping cart
  So that totals, discounts, shipping, and errors behave accurately

  Scenario: Add one item to the cart
    Given the customer has an empty cart
    When the customer adds 1 "Pen"
    Then the subtotal should be 2.00
    And the total should be 7.00

  Scenario: Add the same item twice increases quantity
    Given the customer has an empty cart
    When the customer adds 2 "Notebook"
    And the customer adds 3 "Notebook"
    Then the subtotal should be 25.00

  Scenario: Remove an item from the cart
    Given the customer has an empty cart
    When the customer adds 1 "Backpack"
    And the customer removes "Backpack"
    Then the cart should not contain "Backpack"
    And the subtotal should be 0.00

  Scenario: Empty cart total is zero
    Given the customer has an empty cart
    Then the subtotal should be 0.00
    And the total should be 0.00

  Scenario: Subtotal of mixed items
    Given the customer has an empty cart
    When the customer adds 2 "Pen"
    And the customer adds 1 "Backpack"
    Then the subtotal should be 44.00

  Scenario: Shipping is charged below fifty and free at fifty or more
    Given the customer has an empty cart
    When the customer adds 1 "Backpack"
    Then the shipping cost should be 5.00
    When the customer adds 2 "Notebook"
    Then the total should be 50.00
    And the shipping cost should be 0.00

  Scenario: Apply SAVE10 discount code
    Given the customer has an empty cart
    When the customer adds 1 "Headphones"
    And the customer applies discount code "SAVE10"
    Then the subtotal should be 54.00
    And the shipping cost should be 0.00

  Scenario: Refuse zero quantity
    Given the customer has an empty cart
    When the customer adds 0 "Pen"
    Then the error message should be "Quantity must be at least 1"

  Scenario: Refuse adding an eleventh unit
    Given the customer has an empty cart
    When the customer adds 10 "Pen"
    And the customer adds 1 "Pen"
    Then the error message should be "Cannot exceed maximum quantity of 10 for Pen"

  Scenario: Removed item must not appear in the cart
    Given the customer has an empty cart
    When the customer adds 1 "Headphones"
    And the customer removes "Headphones"
    But the cart should not contain "Headphones"