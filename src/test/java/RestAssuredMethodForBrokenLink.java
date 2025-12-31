import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.*;

public class RestAssuredMethodForBrokenLink {
    @Test
    public void BrokenLinkTest(){
        WebDriver driver=new ChromeDriver();
        List<String> ok=new ArrayList<>();
        List<String> not_ok=new ArrayList<>();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();
        List<WebElement> a=driver.findElements(By.tagName("a"));
       for (WebElement url:a){
           try {
           Response href=given().when().get(url.getAttribute("href"));
           int statusCode=href.getStatusCode();

        if(statusCode>=400 && statusCode<500){
            String link=url.getAttribute("href");
            not_ok.add(link);
            System.out.println("statusCode"+statusCode+ "  Link    "+link);

        }
        else{
            ok.add(url.getAttribute("href"));

        }


       }catch (Exception e){
           System.out.println(e.getMessage());
           }
       }

       driver.close();
    }
}
