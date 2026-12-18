package shop;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class CartSteps {
    private Cart cart;
    private Exception lastError;

    @Given("the customer has an empty cart")
    public void theCustomerHasAnEmptyCart() {
        this.cart = new Cart();
        this.lastError = null;
    }

    @When("the customer adds {int} {string}")
    public void theCustomerAdds(int quantity, String itemName) {
        try {
            cart.addItem(itemName, quantity);
            this.lastError = null;
        } catch (Exception ex) {
            this.lastError = ex;
        }
    }

    @When("the customer removes {string}")
    public void theCustomerRemoves(String itemName) {
        cart.removeItem(itemName);
    }

    @When("the customer applies discount code {string}")
    public void theCustomerAppliesDiscountCode(String code) {
        try {
            cart.applyDiscountCode(code);
            this.lastError = null;
        } catch (Exception ex) {
            this.lastError = ex;
        }
    }

    @Then("the subtotal should be {double}")
    public void theSubtotalShouldBe(double expectedSubtotal) {
        double actual = cart.getDiscountedSubtotal();
        assertEquals(expectedSubtotal, actual, 0.001);
    }

    @Then("the shipping cost should be {double}")
    public void theShippingCostShouldBe(double expectedShipping) {
        assertEquals(expectedShipping, cart.getShippingCost(), 0.001);
    }

    @Then("the total should be {double}")
    public void theTotalShouldBe(double expectedTotal) {
        assertEquals(expectedTotal, cart.getTotal(), 0.001);
    }

    @Then("the cart should not contain {string}")
    public void theCartShouldNotContain(String itemName) {
        assertFalse(cart.containsItem(itemName));
    }

    @Then("the error message should be {string}")
    public void theErrorMessageShouldBe(String expectedMessage) {
        assertNotNull(lastError, "Expected an error but none was thrown");
        assertEquals(expectedMessage, lastError.getMessage());
    }
}