package shop;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.*;

public class CartSteps {

    private Cart cart;
    private Exception lastError;

    @Given("an empty shopping cart")
    public void anEmptyShoppingCart() {
        cart = new Cart();
        lastError = null;
    }

    @When("I add {int} {string} to the cart")
    public void iAddItemToTheCart(int quantity, String itemName) {
        try {
            cart.addItem(itemName, quantity);
        } catch (IllegalArgumentException e) {
            lastError = e;
        }
    }

    @When("I remove {string} from the cart")
    public void iRemoveItemFromTheCart(String itemName) {
        cart.removeItem(itemName);
    }

    @Then("the cart should contain {int} {string}")
    public void theCartShouldContain(int expectedQuantity, String itemName) {
        assertEquals(expectedQuantity, cart.getQuantity(itemName));
    }

    @Then("the cart should contain {int} items")
    public void theCartShouldContainItems(int expectedTotalItems) {
        assertEquals(expectedTotalItems, cart.getTotalItemCount());
    }

    @Then("{string} should not be in the cart")
    public void shouldNotBeInTheCart(String itemName) {
        assertFalse(cart.containsItem(itemName));
    }

    @Then("the subtotal should be ${double}")
    public void theSubtotalShouldBe(double expectedSubtotal) {
        assertEquals(expectedSubtotal, cart.getSubtotal(), 0.001);
    }

    @Then("the shipping cost should be ${double}")
    public void theShippingCostShouldBe(double expectedShipping) {
        assertEquals(expectedShipping, cart.getShippingCost(), 0.001);
    }

    @Then("the total should be ${double}")
    public void theTotalShouldBe(double expectedTotal) {
        assertEquals(expectedTotal, cart.getTotal(), 0.001);
    }

    @Then("an error {string} should be shown")
    public void anErrorShouldBeShown(String expectedMessage) {
        assertNotNull(lastError, "Expected an error to be thrown, but none was.");
        assertEquals(expectedMessage, lastError.getMessage());
    }
}