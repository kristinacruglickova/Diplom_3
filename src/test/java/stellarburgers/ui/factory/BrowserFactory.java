package stellarburgers.ui.factory;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class BrowserFactory {

    private BrowserFactory() {
    }

    public static WebDriver create(String browserName, boolean headless) {
        String browser = browserName == null ? "chrome" : browserName.trim().toLowerCase();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--no-sandbox");

        if (headless) {
            options.addArguments("--headless=new");
        }

        if ("yandex".equals(browser)) {
            Path yandexPath = resolveYandexBrowserPath();
            String browserVersion = resolveBrowserMajorVersion(yandexPath);
            WebDriverManager.chromedriver()
                    .browserBinary(yandexPath.toString())
                    .browserVersion(browserVersion)
                    .setup();
            options.setBinary(yandexPath.toString());
        } else if ("chrome".equals(browser)) {
            WebDriverManager.chromedriver().setup();
        } else {
            throw new IllegalArgumentException("Unsupported browser: " + browserName + ". Use chrome or yandex.");
        }

        return new ChromeDriver(options);
    }

    private static Path resolveYandexBrowserPath() {
        String localAppData = System.getenv("LOCALAPPDATA");
        List<Path> candidates = List.of(
                Path.of("C:\\Program Files\\Yandex\\YandexBrowser\\Application\\browser.exe"),
                Path.of("C:\\Program Files (x86)\\Yandex\\YandexBrowser\\Application\\browser.exe"),
                localAppData == null
                        ? Path.of("C:\\missing")
                        : Path.of(localAppData, "Yandex", "YandexBrowser", "Application", "browser.exe")
        );

        return candidates.stream()
                .filter(Files::exists)
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Яндекс Браузер не найден. Укажи корректный путь к браузеру или установи его."));
    }

    private static String resolveBrowserMajorVersion(Path browserBinary) {
        try {
            byte[] bytes = Files.readAllBytes(browserBinary);
            String ascii = new String(bytes, StandardCharsets.US_ASCII);
            Matcher matcher = Pattern.compile("(\\d+\\.\\d+\\.\\d+\\.\\d+)").matcher(ascii);

            while (matcher.find()) {
                String version = matcher.group(1);
                int major = Integer.parseInt(version.substring(0, version.indexOf('.')));
                if (major >= 70) {
                    return String.valueOf(major);
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("Не удалось прочитать бинарник Yandex Browser для определения версии: " + browserBinary, e);
        }

        throw new IllegalStateException("Не удалось определить версию Chromium в Yandex Browser: " + browserBinary);
    }
}
