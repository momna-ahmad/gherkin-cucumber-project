
package shop;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.datatable.DataTable;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class CartSteps {

    private final World world;

    public CartSteps(World world) {
        this.world = world;
    }

    @Given("the customer has an empty cart")
    public void theCustomerHasAnEmptyCart() {
        world.resetCart();
    }

    @When("the customer adds {int} {string}")
    public void theCustomerAdds(int quantity, String itemName) {
        try {
            world.getCart().addItem(itemName, quantity);
            world.setLastError(null);
        } catch (Exception ex) {
            world.setLastError(ex);
        }
    }

    @When("the customer removes {string}")
    public void theCustomerRemoves(String itemName) {
        world.getCart().removeItem(itemName);
    }

    @When("the customer applies discount code {string}")
    public void theCustomerAppliesDiscountCode(String code) {
        try {
            world.getCart().applyDiscountCode(code);
            world.setLastError(null);
        } catch (Exception ex) {
            world.setLastError(ex);
        }
    }

    @Then("the subtotal should be {money}")
    public void theSubtotalShouldBeMoney(Double expected) {
        assertEquals(
                expected,
                world.getCart().getDiscountedSubtotal(),
                0.001
        );
    }

    @Then("the shipping cost should be {money}")
    public void theShippingCostShouldBe(Double expectedShipping) {
        assertEquals(
                expectedShipping,
                world.getCart().getShippingCost(),
                0.001
        );
    }

    @Then("the total should be {double}")
    public void theTotalShouldBe(double expectedTotal) {
        assertEquals(
                expectedTotal,
                world.getCart().getTotal(),
                0.001
        );
    }

    @Then("the cart should not contain {string}")
    public void theCartShouldNotContain(String itemName) {
        assertFalse(world.getCart().containsItem(itemName));
    }

    @Then("the error message should be {string}")
    public void theErrorMessageShouldBe(String expectedMessage) {
        assertNotNull(
                world.getLastError(),
                "Expected an error but none was thrown"
        );

        assertEquals(
                expectedMessage,
                world.getLastError().getMessage()
        );
    }

    @When("the customer adds these items:")
    public void theCustomerAddsTheseItems(DataTable dataTable) {
        for (Map<String, String> row : dataTable.asMaps()) {
            String item = row.get("item");
            int quantity = Integer.parseInt(row.get("quantity"));

            try {
                world.getCart().addItem(item, quantity);
                world.setLastError(null);
            } catch (Exception ex) {
                world.setLastError(ex);
            }
        }
    }

    @When("the customer applies code {promoCode}")
    public void theCustomerAppliesCode(String code) {
        try {
            world.getCart().applyDiscountCode(code);
            world.setLastError(null);
        } catch (Exception ex) {
            world.setLastError(ex);
        }
    }
}
