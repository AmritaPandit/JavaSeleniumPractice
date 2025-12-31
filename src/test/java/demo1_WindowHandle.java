import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import java.io.File;
import org.apache.commons.io.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Set;

public class demo1_WindowHandle {

    @Test
    public void demo() throws InterruptedException, IOException {
        WebDriver driver = new ChromeDriver();
        ExtentReports extent = new ExtentReports();
        ExtentSparkReporter report = new ExtentSparkReporter("target/report.html");
        ExtentTest test = extent.createTest("MyFirstTest") .
                log(Status.PASS, "This is a logging event for MyFirstTest, and it passed!");
        extent.attachReporter(report);
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();
        String parentId=driver.getWindowHandle();
        System.out.println("parentId:"+parentId);
        driver.findElement(By.xpath("//a[@id='opentab']")).click();
        Set<String> parentChild=driver.getWindowHandles();
        System.out.println("parentChild:"+parentChild);
       for(String childId:parentChild){
           if(!childId.equals(parentId)){
               driver.switchTo().window(childId);
               File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
               String path = "target/screenshot.png";
               FileUtils.copyFile(screenshot, new File(path));
               String base64Screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
              test.log(Status.PASS, "Login successful with screenshot ",
                      MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());

           }
       }
        System.out.println("Childwindowtitle"+driver.getTitle());
       driver.findElement(By.xpath("//ul[@class='navbar-nav ml-auto']/li/a[text()='Courses']")).click();
       Thread.sleep(2000);
       List<WebElement> alltargets=driver.findElements(By.xpath("//a[@target='_blank']"));
       String courseTarget="Learn GIT In depth with BitBucket- Practical work flows";
       for(WebElement target:alltargets){
           System.out.println(target.getText());
           if(target.getText().equalsIgnoreCase(courseTarget)){
               Thread.sleep(5000);
               JavascriptExecutor js=(JavascriptExecutor)driver;
               js.executeScript("arguments[0].scrollIntoView(true);",target);
               target.click();

           }
       }
        extent.flush();

    }
}
