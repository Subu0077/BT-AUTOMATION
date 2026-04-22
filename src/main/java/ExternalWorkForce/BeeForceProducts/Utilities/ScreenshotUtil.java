package ExternalWorkForce.BeeForceProducts.Utilities;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.apache.commons.io.FileUtils;
import java.io.File;

public class ScreenshotUtil {
	public static String captureScreenshot(WebDriver driver,String testName) {

        if(driver == null) return "";

        try {

            TakesScreenshot ts = (TakesScreenshot) driver;

            File src = ts.getScreenshotAs(OutputType.FILE);

            String path = System.getProperty("user.dir")
                    + "/screenshots/" + testName + ".png";

            FileUtils.copyFile(src,new File(path));

            return path;

        } catch(Exception e) {

            System.out.println("Screenshot skipped");
            return "";
        }
    }
}
