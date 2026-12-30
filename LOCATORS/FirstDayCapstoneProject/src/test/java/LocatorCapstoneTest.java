import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class LocatorCapstoneTest {
    public static void main(String[] args) throws  Exception
    {
        WebDriver driver=new ChromeDriver();
        driver.get("D:\\NSR_SELENIUM\\FirstDayCapstoneProject\\index.html");
        driver.manage().window().maximize();
        //Task -1
        driver.findElement(By.id("username")).sendKeys("ANEKALLA SANDHYA");
        //Task - 2
        driver.findElement(By.name("password")).sendKeys("123456");
        //Task -3
        driver.findElement(By.cssSelector("#loginBtn")).click();
        //Task -4
        String heading=driver.findElement(By.tagName("h1")).getText();
        System.out.println("task 4 heading is : "+heading);
        //Task -5
        driver.findElement(By.linkText("Students")).click();
        driver.navigate().back();
        //Task -6
        driver.findElement(By.partialLinkText("Repo")).click();
        driver.navigate().back();
        //Task -7{{There is no class attribute so use rthe xpath or css
        driver.findElement(By.xpath("//*[@id=\'studentName\']")).sendKeys("ANEKALLA SANDHYA");
        //Task -8
        System.out.println(driver.findElement(By.xpath("//*[@id=\'studentPanel\']/h2")).getText());
        //To use class Name
        driver.findElement(By.className("action-btn")).click();
        //-===========================================LEVEL-2=========================--
        //Task-1
        driver.findElement(By.cssSelector("input[placeholder='Search by roll number']")).sendKeys("USED THE ATTRIBUTE");
        //Task-2
        driver.findElement(By.cssSelector("button.action-btn")).click();
        //Task -3
       List<WebElement> l=driver.findElements(By.cssSelector("input"));
       System.out.println("All innput elements count is"+l.size());
       //Task-4
        driver.findElement(By.cssSelector("input[id='studentEmail'][name='studentEmail']")).sendKeys("sandhyareddyanekalla@gmail.com");
        //Task-5
        driver.findElement(By.cssSelector("button[id='saveStudentBtn']")).click();
        //Task-6
        List<WebElement> allNavigationLinks=driver.findElements(By.cssSelector("nav#mainNav a"));
        for(WebElement link:allNavigationLinks)
        {
            System.out.println(link.getText());
        }
        //Task-7
        driver.findElement(By.cssSelector("input[type='email'][name='studentEmail']")).clear();
        driver.findElement(By.cssSelector("input[type='email'][name='studentEmail']")).sendKeys("CSE");
        //Task-8
            //use of child selector
      System.out.println("The child data :"+  driver.findElement(By.cssSelector("section > h2")).getText());
         //use decendent
        System.out.println("to get the Student name text label :"+driver.findElement(By.cssSelector("form label")).getText());

//--==========================LEVEL -3======================----------------------
        //Task -1
        System.out.println("To print the Student Management heading using its visible text :"+driver.findElement(By.xpath("//h2[contains(text(),'Student Management')]")).getText());
        //Task-2
        driver.findElement(By.xpath(" //button[normalize-space()='Search']")).click();
       //Task-3
        driver.findElement(By.xpath("//input[contains(@id,'student')]")).sendKeys("23761A0571");
        Thread.sleep(2000);
        //Task-4
        driver.findElement(By.xpath("//input[starts-with(@id,'student')]")).clear();
        driver.findElement(By.xpath("//input[starts-with(@id,'student')]")).sendKeys("23761A");
        //Task-5
        Thread.sleep(2000);
        driver.findElement(By.cssSelector("input[type='email'][name='studentEmail']")).clear();
        driver.findElement(By.xpath("//label[contains(text(),'Email')]/following::input[@id='studentEmail']")).sendKeys("sandh@gmail.com");
        //Task-6
        driver.navigate().refresh();
        System.out.println("SINGLE row elements");
        List<WebElement> row=driver.findElements(By.xpath("//table/tbody/tr[@data-roll='23CSE001']"));
        for(WebElement rowEle:row)
        {
            System.out.println(rowEle.getText());
        }
        //Task-7
       System.out.println("Here the only ele from the row is printing "+ driver.findElement(By.xpath("//table/tbody/tr[@data-roll='23CSE001']//button[contains(text(),'Edit')]")).getText());
        //Task-8
        driver.findElement(By.xpath("//input[@id='username' and @name='username']")).clear();
        driver.findElement(By.xpath("//input[@id='username' and @name='username']")).sendKeys("Heelo By using and");
        List<WebElement> secondRow=driver.findElements(By.xpath("//table/tbody/tr[2]"));
       System.out.println(secondRow.get(0).getText());
        //Task-10
        System.out.println("Using the child "+driver.findElement(By.xpath("//section/child::h2")).getText());
        System.out.println("Parent "+driver.findElement(By.xpath("//label/parent::section[@id='loginPanel']/following::section//h2")).getText());
        System.out.println("Using the decendants"+driver.findElement(By.xpath("//label/parent::section[@id='loginPanel']/descendant::label")).getText());
        System.out.println("Using the following-sibling and preceding-sibling "+driver.findElement(By.xpath("//label/parent::section[@id='loginPanel']/descendant::label/ following-sibling::input/preceding-sibling::label")).getText());

        //--==========================LEVEL-4==================================--------------
        //Task -1
        List<WebElement> rows=driver.findElements(By.xpath("//table/tbody/tr"));
        System.out.println("get the row count"+rows.size());
        //Task-2
        List<WebElement> links=driver.findElements(By.xpath("//a"));
        System.out.println("Links total in the webpage"+links.size());
        for(WebElement link:links)
        {
            System.out.println("Each link --"+link.getText());
        }
        //Task-3
        String s="23CSE003";
        driver.findElement(By.id("studentSearch")).clear();
        driver.findElement(By.id("studentSearch")).sendKeys(s);
        driver.findElement(By.id("searchBtn")).click();
        List<WebElement> listOfRollNo=driver.findElements(By.xpath("//table/tbody/tr/td[1]"));
        boolean k11=false;
        for(WebElement roll:listOfRollNo)
        {
            if(roll.getText().equals("s"))
            {
                k11=true;
                System.out.println("STUDENT FOUND");
            }
        }if(!k11) System.out.println("STUDENT NOT FOUND");
        driver.navigate().refresh();
        //Task-4
         List<WebElement> locatorsList=driver.findElements(By.xpath("//table/tbody/tr"));
         if(locatorsList.isEmpty())
         {
             System.out.println(" locator returns zero elements");
         }
         else if(locatorsList.size()==1)
         {
             System.out.println(" locator returns one element");
         }
         else {
             System.out.println("locators return "+locatorsList.size());
         }
         //Task-5
        try{
            driver.findElement(By.id("NoID"));
        }
        catch(Exception e)
        {
            System.out.println("ERROR ::-"+e.getClass().getSimpleName());
        }
        //Task-6
        System.out.println("Edit button from 23CSE001"+driver.findElement(By.xpath("//table/tbody/tr[1]//td//button[@class='action-btn editBtn']")).getText());
        //Task-7
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement searchButton = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("searchBtn"))
        );
        searchButton.click();
        //Task-8

        WebElement old=driver.findElement(By.id("username"));
        driver.navigate().refresh();
        try{
            old.sendKeys("SANDHYA");
        }
        catch(Exception e)
        {
            System.out.println("STALE");
        }
        driver.findElement(By.id("username")).sendKeys("SANDHYA");
        }
}
