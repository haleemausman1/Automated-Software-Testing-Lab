Feature: Shopping Cart Management
  As a shopper
  I want to manage items in my cart, apply discount codes, and see accurate totals
  So that I know how much I need to pay at checkout

  # --- Task 1B Scenarios ---

  Scenario: Add one item to an empty cart
    Given an empty shopping cart
    When I add 1 "Pen" to the cart
    Then the cart should contain 1 "Pen"
    And the subtotal should be $2.00

  Scenario: Add the same item twice
    Given an empty shopping cart
    When I add 2 "Notebook" to the cart
    And I add 3 "Notebook" to the cart
    Then the cart should contain 5 "Notebook"
    And the subtotal should be $25.00

  Scenario: Remove an item from the cart
    Given an empty shopping cart
    When I add 2 "Pen" to the cart
    And I add 1 "Notebook" to the cart
    And I remove "Pen" from the cart
    Then the cart should contain 1 "Notebook"
    And the subtotal should be $5.00

  Scenario: Empty cart total is $0
    Given an empty shopping cart
    Then the subtotal should be $0.00
    And the total should be $0.00

  Scenario: Subtotal of mixed items
    Given an empty shopping cart
    When I add 2 "Pen" to the cart
    And I add 1 "Notebook" to the cart
    And I add 1 "Backpack" to the cart
    Then the subtotal should be $49.00

  Scenario: Shipping is charged when discounted subtotal is under $50
    Given an empty shopping cart
    When I add 1 "Backpack" to the cart
    Then the subtotal should be $40.00
    And the shipping cost should be $5.00
    And the total should be $45.00

  Scenario: Shipping is free when discounted subtotal is $50 or more
    Given an empty shopping cart
    When I add 1 "Headphones" to the cart
    Then the subtotal should be $60.00
    And the shipping cost should be $0.00
    And the total should be $60.00

  # --- Task 1E Negative Scenarios ---

  Scenario: Refuse adding zero quantity
    Given an empty shopping cart
    When I add 0 "Pen" to the cart
    Then an error "Quantity must be at least 1" should be shown
    And the subtotal should be $0.00

  Scenario: Refuse adding an eleventh unit of the same item
    Given an empty shopping cart
    When I add 10 "Pen" to the cart
    And I add 1 "Pen" to the cart
    Then an error "Maximum 10 of any one item in the cart" should be shown
    And the cart should contain 10 "Pen"

  Scenario: Removed item must not appear in the cart
    Given an empty shopping cart
    When I add 1 "Backpack" to the cart
    And I remove "Backpack" from the cart
    Then the cart should contain 0 items
    But "Backpack" should not be in the cart