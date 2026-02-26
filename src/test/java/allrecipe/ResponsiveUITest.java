 package allrecipe;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

    public class ResponsiveUITest extends BaseClass {

        @DataProvider(name = "screenResolutions", parallel = true)
        public Object[][] screenResolutions() {
            return new Object[][]{
                    {1920, 1080, "Desktop"},
                    {1024, 768, "Tablet"},
                    {375, 667, "iPhone"},
                    {360, 800, "Android"}
            };
        }

        @Test(dataProvider = "screenResolutions", groups = "technical")
        public void verifyResponsiveLayouts(int width, int height, String device) {

            System.out.println("📱 Checking: " + device + " (" + width + "x" + height + ")");

            getDriver().get(BASE_URL);

            getDriver().manage().window().setSize(new Dimension(width, height));

            getWait().until(ExpectedConditions.titleContains("Allrecipes"));

            Assert.assertTrue(
                    getDriver().getTitle().contains("Allrecipes"),
                    "Title mismatch on " + device
            );

            takeScreenshot("responsive_" + device);
        }
    }
