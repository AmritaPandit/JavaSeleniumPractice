import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class Broken_link {
    @Test
    public void day2_BrokenLink() throws InterruptedException, IOException {
        ArrayList<String> ok = new ArrayList<String>();
        ArrayList<String> not_ok = new ArrayList<>();
        WebDriver driver = new ChromeDriver();
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        driver.manage().window().maximize();
        List<WebElement> a = driver.findElements(By.tagName("a"));
        System.out.println(a.size());
        for (WebElement e : a) {
            try {

                System.out.println(e);
                String hrefLink = e.getAttribute("href");
                System.out.println(hrefLink);
                URL url = new URL(hrefLink);
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.setRequestMethod("GET");
                connection.connect();
                int responseCode = connection.getResponseCode();
                System.out.println("statusCode"+responseCode);
                if (responseCode == 200) {
                    ok.add("@@@" + hrefLink);
                    System.out.println("Not Broken link");
                } else {
                    not_ok.add("*****" + hrefLink);
                    System.out.println("Broken link");
                }
                connection.disconnect();

            } catch (Exception ex) {
                System.out.println(ex.getMessage());
            }

        }
        driver.quit();
    }
}
