//import io.appium.java_client.android.AndroidDriver;
//import org.openqa.selenium.remote.DesiredCapabilities;
//import org.testng.annotations.Test;
//
//import java.net.MalformedURLException;
//import java.net.URL;
//
//public class CalAppTest {
//    @Test
//    public void CalculatorAPK() throws MalformedURLException, InterruptedException {
//
//        DesiredCapabilities cap = new DesiredCapabilities();
//        cap.setCapability("platformName", "Android");
//        cap.setCapability("deviceName", "emulator-5554");
//        cap.setCapability("appPackage", "com.android.dialer");
//        cap.setCapability("appActivity", "com.android.dialer.main.impl.MainActivity");
//
//        AndroidDriver driver = new AndroidDriver (new URL("http://127.0.0.1:4723"), cap);

//        DesiredCapabilities cap = new DesiredCapabilities();
//        cap.setCapability("platformName", "Android");
//        cap.setCapability("appium:deviceName", "emulator-5554");
//        cap.setCapability("appium:appPackage", "com.android.dialer");
//        cap.setCapability("appium:appActivity", "com.android.dialer.main.impl.MainActivity");
//        cap.setCapability("appium:automationName", "UiAutomator2");
//
//        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), cap);
//
//
//
//
//        System.out.println("Session started successfully!");
//
//        Thread.sleep(5000);
//
//    }
//}


import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import java.io.File;
import java.net.MalformedURLException;git
import java.net.URL;

public class PhoneAppTest {
    public AndroidDriver driver;
    @BeforeSuite
    public void driverSetup() throws MalformedURLException {
//        File f = new File("src");
//        File fs= new File(f, "CalculatorYou-v3.1.2.apk");
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setDeviceName("emulator-5554");
        options.setAppPackage("com.android.dialer");
        options.setAppActivity("com.android.dialer.main.impl.MainActivity");

        options.setAutomationName("UiAutomator2");
//        options.setApp(fs.getAbsolutePath());  //Install APK
        // ✅ Appium 3.x and 2.x: no /wd/hub
        URL serverUrl = new URL("http://127.0.0.1:4723");

        driver = new AndroidDriver(serverUrl, options);
        System.out.println("✅ Session started successfully!");
    }
    @AfterSuite
    public void driverTeardown() throws MalformedURLException {
        driver.quit();
    }

    @Test
    public void PhoneAPK() throws MalformedURLException, InterruptedException {



        WebElement search = driver.findElement(By.id("com.android.dialer:id/search_box_start_search"));
        // Optionally, check placeholder text (if applicable)
        String placeholder = search.getText();
        Assert.assertEquals(placeholder, "Search contacts", "❌ Placeholder text does not match!");
        System.out.println("✅ Search box is visible and correct!");
        search.click();
        //Thread.sleep(2000);
        driver.findElement(By.xpath("//android.widget.EditText[@resource-id=\"com.android.dialer:id/search_view\"]")).sendKeys("Test");
        driver.findElement(By.id("com.android.dialer:id/primary")).click();
        Thread.sleep(5000);
        driver.findElement(By.id("com.android.dialer:id/incall_end_call")).click();



        Thread.sleep(10000);
    }
}
