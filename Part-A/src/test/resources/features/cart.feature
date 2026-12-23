Feature: Shopping Cart
  Customers can add and remove items and calculate their order cost.

  Background:
    Given the cart is empty

  Rule: Customers can manage items in the cart

    @smoke
    Scenario: Add an item
      When I add 3 "Notebook"
      Then the cart should contain 3 "Notebook"
      And the subtotal should be $15.0

    @regression
    Scenario: Add the same item twice
      When I add 2 "Pen"
      And I add 4 "Pen"
      Then the cart should contain 6 "Pen"
      And the subtotal should be $12.0

    @smoke
    Scenario: Remove an item
      When I add 1 "Backpack"
      And I remove "Backpack"
      Then the cart should be empty
      But the cart should not contain "Backpack"

  Rule: Cart prices must be calculated correctly

    @smoke
    Scenario: Check empty cart total
      Then the total should be $0.0

    @regression
    Scenario: Calculate subtotal of different items
      When I add 1 "Backpack"
      And I add 3 "Pen"
      Then the subtotal should be $46.0

  Rule: Shipping depends on the order amount

    @regression
    Scenario: Check paid shipping
      When I add 2 "Notebook"
      Then the shipping should be 5.0
      And the total should be $15.0

    @regression
    Scenario: Check free shipping
      When I add 10 "Notebook"
      Then the shipping should be 0.0
      And the total should be $50.0

  Rule: Invalid actions must be handled correctly

    @negative
    Scenario: Add an item with zero quantity
      When I try to add 0 "Pen"
      Then the error message should be "Quantity must be at least 1"

    @negative
    Scenario: Exceed maximum item quantity
      When I add 10 "Notebook"
      And I try to add 1 "Notebook"
      Then the error message should be "Maximum quantity is 10"
      And the cart should contain 10 "Notebook"

    @negative
    Scenario: Check that a removed item is absent
      When I add 2 "Pen"
      And I add 1 "Backpack"
      And I remove "Pen"
      Then the cart should not contain "Pen"
      But the cart should contain 1 "Backpack"

  Rule: Discounts and shipping follow pricing conditions

    @regression
    Scenario Outline: Check discounts and shipping charges
      When I add these items
        | item       | quantity     |
        | Pen        | <pens>       |
        | Notebook   | <notebooks>  |
        | Backpack   | <backpacks>  |
        | Headphones | <headphones> |
      And I apply discount code "<code>"
      Then the discount result should be "<result>"
      And the total should be $<total>

      Examples: Valid discounts and shipping
        | pens | notebooks | backpacks | headphones | code   | result   | total |
        | 0    | 0         | 0         | 1          | SAVE10 | Accepted | 54.0  |
        | 7    | 5         | 0         | 1          | SAVE20 | Accepted | 99.0  |
        | 0    | 0         | 1         | 1          | SAVE20 | Accepted | 80.0  |
        | 2    | 1         | 1         | 0          | NONE   | Accepted | 54.0  |
        | 0    | 2         | 1         | 0          | NONE   | Accepted | 50.0  |

      @negative
      Examples: Invalid discount
        | pens | notebooks | backpacks | headphones | code  | result       | total |
        | 0    | 0         | 1         | 0          | WRONG | Invalid code | 45.0  |