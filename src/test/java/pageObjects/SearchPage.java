package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SearchPage extends BasePage {

    public SearchPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//input[@placeholder='Search']")
    WebElement searchfield;

    @FindBy(css = "button[class='btn btn-default btn-lg']")
    WebElement searchbtn;

    @FindBy(xpath = "//div[@class='caption']//h4/a")
    WebElement txt;

    @FindBy(xpath = "//div[@class='product-layout product-grid col-lg-3 col-md-3 col-sm-6 col-xs-12']//button[1]")
    WebElement addtocart;

    @FindBy(xpath = "//button[@class='btn btn-inverse btn-block btn-lg dropdown-toggle']")
    WebElement check_add_tocart;

    @FindBy(xpath = "//td[@class='text-left']//a[contains(text(),'iPhone')]")
    WebElement txt_atc;

    // Enter product name
    public void textfield() {
        searchfield.sendKeys("iphone");
    }

    // Click search button
    public void search() {
        searchbtn.click();
    }

    // Verify product exists
    public boolean is_product_exist() {

        String actualProduct = txt.getText();

        return actualProduct.equals("iPhone");
    }

    public void addtocartoption(){
        addtocart.click();
    }
    public void check_atc(){
        check_add_tocart.click();

    }
    public boolean product_txt(){

        String productname = txt_atc.getText().trim();
        return productname.equalsIgnoreCase("iPhone");
    }
}