package shop;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.java.ParameterType;
import io.cucumber.datatable.DataTable;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class CartSteps {

    private final World world;

    public CartSteps(World world) {
        this.world = world;
    }

    // Custom parameter type

    @ParameterType("\\$\\d+(?:\\.\\d+)?")
    public Double money(String value) {
        return Double.parseDouble(value.substring(1));
    }

    // Basic cart steps

    @Given("the cart is empty")
    public void createEmptyCart() {
        assertTrue(world.cart.isEmpty());
    }

    @When("I add {int} {string}")
    public void addProduct(int quantity, String item) {
        world.cart.addItem(item, quantity);
    }

    @When("I remove {string}")
    public void removeProduct(String item) {
        world.cart.removeItem(item);
    }

    @Then("the cart should contain {int} {string}")
    public void checkQuantity(int quantity, String item) {
        assertEquals(quantity, world.cart.getQuantity(item));
    }

    @Then("the subtotal should be {money}")
    public void checkSubtotal(double expected) {
        assertEquals(expected, world.cart.getSubtotal(), 0.001);
    }

    @Then("the cart should be empty")
    public void checkEmptyCart() {
        assertTrue(world.cart.isEmpty());
    }

    @Then("the cart should not contain {string}")
    public void checkRemovedProduct(String item) {
        assertEquals(0, world.cart.getQuantity(item));
    }

    @Then("the shipping should be {double}")
    public void checkShipping(double expected) {
        assertEquals(expected, world.cart.getShipping(), 0.001);
    }

    @Then("the total should be {money}")
    public void checkTotal(double expected) {
        assertEquals(expected, world.cart.getTotal(), 0.001);
    }

    // Negative scenarios

    @When("I try to add {int} {string}")
    public void tryAddingProduct(int quantity, String item) {
        world.error = null;

        try {
            world.cart.addItem(item, quantity);
        } catch (IllegalArgumentException e) {
            world.error = e;
        }
    }

    @Then("the error message should be {string}")
    public void checkErrorMessage(String expected) {
        assertNotNull(world.error);
        assertEquals(expected, world.error.getMessage());
    }

    // DataTable

    @When("I add these items")
    public void addMultipleItems(DataTable table) {

        for (Map<String, String> row :
                table.asMaps(String.class, String.class)) {

            String item = row.get("item");
            int quantity = Integer.parseInt(row.get("quantity"));

            if (quantity > 0) {
                world.cart.addItem(item, quantity);
            }
        }
    }

    // Discount steps

    @When("I apply discount code {string}")
    public void applyDiscount(String code) {

        world.error = null;

        if (!code.equals("NONE")) {
            try {
                world.cart.applyDiscount(code);
            } catch (IllegalArgumentException e) {
                world.error = e;
            }
        }
    }

    @Then("the discount result should be {string}")
    public void checkDiscountResult(String expected) {

        if (expected.equals("Accepted")) {
            assertNull(world.error);
        } else {
            assertNotNull(world.error);
            assertEquals(expected, world.error.getMessage());
        }
    }
}