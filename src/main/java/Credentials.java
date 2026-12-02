package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Credentials {
    public static void main(String[] args) {
        WebDriver driver;
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://www.github.com/login");
        driver.findElement(By.id("login_field")).sendKeys("vamsimerla");
        driver.findElement(By.id("password")).sendKeys("Vamsi@216126");
        driver.findElement(By.name("commit")).submit();


    }
}