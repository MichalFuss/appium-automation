import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.junit.jupiter.api.*;
import java.net.URL;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SettingsTests {
    private static AndroidDriver driver;
    private SettingsPage settingsPage;

    @BeforeEach
    public void setUp() throws Exception {

        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("android");
        options.setPlatformVersion("9.0");
        options.setDeviceName("emulator-5554");
        options.setAutomationName("UiAutomator2");
        options.setAppPackage("com.android.settings");
        options.setAppActivity("com.android.settings.Settings");

        options.setNoReset(false);

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723/wd/hub"), options);
        settingsPage = new SettingsPage(driver);
    }

    @Test
    @DisplayName("ביצוע משימה 2 - אפליקציית הגדרות")
    public void testSettingsFlow() {

        settingsPage.findAndClickSystem();
        assertTrue(settingsPage.verifySystemPage(), "לא הגענו לדף System!");

        settingsPage.clickAbout();

        assertTrue(settingsPage.verifyAboutPage(), "לא הגענו לדף About!");

        System.out.println("סיימנו בהצלחה את הבדיקה עבור: " + SettingsPage.Main_Menu.ABOUT.getText());
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}