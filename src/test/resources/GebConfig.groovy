import io.github.bonigarcia.wdm.WebDriverManager
import org.openqa.selenium.chrome.ChromeDriver
import org.openqa.selenium.chrome.ChromeOptions

// Sample configuration for legacy JSP UI testing.
baseUrl = System.getProperty("geb.baseUrl", "http://localhost:8080")

reportsDir = "build/geb-reports"

driver = {
    WebDriverManager.chromedriver().setup()

    ChromeOptions options = new ChromeOptions()
    options.addArguments("--headless=new")
    options.addArguments("--disable-gpu")
    options.addArguments("--window-size=1920,1080")

    new ChromeDriver(options)
}
