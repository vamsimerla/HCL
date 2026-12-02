package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Cookie;

public class cookies {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            // Open a website you are authorized to test
            driver.get("https://www.cookie.eu/sample-cookie-prompt");

            System.out.println("Website opened");

            // 1. ADD COOKIE
            Cookie newCookie = new Cookie.Builder(
                    "practiceCookie", "selenium123")
                    .path("/")
                    .build();

            driver.manage().addCookie(newCookie);

            System.out.println("Cookie added successfully");

            // 2. GET ALL COOKIES
            System.out.println("\nAll Cookies:");

            for (Cookie cookie : driver.manage().getCookies()) {
                System.out.println(
                        cookie.getName() + " : " +
                                cookie.getValue()
                );
            }

            // 3. GET PARTICULAR COOKIE
            Cookie selectedCookie =
                    driver.manage().getCookieNamed("practiceCookie");

            if (selectedCookie != null) {
                System.out.println("\nSelected Cookie:");
                System.out.println(selectedCookie.getName());
                System.out.println(selectedCookie.getValue());
            }

            // 4. DELETE PARTICULAR COOKIE
            driver.manage().deleteCookieNamed("practiceCookie");

            System.out.println("\nCookie deleted successfully");

            // 5. DELETE ALL COOKIES
            driver.manage().deleteAllCookies();

            System.out.println("All cookies deleted");

        } finally {
            driver.quit();
        }
    }
}