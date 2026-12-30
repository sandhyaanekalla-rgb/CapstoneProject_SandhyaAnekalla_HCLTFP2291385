package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.SearchYoutube;
public class SearchYoutubeTest {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.youtube.com/");
        driver.manage().window().maximize();
        SearchYoutube yt=new SearchYoutube(driver);
        yt.searchInText("Hello selenium");
        yt.searchButton();
        //driver.close();
    }


}
