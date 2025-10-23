package TestBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {

    public static WebDriver driver;   // 🔹 make static so listeners can access
    public Properties p;

    @BeforeClass(groups= {"Sanity","Regression","Master"})
    @Parameters({"os","browser"})
    public void setup(String os, String br) throws IOException {
        // Load config.properties
        FileReader file = new FileReader("./src//test//resources//config.properties");
        p = new Properties();
        p.load(file);
        
        
        //remotely launch browser
        if(p.getProperty("execution_env").equalsIgnoreCase("remote"))
        {
        	DesiredCapabilities capabalities=new DesiredCapabilities();
        	
        	capabalities.setPlatform(Platform.WIN11);
        	
        	//os
        	if(os.equalsIgnoreCase("windows"))
        	{
        		capabalities.setPlatform(Platform.WIN11);
        	}
        	else if (os.equalsIgnoreCase("mac"))
        	{
        		capabalities.setPlatform(Platform.MAC);
        	}
        	else
        	{
        		System.out.println("No Matching os");
        		return;
        		
        	}
        	
        	//browsers
        	switch(br.toLowerCase())
        	{
        	case "chrome" : capabalities.setBrowserName("chrome"); break;
        	case "firefox" : capabalities.setBrowserName("firefox"); break;
        	default : System.out.println("No matching browser"); return;
        	}
        	
        	driver = new RemoteWebDriver(new URL("http://192.168.1.18:4444"),capabalities);
        }
        
        //locally launch browser
        if(p.getProperty("execution_env").equalsIgnoreCase("local"))
        {
            // Launch browser locally
            switch (br.toLowerCase()) {
                case "chrome": driver = new ChromeDriver(); break;
                case "edge": driver = new EdgeDriver(); break;
                case "firefox": driver = new FirefoxDriver(); break;
                default: System.out.println("Invalid Browser Name...."); return;
        	
        }

    
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(p.getProperty("appURL"));
        driver.manage().window().maximize();
    }

    @AfterClass(groups= {"Sanity","Regression","Master"})
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    // 🔹 Generate random email
    public String randomemail() {
        String randomstring = RandomStringUtils.randomAlphabetic(5);
        return randomstring + "@test.com";
    }

    // 🔹 Generate random alphanumeric
    public String randomALphaNumeric() {
        String genString = RandomStringUtils.randomAlphabetic(5);
        String genNumber = RandomStringUtils.randomNumeric(5);
        return (genString + "@" + genNumber);
    }

    // 🔹 Capture screenshot for failed tests
    public String captureScreen(String testName) throws IOException {
        String timeStamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);

        String destination = System.getProperty("user.dir") + "\\screenshots\\" + testName + "_" + timeStamp + ".png";
        File finalDestination = new File(destination);
        FileUtils.copyFile(source, finalDestination);

        return destination;
    }
}
