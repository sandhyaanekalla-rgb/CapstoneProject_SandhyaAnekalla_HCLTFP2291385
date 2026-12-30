package com.selenium;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;



    public class FirstOperations {

        public static void main(String[] args) throws InterruptedException {
            //Task-1
            WebDriver driver=new ChromeDriver();
            driver.get("https://www.demoblaze.com/");
            //Task-2
            driver.manage().window().maximize();
            //Task-3
            System.out.println("Title of the page "+driver.getTitle());
            System.out.println("Current URL "+driver.getCurrentUrl());
            //Task-4
           WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
           WebElement monitor=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Monitors')]")));
           monitor.click();
           WebElement properties=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@class,'hrefch') and contains(text(),'ASUS Full HD')]")));
           properties.click();
           //Task-5
           Thread.sleep(2000);
            driver.navigate().back();
            Thread.sleep(2000);
            driver.navigate().forward();
            Thread.sleep(2000);
            driver.navigate().refresh();
            Thread.sleep(2000);
            driver.navigate().back();
            //Task-6
            String oldWindow=driver.getWindowHandle();
        driver.switchTo().newWindow(WindowType.TAB);
            driver.get("https://the-internet.herokuapp.com/");
          String newWindow=driver.getWindowHandle();
            //Task-7
            System.out.println("New page url-"+driver.getCurrentUrl()+" Also its Title-"+ driver.getTitle());
            driver.switchTo().window(oldWindow);
            System.out.println("old page url-"+driver.getCurrentUrl()+" Also its Title-"+ driver.getTitle());
            //Task-8
            driver.close();
            driver.switchTo().window(newWindow);
            //Task-9
            driver.findElement(By.xpath("//a[contains(@href,'/javascript_alerts')]")).click();
            driver.navigate().back();
            driver.findElement(By.xpath("//a[contains(text(),'Frames')]")).click();
            driver.navigate().back();
            driver.findElement(By.xpath("//a[contains(text(),'Frames')]")).click();
            String framesPage = driver.getWindowHandle();
            driver.navigate().back();
            driver.findElement(By.xpath("//a[contains(@href,'javascript_alerts')]")).click();
            Set<String> listOfWindows = driver.getWindowHandles();
            System.out.println(listOfWindows.size());
            //Task-10
            driver.findElement(By.xpath("//*[@id=\'content\']/div/ul/li[1]/button")).click();
            Alert alert=driver.switchTo().alert();
            alert.accept();
                System.out.println("Alert accepted");
                driver.findElement(By.cssSelector("#content > div > ul > li:nth-child(2) > button")).click();
                alert.dismiss();
                driver.findElement(By.xpath("//*[@id=\'content\']/div/ul/li[3]/button")).click();
                alert.sendKeys("TO LEARN SELENIUM");
                alert.accept();
            //Task-11
                driver.switchTo().window(newWindow);
                driver.navigate().to("https://the-internet.herokuapp.com/");
            driver.findElement(By.xpath("//a[contains(text(),'Frames')]")).click();
            WebElement iframe=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\'content\']/div/ul/li[2]/a")));
            iframe.click();
            WebElement files=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='content']/div/div/div[1]/div[1]/div[1]/button[1]/span")));
            files.click();
            driver.switchTo().frame(0);
            driver.findElement(By.xpath("//html/body[@id='tinymce']/child::p")).sendKeys("HELLO I AM LEARnING");
            Thread.sleep(2000);
            driver.switchTo().window(newWindow);
            driver.navigate().to("https://the-internet.herokuapp.com/");
            //Task-12
            Set<Cookie> cookies=driver.manage().getCookies();
            for(Cookie co:cookies)
            {
                System.out.println("NAME OF COOKIE--"+co.getName()+" VALUE OF COOKIE--"+co.getValue());
            }
            //Task-13{already explict is used for wait}
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
    //Task-14
            String currentTitle=driver.getTitle();
            driver.navigate().refresh();
            String afterRefresh=driver.getTitle();
            if(currentTitle.equals(afterRefresh))
             System.out.println("SAME before anfter refresh");
            else System.out.println(" changes");
    //Task-15
            driver.switchTo().newWindow(WindowType.TAB);
            driver.navigate().to("https://the-internet.herokuapp.com/drag_and_drop");
            driver.close();
            Thread.sleep(1000);
            driver.switchTo().window(newWindow);
            driver.quit();
        }
    }
