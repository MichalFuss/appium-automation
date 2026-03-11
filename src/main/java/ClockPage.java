import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import org.openqa.selenium.WebElement;

public class ClockPage extends BasePage {
    public ClockPage(AndroidDriver driver) { super(driver); }

    @AndroidFindBy(id = "com.google.android.deskclock:id/action_bar_root")
    private WebElement mainAppContainer;

    @AndroidFindBy(id = "com.google.android.deskclock:id/tab_menu_timer")
    private WebElement timerTab;

    @AndroidFindBy(id = "com.google.android.deskclock:id/timer_setup_digit_1")
    private WebElement digit1;

    @AndroidFindBy(id = "com.google.android.deskclock:id/timer_setup_time")
    private WebElement timerInputDisplay;

    @AndroidFindBy(id = "com.google.android.deskclock:id/timer_setup_start")
    private WebElement startBtn;

    @AndroidFindBy(id = "com.google.android.deskclock:id/timer_time_text")
    private WebElement runningTimerDisplay;

    public boolean isAppLoaded() { return mainAppContainer.isDisplayed(); } //
    public void goToTimer() { timerTab.click(); }
    public void pressDigitOne() { digit1.click(); }
    public String getEnteredTime() { return timerInputDisplay.getText(); } //
    public void startTimer() { startBtn.click(); }
    public String getRunningTime() { return runningTimerDisplay.getText(); }
}