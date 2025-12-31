import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class day2_frames {
    @Test
    public void framesDemo() throws InterruptedException {
//        By iframe=By.xpath("//legend[text()='iFrame Example']");
        WebDriver driver=new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();
        driver.getTitle();
        System.out.println("Title is:"+driver.getTitle());
        JavascriptExecutor  js=(JavascriptExecutor)driver;
        js.executeScript("window.scrollBy(0,1000)");
        System.out.println("hello1");
        driver.switchTo().frame("courses-iframe");
        System.out.println("hello2");
        driver.findElement(By.xpath("//a[@class='text-muted-foreground hover:text-primary transition-colors flex items-center gap-1 whitespace-nowrap' and text()='All-Access']")).click();
        driver.getTitle();
        System.out.println(" frame Title is:"+driver.getTitle());
        Thread.sleep(2000);
        System.out.println("hello3");
        driver.switchTo().defaultContent();
        js.executeScript("window.scrollBy(0,-1000)");
        WebElement selectdropdown = driver.findElement(By.name("dropdown-class-example"));
        Select sel=new Select(selectdropdown);
        sel.selectByVisibleText("Option1");
        Thread.sleep(6000);


    }

}
