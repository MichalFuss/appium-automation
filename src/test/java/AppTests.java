import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.jupiter.api.*;
import java.net.URL;

import static org.junit.jupiter.api.Assertions.*;

public class AppTests {
    private static AndroidDriver driver;

    @BeforeEach
    public void setUp() throws Exception {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("android");
        options.setPlatformVersion("9.0");
        options.setDeviceName("emulator-5554");
        options.setAutomationName("UiAutomator2");
        options.setAppPackage("com.google.android.deskclock");
        options.setAppActivity("com.android.deskclock.DeskClock");
        options.setNoReset(false);
        options.setCapability("appium:fullReset", false); //

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), options); // [cite: 43]
    }

    @Test
    @DisplayName("משימה 1 - בדיקה מלאה של אפליקציית השעון")
    public void testClockTimer() throws InterruptedException {
        ClockPage clockPage = new ClockPage(driver);


        assertTrue(clockPage.isAppLoaded(), "האפליקציה לא עלתה בהצלחה");


        clockPage.goToTimer();


        clockPage.pressDigitOne();


        String enteredTime = clockPage.getEnteredTime();
        assertNotNull(enteredTime, "לא נקלטה שעה בתצוגה");
        System.out.println("Time entered: " + enteredTime);


        clockPage.startTimer();


        String timeBeforeWait = clockPage.getRunningTime();


        Thread.sleep(30000); //

        String timeAfterWait = clockPage.getRunningTime();
        assertNotEquals(timeBeforeWait, timeAfterWait, "הזמן לא התעדכן לאחר 30 שניות");
        System.out.println("Time after wait: " + timeAfterWait);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}