 package allrecipe;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listener extends BaseClass implements ITestListener {

        @Override
        public void onTestFailure(ITestResult result) {

            String testName = result.getName();
            String path = takeScreenshot(testName);

            System.out.println("❌ FAILED: " + testName);
            System.out.println("📸 Screenshot: " + path);
        }

        @Override
        public void onTestSuccess(ITestResult result) {
            System.out.println("✅ PASSED: " + result.getName());
        }

        @Override
        public void onStart(ITestContext context) {
            System.out.println("🔥 SUITE STARTED");
        }

        @Override
        public void onFinish(ITestContext context) {
            System.out.println("🏁 SUITE FINISHED");
        }
    }
