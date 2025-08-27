package com.hrm.testcases;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.hrm.utilities.readconfighrm;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Baseclasshrm {

    readconfighrm readConfig = new readconfighrm();

    String url = readConfig.getbaseurl();
    String browser = readConfig.getbrowser();
    public static WebDriver driver;
    public static Logger logger;

    @BeforeClass
    public void setup() throws InterruptedException {
        switch (browser.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
                break;

            case "edge":
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                break;

            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;

            default:
                driver = null;
                System.out.println("Invalid browser specified in config.");
                return;
        }

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        logger = LogManager.getLogger(Baseclasshrm.class);
        driver.get(url);
        Thread.sleep(10000);
    }

    @AfterClass
    public void teardown() {
        if (driver != null) {
            driver.close();
            driver.quit();
        }
    }

    public void captureScreenShot(WebDriver driver, String testName) throws IOException {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        File dest = new File(System.getProperty("user.dir") + "//Screenshots//" + testName + ".png");
        FileUtils.copyFile(src, dest);
        System.out.println("Screenshot taken: " + dest.getAbsolutePath());
    }
}
