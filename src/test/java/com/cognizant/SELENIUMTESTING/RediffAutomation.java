//package com.cognizant.SELENIUMTESTING;
//
//import org.openqa.selenium.*;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import java.time.Duration;
//import java.util.List;
//import java.util.Set;
//
//public class RediffAutomation {
//
//    private static WebDriver driver;
//
//    public static void main(String[] args) {
//        try {
//            launchBrowser();
//            openRediffHomePage();
//            clickCreateAccount();
//            switchToNewWindow();
//            validateCreateAccountPage();
//            printAllLinks();
//            clickTermsAndConditions();
//            handleChildWindow();
//        } catch (Exception e) {
//            System.out.println("Exception occurred: " + e.getMessage());
//        } finally {
//            closeBrowser();
//        }
//    }
//
//    // Launch Browser
//    public static void launchBrowser() {
//        driver = new ChromeDriver();
//        driver.manage().window().maximize();
//    }
//
//    // Open Rediff Homepage
//    public static void openRediffHomePage() {
//        driver.get("https://www.rediff.com");
//    }
//
//    // ✅ Click on Create Account
//    public static void clickCreateAccount() {
//        WebElement createAccountLink = driver.findElement(By.linkText("Create Account"));
//        createAccountLink.click();
//    }
//
//    // Switch to Create Account Window
//    public static void switchToNewWindow() {
//        String parentWindow = driver.getWindowHandle();
//        Set<String> allWindows = driver.getWindowHandles();
//        for (String window : allWindows) {
//            if (!window.equals(parentWindow)) {
//                driver.switchTo().window(window);
//                break;
//            }
//        }
//    }
//
//    // Validate Create Account Page
//    public static void validateCreateAccountPage() {
//        String pageTitle = driver.getTitle();
//        if (pageTitle.contains("Rediffmail")) {
//            System.out.println("Create Rediffmail account page is opened");
//        } else {
//            System.out.println("Unexpected page title: " + pageTitle);
//        }
//    }
//
//    // Print All Links
//    public static void printAllLinks() {
//        List<WebElement> links = driver.findElements(By.tagName("a"));
//        System.out.println("Total number of links: " + links.size());
//        for (WebElement link : links) {
//            System.out.println(link.getAttribute("href"));
//        }
//    }
//
//    // Click Terms and Conditions
//    public static void clickTermsAndConditions() throws InterruptedException {
//        WebElement termsLink = driver.findElement(By.xpath("//a[text()='terms and conditions']"));
//        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", termsLink);
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='terms and conditions']")));
//        Thread.sleep(2000);
//        termsLink.click();
//    }
//
//    // Handle Child Window for Terms
//    public static void handleChildWindow() throws InterruptedException {
//        String parentWindow = driver.getWindowHandle();
//        Thread.sleep(2000);
//        Set<String> allWindows = driver.getWindowHandles();
//        for (String windowHandle : allWindows) {
//            if (!windowHandle.equals(parentWindow)) {
//                driver.switchTo().window(windowHandle);
//                break;
//            }
//        }
//        driver.manage().window().maximize();
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
//
////       String childTitle = driver.getTitle();
//        System.out.println("Child window title: " + childTitle);
//
//        if (childTitle.contains("Rediffmail: Terms and Conditions")) {
//            System.out.println("Child window title is validated");
//        } else {
//            System.out.println("Title does not match expected value");
//        }
//
//        driver.close();
//        driver.switchTo().window(parentWindow);
//    }
//
//    // Close Browser
//    public static void closeBrowser() {
//        if (driver != null) {
//            driver.quit();
//        }
//    }
//}