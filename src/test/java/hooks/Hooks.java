package hooks;

import base.DriverFactory;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import io.cucumber.java.*;
import utils.ExtentManager;

public class Hooks {

    private static ExtentReports extent;
    private static ExtentTest test;

    @BeforeAll
    public static void beforeAll() {
        extent = ExtentManager.getInstance();
    }

    @Before
    public void setUp(Scenario scenario) {
        // Start driver
        DriverFactory.initDriver();

        // Start test in Extent
        test = extent.createTest(scenario.getName());
    }

    @After
    public void tearDown(Scenario scenario) {
        // Log test status
        if (scenario.isFailed()) {
            test.fail("❌ Scenario Failed: " + scenario.getName());
        } else {
            test.pass("✅ Scenario Passed: " + scenario.getName());
        }

        // Close driver
        DriverFactory.closeDriver();
    }

    @AfterAll
    public static void afterAll() {
        extent.flush();
    }
}
