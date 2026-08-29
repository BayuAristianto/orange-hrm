package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {
    public static String capture(
            WebDriver driver,
            String testName
    ) {

        TakesScreenshot screenshot =
                (TakesScreenshot) driver;

        File source =
                screenshot.getScreenshotAs(
                        OutputType.FILE
                );

        String timestamp =
                new SimpleDateFormat(
                        "yyyyMMdd_HHmmss"
                ).format(new Date());

        File destination =
                new File(
                        "test-output/screenshots/"
                                + testName
                                + "_"
                                + timestamp
                                + ".png"
                );

        try {

            destination.getParentFile()
                    .mkdirs();

            Files.copy(
                    source.toPath(),
                    destination.toPath()
            );

            return destination
                    .getAbsolutePath();

        } catch (IOException e) {

            throw new RuntimeException(
                    "Failed to save screenshot",
                    e
            );
        }
    }

}
