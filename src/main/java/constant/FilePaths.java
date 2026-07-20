package constant;

import java.io.File;

public interface FilePaths {

    String CONFIG_FILE_PATH = "src" + File.separator + "main" + File.separator + "resources" + File.separator + "config"+ File.separator+"config.properties";
    String EXCEL_FILE_PATH = "src" + File.separator + "test"+ File.separator+"resources" + File.separator + "testData" + File.separator + "KamleshData.xlsx";
    String FAILED_TESTCASE_SCREENSHOT_PATH = "src"+ File.separator+"test"+ File.separator+"resources"+ File.separator+"failedScreenshot"+ File.separator+"%s.png";
}
