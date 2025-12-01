package TestData;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;

public class AppiumTest {
    static AppiumDriver driver;

    public static void main(String[] args) throws MalformedURLException {
        openApp();
    }

    public static void openApp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName("sdk_gphone64_x86_64")
                .setUdid("emulator-5554")
                .setPlatformName("Android")
                .setPlatformVersion("16")
                .setAutomationName("UiAutomator2")
                .setAppPackage("io.appium.android.apis")
                .setAppActivity("io.appium.android.apis.ApiDemos")
                // optionally set noReset / fullReset etc
                .noReset();

        URL serverUrl = new URL("http://127.0.0.1:4723/"); // Appium 3 accepts root path
        driver = new AndroidDriver(serverUrl, options);

        // quick sanity: print session id
        System.out.println("Session id: " + driver.getSessionId());

        // cleanup after a short wait (or do your test steps)
        // driver.quit();
    }
}
