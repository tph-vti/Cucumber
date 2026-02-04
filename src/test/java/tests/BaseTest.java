package tests;
import core.DriverManager;
import core.TestSettings;
import io.qameta.allure.Allure;

import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.Assert;
import org.testng.annotations.*;
import core.BasePage;
import utils.FileHelper;
import utils.Helper;
import java.net.MalformedURLException;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.util.List;

public class BaseTest extends Helper {
    protected DriverManager driverManager;
    protected BasePage basePage;

    /**
     * Setup executed before each test method.
     * Initializes WebDriver instance for the test.
     *
     * @param context TestNG test context
     * @throws MalformedURLException if hub URL is malformed
     */
    @BeforeClass
    public void setup(ITestContext context) throws MalformedURLException {
        logger.info("########################################");
        logger.info("[Setup] Starting test: {}", context.getName());
        logger.info("[Setup] Test class: {}", context.getCurrentXmlTest().getName());
        logger.info("[Setup] Environment: {}", TestSettings.TEST_ENV);
        logger.info("[Setup] Browser: {}", TestSettings.BROWSER_TYPE);
        logger.info("========================================");

        driverManager = new DriverManager();
        basePage = new BasePage();
        basePage.navigateTo(TestSettings.BASE_URL);
    }
    
    @BeforeTest
    public void beforeTest(ITestContext context) {
        String testName = context.getName();
        logger.info("[BeforeTest] Running test: " + testName);
    }

    @BeforeMethod
    public void beforeMethod(ITestContext context) {
        String methodName = context.getCurrentXmlTest().getName();
        logger.info("[BeforeMethod] Starting method: " + methodName);
    }

    @AfterMethod
    public void afterMethod(ITestResult result) {

        String methodName = result.getMethod().getMethodName();
        logger.info("[AfterMethod] Finished method: {}", methodName);

        if (result.getStatus() == ITestResult.FAILURE) {

            logger.error("Test Failed: {} - {}", result.getTestClass().getName(), methodName);

            if (DriverManager.getDriver() == null) {
                logger.error("Driver is null. Skip taking screenshot.");
                return;
            }

            try {
                // 1. Ensure screenshots directory exists
                String screenshotDir = System.getProperty("user.dir") + "/screenshots";
                Files.createDirectories(Paths.get(screenshotDir));

                // 2. Capture screenshot
                String screenshotPath = captureScreenshot(methodName + "_afterMethod");

                if (screenshotPath == null) {
                    logger.error("captureScreenshot returned null");
                    return;
                }

                // 3. Attach to Allure
                byte[] screenshotBytes = Files.readAllBytes(Paths.get(screenshotPath));
                Allure.addAttachment(
                        "Screenshot on Failure - " + methodName,
                        "image/png",
                        new java.io.ByteArrayInputStream(screenshotBytes),
                        "png"
                );

                logger.info("Screenshot captured at: {}", screenshotPath);

            } catch (Exception e) {
                logger.error("Exception while taking screenshot", e);
            }
        }
    }


    @AfterClass
    public void teardown(ITestContext context){
        logger.info("========================================");
        try{
            if (driverManager != null) {
                driverManager.quit();
                logger.info("[BaseTest]: WebDriver quit successfully");
            }
        } catch(Exception e){
            logger.error("[BaseTest]: Error during test teardown", e);
        }
        logger.info("########################################");
    }
    
    // Assertion Helpers
    /**
     * Verifies that a condition is true and logs the result.
     * @param condition
     * @param message
     */
    protected void verifyTrue(boolean condition, String message) {
        Assert.assertTrue(condition, message);
        logger.info("[ASSERTION PASSED] " + message);
    }

    /**
     * Verifies that a condition is false and logs the result.
     * @param condition
     * @param message
     */
    protected void verifyFalse(boolean condition, String message) {
        Assert.assertFalse(condition, message);
        logger.info("[ASSERTION PASSED] " + message);
    }

    /**
     * Verifies that two objects are equal and logs the result.
     * @param actual
     * @param expected
     * @param message
     */
    protected void verifyEquals(Object actual, Object expected, String message) {
        Assert.assertEquals(actual, expected, message);
        logger.info("[ASSERTION PASSED] " + message);
    }

    protected String getStringData(String fileName, String jsonPath) {
        return FileHelper.getString(fileName, jsonPath);
    }

    protected List<String> getListData(String fileName, String jsonPath) {
        return FileHelper.getList(fileName, jsonPath);
    }
}
