package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.SearchPage;
import testBase.BaseClass;

public class TC003_Search_Product_Test extends BaseClass {

    @Test(groups = {"Functional","Master"})
    public void verify_product_search() {

        logger.info("******Starting TC003_Search_Product_Test******");

        try {

            SearchPage sp = new SearchPage(driver);

            sp.textfield();
            sp.search();

            boolean status = sp.is_product_exist();

            Assert.assertTrue(status);

            logger.info("Product found successfully");

        }
        catch (Exception e) {

            logger.error("Test failed: " + e.getMessage());

            Assert.fail();
        }

        logger.info("****** Finished TC003_Search_Product_Test ******");
    }
}