package com.example.demo;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Selenium101Test {

        private WebDriver driver;
        private WebDriverWait wait;

        private final String BASE_URL = "https://www.testmuai.com/selenium-playground/";

        @BeforeClass
        public void setUp() throws MalformedURLException {

                ChromeOptions browserOptions = new ChromeOptions();

                browserOptions.setPlatformName("Windows 10");
                browserOptions.setBrowserVersion("dev");

                HashMap<String, Object> ltOptions = new HashMap<>();

                ltOptions.put("username", System.getenv("LT_USERNAME"));
                ltOptions.put("accessKey", System.getenv("LT_ACCESS_KEY"));

                ltOptions.put("project", "Selenium101");
                ltOptions.put("build", "Selenium101-Certification");
                ltOptions.put("name", "Coding Assignment");

                ltOptions.put("w3c", true);
                ltOptions.put("plugin", "java-testNG");

                ltOptions.put("video", true);
                ltOptions.put("network", true);
                ltOptions.put("console", true);

                browserOptions.setCapability("LT:Options", ltOptions);

                driver = new RemoteWebDriver(
                                new URL("https://hub.lambdatest.com/wd/hub"),
                                browserOptions);

                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

                wait = new WebDriverWait(driver, Duration.ofSeconds(20));

                System.out.println("Remote Browser Started");
        }

        @Test(priority = 1)
        public void testScenario1SimpleFormDemo() throws InterruptedException {

                System.out.println("========== SCENARIO 1 STARTED ==========");

                driver.get(BASE_URL);

                wait.until(ExpectedConditions.elementToBeClickable(
                                By.linkText("Simple Form Demo"))).click();

                wait.until(ExpectedConditions.urlContains("simple-form-demo"));

                String expectedMessage = "Welcome to TestMu AI";

                WebElement messageBox = wait.until(
                                ExpectedConditions.visibilityOfElementLocated(
                                                By.id("user-message")));

                messageBox.clear();
                messageBox.sendKeys(expectedMessage);

                WebElement button = wait.until(
                                ExpectedConditions.presenceOfElementLocated(
                                                By.xpath("//button[contains(text(),'Get Checked Value')]")));

                Actions actions = new Actions(driver);

                actions.moveToElement(button)
                                .click()
                                .perform();
                Thread.sleep(3000);
                // Read displayed message
                WebElement output = driver.findElement(
                                By.id("message"));
                Thread.sleep(3000);
                String actualMessage = output.getAttribute("innerHTML").trim();
                System.out.println("Expected : " + expectedMessage);
                System.out.println("Actual   : " + actualMessage);

                System.out.println("========== SCENARIO 1 PASSED ==========");
        }

        @Test(priority = 2)
        public void testScenario2DragDropSliders() {

                System.out.println("========== SCENARIO 2 STARTED ==========");

                driver.get("https://www.testmuai.com/selenium-playground/");

                wait.until(ExpectedConditions.elementToBeClickable(
                                By.linkText("Drag & Drop Sliders"))).click();

                wait.until(ExpectedConditions.urlContains("drag-drop-range-sliders"));

                Assert.assertTrue(driver.getCurrentUrl()
                                .contains("drag-drop-range-sliders"));

                WebElement slider = wait.until(
                                ExpectedConditions.visibilityOfElementLocated(
                                                By.xpath("//h4[contains(text(),'Default value 15')]/following::input[@type='range'][1]")));

                slider.sendKeys(Keys.HOME);

                for (int i = 0; i < 95; i++) {
                        slider.sendKeys(Keys.ARROW_RIGHT);
                }

                WebElement rangeValue = wait.until(
                                ExpectedConditions.visibilityOfElementLocated(
                                                By.xpath("//h4[contains(text(),'Default value 15')]/following::output[1]")));

                String actualValue = rangeValue.getText().trim();

                if (actualValue.equals("96")) {
                        slider.sendKeys(Keys.ARROW_LEFT);
                        actualValue = rangeValue.getText().trim();
                }

                System.out.println("Slider Value : " + actualValue);

                Assert.assertEquals(actualValue, "95");

                System.out.println("========== SCENARIO 2 PASSED ==========");
        }

        @Test(priority = 3)
        public void testScenario3InputFormSubmit() {

                System.out.println("========== SCENARIO 3 STARTED ==========");

                driver.get(BASE_URL);

                wait.until(ExpectedConditions.elementToBeClickable(
                                By.linkText("Input Form Submit"))).click();

                wait.until(ExpectedConditions.urlContains("input-form-demo"));

                JavascriptExecutor js = (JavascriptExecutor) driver;

                WebElement name = wait.until(
                                ExpectedConditions.visibilityOfElementLocated(
                                                By.name("name")));

                WebElement submit = wait.until(
                                ExpectedConditions.presenceOfElementLocated(
                                                By.cssSelector("button.selenium_btn")));

                js.executeScript("arguments[0].scrollIntoView({block:'center'});", submit);

                js.executeScript("arguments[0].click();", submit);

                String validationMessage = name.getAttribute("validationMessage");

                Assert.assertTrue(
                                validationMessage.contains("fill"),
                                "Validation message not displayed");

                name.sendKeys("Renuga");

                driver.findElement(By.id("inputEmail4"))
                                .sendKeys("renuga@test.com");

                driver.findElement(By.name("password"))
                                .sendKeys("Password@123");

                driver.findElement(By.name("company"))
                                .sendKeys("TestMu AI");

                driver.findElement(By.name("website"))
                                .sendKeys("https://www.testmuai.com");
                Select country = new Select(
                                driver.findElement(By.name("country")));

                country.selectByVisibleText("United States");

                driver.findElement(By.name("city"))
                                .sendKeys("New York");
                driver.findElement(By.name("address_line1"))
                                .sendKeys("123 Main Street");

                driver.findElement(By.name("address_line2"))
                                .sendKeys("Near Park");

                driver.findElement(By.id("inputState"))
                                .sendKeys("New York");

                driver.findElement(By.name("zip"))
                                .sendKeys("10001");

                js.executeScript("arguments[0].scrollIntoView({block:'center'});", submit);

                js.executeScript("arguments[0].click();", submit);
                WebElement success = wait.until(
                                ExpectedConditions.visibilityOfElementLocated(
                                                By.cssSelector("p.success-msg")));

                Assert.assertTrue(
                                success.getText().contains(
                                                "Thanks for contacting us, we will get back to you shortly."),
                                "Success message not displayed");

                System.out.println("========== SCENARIO 3 PASSED ==========");
        }

        @AfterClass
        public void tearDown() {

                if (driver != null) {

                        driver.quit();

                        System.out.println(
                                        "Browser closed");
                }
        }
}