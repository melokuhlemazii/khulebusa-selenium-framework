package DefaultTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DefaultTest {
    WebDriver driver;

    @Test
    public void loginTest(){
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://khulebusa-enterprise.vercel.app/");

        driver.findElement(By.xpath("//a[@class='btn-primary text-sm']")).click();
        driver.findElement(By.id("email")).sendKeys("melomazibuko8@gmail.com");
        driver.findElement(By.id("password")).sendKeys("Melokuhle@1031");
        driver.findElement(By.xpath("//button[@type='submit']")).click();

        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
        By dashboardElement = By.xpath("//h1[@class='text-4xl sm:text-5xl md:text-7xl lg:text-8xl font-display text-foreground mb-4 sm:mb-6 animate-fade-in px-4']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(dashboardElement));

        boolean isDashboardVisible = driver.findElement(dashboardElement).isDisplayed();
        Assert.assertTrue(isDashboardVisible, "Login failed - Dashboard not visible");
    }
}
