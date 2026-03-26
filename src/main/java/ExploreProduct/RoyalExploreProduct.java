package ExploreProduct;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RoyalExploreProduct {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://royalmultiproductswebsite.vercel.app/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement viewAllProduct = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='View All Products →']")));

        viewAllProduct.click();

        //scroll down the product page
        JavascriptExecutor js = (JavascriptExecutor) driver;

// Scroll down slightly (e.g., 200 pixels)
        js.executeScript("window.scrollBy(0,200)");

    }
    }
