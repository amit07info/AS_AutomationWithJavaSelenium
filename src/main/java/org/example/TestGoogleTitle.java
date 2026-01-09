package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class TestGoogleTitle {
    public static void main(String[] args) {
        // Setup chrome driver automatically
//        WebDriverManager.chromedriver().setup();

        WebDriver driver = new EdgeDriver();
        driver.get("https://www.google.com/");
        driver.manage().window().maximize();

        String site_title=driver.getTitle();
        System.out.println(site_title);

        driver.quit();
    }
}
//package org.example;
//
//import org.jspecify.annotations.Nullable;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import io.github.bonigarcia.wdm.WebDriverManager;
//
//import java.util.List;
//import java.util.Set;
//
//public class TestGoogleTitle {
//    public static void main(String[] args) {
//        // Setup chrome driver automatically
//        WebDriverManager.chromedriver().setup();
//
//        WebDriver driver = new ChromeDriver();
//        driver.get("https://www.google.com/");
//        driver.manage().window().maximize();
//        driver.getTitle();
//        driver.quit();
//    }
//}
