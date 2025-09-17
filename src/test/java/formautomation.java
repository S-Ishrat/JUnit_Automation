import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class formautomation {
    WebDriver driver;
    @BeforeAll
    public void setup(){
     driver = new ChromeDriver();
     driver.manage().window().maximize();
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

    }
    @Test
    public void formAutomate() throws InterruptedException {
        driver.get("https://www.digitalunite.com/practice-webform-learners");
        //accept cookies
        driver.findElement(By.id("onetrust-accept-btn-handler")).click();
        utils.scroll(driver,"500");


        //name fill
        driver.findElement(By.id("edit-name")).sendKeys("test");

        Thread.sleep(1000);
        //email fill
        driver.findElement(By.id("edit-number")).sendKeys("01234444446");

       //Date Handle
        driver.findElement(By.id("edit-date")).click();
        driver.findElement(By.id("edit-date")).sendKeys(Keys.CONTROL,"a",Keys.BACK_SPACE);
        driver.findElement(By.id("edit-date")).sendKeys("09/17/2025");

        utils.scroll(driver,"400");

        driver.findElement(By.id("edit-email")).sendKeys("user@test.com");
        driver.findElement(By.id("edit-tell-us-a-bit-about-yourself-")).sendKeys("hello");
        Thread.sleep(5000);
        //utils.scroll(driver,"500");
        driver.findElement(By.id("edit-age")).click();

        driver.findElement(By.id("edit-submit")).click();


        String ActualText= driver.findElement(By.id("block-pagetitle-2")).getText();
        System.out.println(ActualText);
        //Assertions
        String ExpectedText="Thank you for your submission!";
        Assertions.assertTrue(ActualText.contains(ExpectedText));

    }
    @AfterAll
    public void finish(){
        driver.quit();
    }

}
