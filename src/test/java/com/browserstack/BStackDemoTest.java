package com.browserstack;

import com.browserstack.SeleniumTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class BStackDemoTest extends SeleniumTest {

    @Test
    public void visitCynergyBankPagesAndAttemptLogin() throws Exception {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        List<String> urlsToVisit = Arrays.asList(
                "https://www.cynergybank.co.uk",
                "https://www.cynergybank.co.uk/business",
                "https://www.cynergybank.co.uk/property-finance/business-lending",
                "https://www.cynergybank.co.uk/property-finance/property-financing",
                "https://www.cynergybank.co.uk/property-finance/bridging-finance",
                "https://www.cynergybank.co.uk/property-finance/loan-completions-property-finance",
                "https://www.cynergybank.co.uk/property-finance/meet-our-property-finance-team",
                "https://www.cynergybank.co.uk/private-banking",
                "https://www.cynergybank.co.uk/personal",
                "https://www.cynergybank.co.uk/about-us",
                "https://www.cynergybank.co.uk/support",
                "https://www.cynergybank.co.uk/cynergy-business-finance",
                "https://www.cynergybank.co.uk/cynergy-business-finance/about-cynergy-business-finance",
                "https://www.cynergybank.co.uk/cynergy-business-finance/our-service",
                "https://www.cynergybank.co.uk/cynergy-business-finance/finance-solutions",
                "https://www.cynergybank.co.uk/cynergy-business-finance/deal-completions",
                "https://www.cynergybank.co.uk/cynergy-business-finance/meet-the-cynergy-business-finance-team"
        );

        // Visit first page
        driver.get(urlsToVisit.get(0));
        Thread.sleep(5000);

        // Accept cookies if visible
        try {
            WebElement cookieButton = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.id("onetrust-accept-btn-handler"))
            );
            cookieButton.click();
        } catch (TimeoutException e) {
            System.out.println("✅ Cookie consent not found or already accepted.");
        }

        // Visit other URLs
        for (int i = 1; i < urlsToVisit.size(); i++) {
            try {
                driver.get(urlsToVisit.get(i));
                Thread.sleep(5000);
                System.out.println("✅ Visited: " + urlsToVisit.get(i));
            } catch (Exception e) {
                System.out.println("⚠️ Failed to load " + urlsToVisit.get(i) + ": " + e.getMessage());
            }
        }

        // Attempt login
        driver.get("https://onlinebanking.cynergybank.co.uk/netteller-war/Login.xhtml");
        Thread.sleep(5000);

        // Fill username
        WebElement userId = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("form:userId"))
        );
        userId.sendKeys("sampleId");

        // Click next button
        driver.findElement(By.id("form:submitButton2")).click();

        // Wait for password field
        WebElement passwordInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("form:userPass"))
        );
        passwordInput.sendKeys("samplePassword");

        // Click login
        driver.findElement(By.id("form:submitButton")).click();

        Thread.sleep(5000);
        System.out.println("✅ Login attempt completed (credentials are dummy).");
    }
}
