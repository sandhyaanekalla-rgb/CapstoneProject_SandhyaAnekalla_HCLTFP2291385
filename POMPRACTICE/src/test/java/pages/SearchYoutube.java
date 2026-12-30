package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.security.Key;

public class SearchYoutube {

    static WebDriver driver=null;
   static By textBar= By.xpath("//*[@id=\'center\']/yt-searchbox/div[1]/div/div/form/input");
   static By searchLogo=By.xpath("//*[@id=\'center\']/yt-searchbox/div[1]/div/button/span/span/div");
    public SearchYoutube(WebDriver driver)
    {
        this.driver=driver;
    }
    public static void searchInText(String text) {
        driver.findElement(textBar).sendKeys(text);
    }
    public static void searchButton()
    {
        driver.findElement(searchLogo).click();
    }
}
