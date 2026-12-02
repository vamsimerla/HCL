package org.example;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class verifyurl {

    public static void main(String[] args) {

        System.out.println("Verification of amazon url");

        WebDriver driver;
        WebDriverManager.chromedriver().setup();


        driver = new ChromeDriver();

        driver.get("https://www.amazon.in");

    }
}