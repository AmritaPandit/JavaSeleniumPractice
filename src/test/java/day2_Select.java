
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;


public class day2_Select {
    Set<String> selectedOptions=new HashSet<>();
    @Test
       public void day2() throws InterruptedException {
        System.out.println("SetValue"+selectedOptions);
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();
        WebElement option=driver.findElement(By.name("dropdown-class-example"));
        Select select=new Select(option);
        List<WebElement> options=select.getOptions();
        for(WebElement e:options){
            String value=e.getText();
            if(!selectedOptions.contains(value)){
            select.selectByVisibleText(value);
            selectedOptions.add(value);
            }
        }
    if(selectedOptions.size()==options.size()){
        System.out.println("All options selected");
        selectedOptions.removeAll(selectedOptions);
        System.out.println(selectedOptions);
    }


    }




}
