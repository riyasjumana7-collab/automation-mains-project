 package allrecipe;



    import org.openqa.selenium.*;
    import org.testng.annotations.Test;

    import java.net.HttpURLConnection;
    import java.net.URL;
    import java.util.List;

    public class BrokenLinkDetection extends BaseClass {

        @Test(groups = "technical", priority = 34)
        public void verifyBrokenLinks() {

            getDriver().get(BASE_URL);

            List<WebElement> links = getDriver().findElements(By.tagName("a"));
            System.out.println("🔎 Total links found: " + links.size());

            for (WebElement element : links) {

                String url = element.getAttribute("href");

                if (url == null || url.isEmpty() || !url.startsWith("http"))
                    continue;

                try {
                    HttpURLConnection conn =
                            (HttpURLConnection) new URL(url).openConnection();

                    conn.setRequestMethod("HEAD");
                    conn.setConnectTimeout(5000);
                    conn.connect();

                    int responseCode = conn.getResponseCode();

                    if (responseCode >= 400) {
                        System.out.println("❌ Broken: " + url + " | " + responseCode);
                    } else {
                        System.out.println("✅ Valid: " + url);
                    }

                } catch (Exception e) {
                    System.out.println("⚠️ Error: " + url);
                }
            }
        }
    }
