package shop;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {
    private final World world;

    public Hooks(World world) {
        this.world = world;
    }

    @Before
    public void setUp() {
        world.resetCart();
    }

    @AfterStep
    public void afterStep(Scenario scenario) {
        if (scenario.isFailed()) {
            String detail = "Failed step in scenario: " + scenario.getName()
                    + (world.getLastError() != null ? " | error=" + world.getLastError().getMessage() : "");
            scenario.log(detail);
        }
    }

    @After
    public void tearDown() {
        world.resetCart();
    }
}