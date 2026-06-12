package utilities;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

public class ScreenshotUtil {

    public static String captureScreenshot(
            WebDriver driver,
            String testName) {

        try {

            try {

                Alert alert =
                        driver.switchTo()
                              .alert();

                alert.accept();

            } catch(Exception e) {

            }

            File folder =
                    new File("screenshots");

            if(!folder.exists()) {

                folder.mkdir();
            }

            File src =
                    ((TakesScreenshot)driver)
                    .getScreenshotAs(
                            OutputType.FILE);

            String path =
                    "screenshots/"
                    + testName
                    + ".png";

            FileUtils.copyFile(
                    src,
                    new File(path));

            return path;

        } catch(Exception e) {

            e.printStackTrace();
        }

        return null;
    }
}