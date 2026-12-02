package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class jdbc {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/qadbt";
        String dbUser = "root";
        String dbPassword = "PradeeP@123#";

        WebDriver driver = null;

        try {

            // STEP 1: Connect to MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    url, dbUser, dbPassword
            );

            System.out.println("DATABASE CONNECTED SUCCESSFULLY!");

            // STEP 2: Display database records
            System.out.println("\n========== GIT CREDENTIALS TABLE ==========");

            String tableQuery =
                    "SELECT name, username FROM gitcredentials";

            Statement st = con.createStatement();
            ResultSet tableRs = st.executeQuery(tableQuery);

            System.out.printf("%-15s %-20s%n",
                    "NAME", "USERNAME");

            while (tableRs.next()) {

                System.out.printf("%-15s %-20s%n",
                        tableRs.getString("name"),
                        tableRs.getString("username"));
            }

            tableRs.close();
            st.close();

            // STEP 3: Fetch  credentials
            String query =
                    "SELECT username, password FROM gitcredentials " +
                            "WHERE name = ? LIMIT 1";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, "Vamsi");

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String username = rs.getString("username");
                String password = rs.getString("password");

                System.out.println("\nCredentials fetched successfully!");
                System.out.println("Username: " + username);
                System.out.println("Password: ********");

                // STEP 4: Open Google Chrome
                System.out.println("\nOpening Google Chrome...");

                driver = new ChromeDriver();
                driver.manage().window().maximize();

                WebDriverWait wait = new WebDriverWait(
                        driver, Duration.ofSeconds(30)
                );

                // STEP 5: Open GitHub
                driver.get("https://github.com/login");

                System.out.println("GitHub opened successfully!");

                // STEP 6: Enter username
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.id("login_field")
                        )
                ).sendKeys(username);

                System.out.println("Username entered successfully!");

                // STEP 7: Enter password
                wait.until(
                        ExpectedConditions.visibilityOfElementLocated(
                                By.id("password")
                        )
                ).sendKeys(password);

                System.out.println("Password entered successfully!");

                // STEP 8: Click Sign in
                wait.until(
                        ExpectedConditions.elementToBeClickable(
                                By.name("commit")
                        )
                ).click();

                System.out.println("Sign in button clicked!");

                // STEP 9: Wait for login response
                Thread.sleep(5000);

                System.out.println("Current URL: " + driver.getCurrentUrl());
                System.out.println("Current Page: " + driver.getTitle());

                if (!driver.getCurrentUrl().contains("/login")) {
                    System.out.println("Login may have succeeded!");
                } else {
                    System.out.println(
                            "Login not completed. Check credentials or verification."
                    );
                }

            } else {

                System.out.println("Vamsi record not found!");

            }

            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {

            System.out.println("ERROR OCCURRED!");
            e.printStackTrace();

        } finally {

            if (driver != null) {

            }
        }
    }
}