import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class BasicSelenium {
    public static <JavascriptExcecutor> void main(String[] args)
    {
        try {
            WebDriver driver = new ChromeDriver();
            //launc by using the get()
           // driver.get("https://youtube.com");
            //launch by using navigate() to()
            driver.navigate().to("https://www.selenium.dev/selenium/web/web-form.html");
            //launch by using the javascriptexecutor
            //GIVING THE INput to the textbox
           WebElement ele= driver.findElement(By.xpath("//*[@id='my-text-id']"));
            ele.sendKeys("ANEKALLA SANDHYA REDDY");
            //Password
            driver.findElement(By.name("my-password")).sendKeys("123456");
            driver.findElement(By.xpath("/html/body/main/div/form/div/div[1]/label[3]/textarea")).sendKeys("Today I gonna learn all basics of selenium");
           Boolean k= driver.findElement(By.name("my-disabled")).isEnabled();
           System.out.println("Here the disabled input "+k);
              String text=driver.findElement(By.xpath("/html/body/main/div/form/div/div[1]/label[5]/input")).getAttribute("value");
              System.out.println("GET THE TEXT FROM READ ONLY Tag"+text);
              WebElement dropDown=driver.findElement(By.className("form-select"));
              Select select=new Select(dropDown);
              select.selectByIndex(2);
             driver.findElement(By.id("my-options")).click();
             


            //To maximize the window
            driver.manage().window().maximize();
            //TO hold for 3 sec
            Thread.sleep(3000);
            //to minimize the window
            driver.manage().window().minimize();;
            //to close the current tab or window
            //driver.close();
            //to close all the tabs or windows which are opend using the particular driver
            //driver.quit();
        }
        catch(Exception e){
                System.out.println("error  occured"+e);
        }
        
    }
}
