import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v129.overlay.model.LineStyle;

import java.time.Duration;
import java.util.List;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)

public class TableScrapping {
    WebDriver driver;
    @BeforeAll
    public void setup(){
         driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    }
    @Test
    @DisplayName("Check if data can be scrapped from table sucessfully")
    public void tablescrap(){
        driver.get("https://dsebd.org/latest_share_price_scroll_by_value.php");
       List<WebElement> table= driver.findElements(By.className("table"));
       List<WebElement>allRows= table.get(1).findElements(By.tagName("tr"));
       for (WebElement row:allRows){
           List<WebElement>cells=row.findElements(By.tagName("td"));
           for (WebElement cell:cells){
               String data =cell.getText();
               System.out.print(" "+data+" ");
           }
           System.out.println(" ");
       }
    }


    @AfterAll
    public void closeDriver() {
        driver.quit();
    }
    


}
