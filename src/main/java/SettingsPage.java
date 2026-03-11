import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SettingsPage extends BasePage {

    // 2. יצירת ENUM עבור התפריט הראשי
    public enum Main_Menu {
        SYSTEM("System"),
        ABOUT("About emulated device");

        private String text;
        Main_Menu(String text) { this.text = text; }
        public String getText() { return text; }
    }

    public SettingsPage(AndroidDriver driver) { super(driver); }

    // XPaths מותאמים לחיפוש טקסט באנדרואיד
    @AndroidFindBy(xpath = "//*[@text='System']")
    private WebElement systemOption;

    @AndroidFindBy(xpath = "//*[@text='About emulated device']")
    private WebElement aboutOption;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='System']")
    private WebElement systemHeader;

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='About emulated device']")
    private WebElement aboutHeader;

    // 3. גללי עד System ולחצי עליו
    public void findAndClickSystem() {
        boolean isFound = false;
        while (!isFound) {
            try {
                if (systemOption.isDisplayed()) {
                    systemOption.click();
                    isFound = true;
                }
            } catch (Exception e) {
                swipeDown(); // גלילה אם האלמנט טרם נראה על המסך
            }
        }
    }

    // ודאי שנכנסנו לתפריט SYSTEM
    public boolean verifySystemPage() {
        return wait.until(ExpectedConditions.visibilityOf(systemHeader)).isDisplayed();
    }

    // 4. לחצי על about Emulate device
    public void clickAbout() {
        wait.until(ExpectedConditions.elementToBeClickable(aboutOption)).click();
    }

    // 5. ודאי שעלה דף about Emulate device
    public boolean verifyAboutPage() {
        return wait.until(ExpectedConditions.visibilityOf(aboutHeader)).isDisplayed();
    }
}