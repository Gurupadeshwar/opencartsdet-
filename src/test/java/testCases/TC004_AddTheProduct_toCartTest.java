package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import pageObjects.SearchPage;
import testBase.BaseClass;

public class TC004_AddTheProduct_toCartTest extends BaseClass {

    @Test(groups = {"Functional","Master"})
    public void add_to_cart(){

        logger.info("****** Starting TC004_AddTheProduct_toCartTest ******");
        try{
        SearchPage sp=new SearchPage(driver);
        sp.textfield();
        sp.search();
        sp.addtocartoption();
        Thread.sleep(2000);
        sp.check_atc();


        boolean status=sp.product_txt();
            Assert.assertTrue(status);
            logger.info("Product added to cart successfully");

    } catch (Exception e) {
            logger.error("Test failed: " + e.getMessage());

            Assert.fail();

        }

        logger.info("****** Finished TC004_AddTheProduct_toCartTest ******");
}
}
