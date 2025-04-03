package Opencart.Testcases;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import java.io.*;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;
import java.util.concurrent.TimeUnit;


public class BaseClass {

   public static WebDriver driver;
   public Logger logger;
   public Properties p;

   @BeforeClass
   @Parameters({"platformName","browserName"})
    public void setup(String platformName, String browserName) throws IOException {
       FileReader file = new FileReader("/Users/user/IdeaProjects/Opencart/src/config.properties");
       p = new Properties();
       p.load(file);
       logger = LogManager.getLogger(this.getClass());
       //PropertyConfigurator.configure("log4j.properties");

       //Remote
       if (p.getProperty("execution_env").equalsIgnoreCase("remote")) {
           DesiredCapabilities cap = new DesiredCapabilities();
           if (platformName.equalsIgnoreCase("mac")) {
               cap.setPlatform(Platform.MAC);
           } else if (platformName.equalsIgnoreCase("windows")) {
               cap.setPlatform(Platform.WIN11);
           } else if (platformName.equalsIgnoreCase("Linux")) {
               cap.setPlatform(Platform.LINUX);
           } else {
               System.out.println("no matching os");
               return;
           }

           //browser
           switch (browserName.toLowerCase()) {
               case "chrome":
                   cap.setBrowserName("chrome");
                   break;
               case "edge":
                   cap.setBrowserName("edge");
                   break;
               case "firefox":
                   cap.setBrowserName("firefox");
                   break;
           }

           driver = new RemoteWebDriver(new URL("http://192.168.101.104:4444/"), cap);

       }
       //Local
       if (p.getProperty("execution_env").equalsIgnoreCase("local")) {

           switch (browserName.toLowerCase()) {
               case "chrome":
                   driver = new ChromeDriver();
                   break;
               case "edge":
                   driver = new EdgeDriver();
                   break;
               case "firefox":
                   driver = new FirefoxDriver();
                   break;
               default:
                   System.out.println("Invalid browser name");
                   return;
           }
           //WebDriverManager.chromedriver().setup();
           //driver = new ChromeDriver();
           driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
           driver.manage().deleteAllCookies();
           logger.info("end point hit");
           driver.get(p.getProperty("url"));
       }}



       @AfterClass
       public void teardown () {

           driver.quit();
       }


       public String name () {
           String lastname = RandomStringUtils.randomAlphabetic(4);
           return lastname;
       }

       public String rndmail () {
           String mail = RandomStringUtils.randomAlphanumeric(7);
           return mail;
       }

       public String telephone () {
           String Telenum = RandomStringUtils.randomNumeric(9);
           return Telenum;
       }

       public String password () {
           String alphPassword = RandomStringUtils.randomAlphabetic(5);
           String numericpass = RandomStringUtils.randomNumeric(4);
           return (alphPassword + numericpass);
       }

    public String captureScreen (String tname) throws IOException {
        // Generate a timestamp for unique file naming
        String timeStamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());

        // Take a screenshot
        if (driver == null) {
            throw new IllegalStateException("WebDriver is not initialized.");
        }

        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
        File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

        // Create the target file path
        String targetDirectory = System.getProperty("user.dir") + "//Screenshots//";
        String targetFilePath = targetDirectory + tname + "_" + timeStamp + ".png";

        // Ensure the target directory exists
        try {
            Files.createDirectories(Paths.get(targetDirectory));
            Files.copy(sourceFile.toPath(), Paths.get(targetFilePath));
            System.out.println("Screenshot captured: " + targetFilePath);
        } catch (IOException e) {
            System.err.println("Error while capturing the screenshot: " + e.getMessage());
            throw e;
        }

        // Return the file path of the saved screenshot
        return targetFilePath;
    }






   /* public String captureScreen(String tname) throws IOException {
        // Generate a timestamp for unique file naming
        String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());

        // Take a screenshot
        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
        File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

        // Create the target file path
        String targetDirectory = System.getProperty("user.dir")+"/Screenshots/";
        String targetFilePath = targetDirectory + tname + "_" + timeStamp + ".png";

        // Ensure the target directory exists
        Files.createDirectories(Paths.get(targetDirectory));

        // Copy the source file to the target location
        Files.copy(sourceFile.toPath(), Paths.get(targetFilePath));

        return targetFilePath;
    }*/




        /*if (br.equals("safari")) {

            WebDriverManager.safaridriver().setup();
            driver = new SafariDriver();
        }

        if (br.equals("firefox")) {

            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        }

        if (br.equals("edge")) {

            WebDriverManager.edgedriver().setup();
            driver = new EdgeDriver();
        }*/




    }
