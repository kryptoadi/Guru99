package utilities;

import org.testng.annotations.DataProvider;

public class DataProviders {

    @DataProvider(name="loginData")
    public Object[][] loginData()
            throws Exception {

        return ExcelUtils.getData(
                "src/test/resources/TestData.xlsx",
                "Login");
    }
}