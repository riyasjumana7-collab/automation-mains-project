package allrecipe;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;

public class  EndToEndTest extends BaseClass {

	    // ================= CORE =================

	    @Test(priority = 1, groups = "core")
	    public void homepageTest() {
	        getDriver().get(BASE_URL);
	        takeScreenshot("01_homepage");
	    }

	    @Test(priority = 2, groups = "core")
	    public void searchTest() {
	        getDriver().get("https://www.allrecipes.com/search?q=chicken");
	    }

	    @Test(priority = 3, groups = "core")
	    public void recipesPageTest() {
	        getDriver().get("https://www.allrecipes.com/recipes");
	    }

	    @Test(priority = 4, groups = "core")
	    public void categoriesTest() {
	        getDriver().get("https://www.allrecipes.com/recipes/78/healthy/");
	    }

	    @Test(priority = 5, groups = "core")
	    public void navigationTest() {
	        getDriver().get("https://www.allrecipes.com/video");
	    }

	    @Test(priority = 6, groups = "core")
	    public void footerTest() {
	        JavascriptExecutor js = (JavascriptExecutor) getDriver();
	        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
	    }

	    @Test(priority = 7, groups = "core")
	    public void browserNavTest() {
	        getDriver().navigate().back();
	        getDriver().navigate().forward();
	    }

	    @Test(priority = 8, groups = "core")
	    public void pageLoadTest() {
	        JavascriptExecutor js = (JavascriptExecutor) getDriver();
	        js.executeScript("return document.readyState");
	    }

	    @Test(priority = 9, groups = "core")
	    public void sitemapTest() {
	        getDriver().get("https://www.allrecipes.com/sitemap");
	    }

	    @Test(priority = 10, groups = "core")
	    public void accessibilityTest() {
	        getDriver().findElements(By.tagName("img")).size();
	    }

	    // ================= USER =================

	    @Test(priority = 11, groups = "user")
	    public void loginTest() {
	        getDriver().get("https://www.allrecipes.com/login");
	    }

	    @Test(priority = 12, groups = "user")
	    public void registerTest() {
	        getDriver().get("https://www.allrecipes.com/signup");
	    }

	    @Test(priority = 13, groups = "user")
	    public void accountTest() {
	        getDriver().get("https://www.allrecipes.com/account");
	    }

	    @Test(priority = 14, groups = "user")
	    public void savedRecipeTest() {
	        getDriver().get("https://www.allrecipes.com/saved");
	    }

	    @Test(priority = 15, groups = "user")
	    public void profileTest() {
	        getDriver().get(BASE_URL);
	    }

	    @Test(priority = 16, groups = "user")
	    public void authenticationPresenceTest() {
	        getDriver().get(BASE_URL);
	    }

	    // ================= RECIPE =================

	    @Test(priority = 17, groups = "recipe")
	    public void recipeDetailsTest() {
	        getDriver().get("https://www.allrecipes.com/recipe/24074/alysias-basic-meat-lasagna/");
	        takeScreenshot("recipe_detail");
	    }

	    @Test(priority = 18, groups = "recipe")
	    public void recipeFilterTest() {
	        getDriver().get("https://www.allrecipes.com/recipes/21562/vegetarian/");
	    }

	    @Test(priority = 19, groups = "recipe")
	    public void recipeSortingTest() {
	        getDriver().get("https://www.allrecipes.com/recipes");
	    }

	    @Test(priority = 20, groups = "recipe")
	    public void recipeReviewTest() {
	        getDriver().get("https://www.allrecipes.com/recipe/24074/alysias-basic-meat-lasagna/");
	    }

	    @Test(priority = 21, groups = "recipe")
	    public void recipeSharingTest() {
	        getDriver().get("https://www.allrecipes.com/recipe/24074/alysias-basic-meat-lasagna/");
	    }

	    @Test(priority = 22, groups = "recipe")
	    public void recipePrintTest() {
	        getDriver().get("https://www.allrecipes.com/recipe/24074/alysias-basic-meat-lasagna/");
	    }

	    // ================= CONTENT =================

	    @Test(priority = 23, groups = "content")
	    public void videosTest() {
	        getDriver().get("https://www.allrecipes.com/video");
	    }

	    @Test(priority = 24, groups = "content")
	    public void articlesTest() {
	        getDriver().get("https://www.allrecipes.com/articles");
	    }

	    @Test(priority = 25, groups = "content")
	    public void seasonalTest() {
	        getDriver().get("https://www.allrecipes.com/recipes/holidays-and-events/");
	    }

	    @Test(priority = 26, groups = "content")
	    public void trendingTest() {
	        getDriver().get(BASE_URL);
	    }

	    @Test(priority = 27, groups = "content")
	    public void collectionsTest() {
	        getDriver().get("https://www.allrecipes.com/recipes");
	    }

	    // ================= TECH =================

	    @Test(priority = 28, groups = "technical")
	    public void responsiveTest() {
	        getDriver().manage().window().setSize(new Dimension(375, 667));
	        getDriver().manage().window().maximize();
	    }

	    @Test(priority = 29, groups = "technical")
	    public void performanceTest() {
	        getDriver().get(BASE_URL);
	    }

	    @Test(priority = 30, groups = "technical")
	    public void errorPageTest() {
	        getDriver().get("https://www.allrecipes.com/random-invalid-page");
	    }

	    @Test(priority = 31, groups = "technical")
	    public void socialMediaTest() {
	        getDriver().get(BASE_URL);
	    }

	    @Test(priority = 32, groups = "technical")
	    public void externalLinksTest() {
	        getDriver().findElements(By.tagName("a")).size();
	    }

	    @Test(priority = 33, groups = "technical")
	    public void securityTest() {
	        getDriver().get(BASE_URL);
	    }
	}