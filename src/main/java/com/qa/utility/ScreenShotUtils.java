package com.qa.utility;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.maven.surefire.shared.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenShotUtils {

	public static String takeScreenShot(WebDriver driver, String testName) {
		String timeStamp = new SimpleDateFormat("yyyyMMdd HHmmss" ).format(new Date());
		String path = "test-output/screenshot/"+testName+"_"+timeStamp+".png";
		File src= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		
		try {
			FileUtils.copyFile(src, new File(path));
		}catch(IOException e) {
			e.printStackTrace();
		}
		return null;
	}

}
