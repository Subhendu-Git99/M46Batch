package campaign;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import config.BaseClass;
import pom.CreateCampaignPage;
import pom.HomePage;

@Listeners(listner.ListenerImplimentation.class)
public class CreateCampaignTest extends BaseClass {

    @Test(groups = "smoke")
    public void CreateCampaignWithMandatoryFieldTest() throws IOException {

        String CampaignName = elib.toReadDataFromExcelFile("Sheet3", 1, 0);
        String TargetSize = elib.toReadDataFromExcelFile("Sheet3", 1, 1);

        // Home Page
        HomePage hp = new HomePage(driver);
        hp.getCreatecampaign().click();

        // Create Campaign Page
        CreateCampaignPage cp = new CreateCampaignPage(driver);

        String cn = CampaignName + jlib.randomAlphabet();

        cp.getCampaignname().sendKeys(cn);
        cp.getTargetsize().clear();
        cp.getTargetsize().sendKeys(TargetSize);
        cp.getButton().click();

        WebElement toastMsg = hp.getToastmsg();
        slib.explicitWait(driver, toastMsg);

        String msg = toastMsg.getText();
        System.out.println(msg);

        Assert.assertTrue(msg.contains(cn));
    }

    @Test(groups = "smoke")
    public void CreateCampaignWithExpectedDateTest() throws IOException {

        String CampaignName = elib.toReadDataFromExcelFile("Sheet2", 1, 0);
        String TargetSize = elib.toReadDataFromExcelFile("Sheet2", 1, 1);

        HomePage hp = new HomePage(driver);
        hp.getCreatecampaign().click();

        CreateCampaignPage cp = new CreateCampaignPage(driver);

        String cn = CampaignName + jlib.randomAlphabet();

        cp.getCampaignname().sendKeys(cn);
        cp.getTargetsize().clear();
        cp.getTargetsize().sendKeys(TargetSize);
        cp.getExpectedadte().sendKeys(jlib.expectedDate());
        cp.getButton().click();

        WebElement toastMsg = hp.getToastmsg();
        slib.explicitWait(driver, toastMsg);

        String msg = toastMsg.getText();
        System.out.println(msg);

        Assert.assertTrue(msg.contains(cn));
    }

    @Test(groups = "regression")
    public void CreateCampaignWithStatusAndDescTest() throws IOException {

        String CampaignName = elib.toReadDataFromExcelFile("Sheet4", 1, 0);
        String Status = elib.toReadDataFromExcelFile("Sheet4", 1, 1);
        String Description = elib.toReadDataFromExcelFile("Sheet4", 1, 2);
        String TARGETSIZE = elib.toReadDataFromExcelFile("Sheet4", 1, 3);

        HomePage hp = new HomePage(driver);
        hp.getCreatecampaign().click();

        CreateCampaignPage cp = new CreateCampaignPage(driver);

        String cn = CampaignName + jlib.randomAlphabet();

        cp.getCampaignname().sendKeys(cn);
        cp.getTargetsize().clear();
        cp.getTargetsize().sendKeys(TARGETSIZE);
        cp.getCampaignstatus().sendKeys(Status);
        cp.getDescription().sendKeys(Description);
        cp.getButton().click();

        WebElement toastMsg = hp.getToastmsg();
        slib.explicitWait(driver, toastMsg);

        String msg = toastMsg.getText();
        System.out.println(msg);

        Assert.assertTrue(msg.contains(cn));
    }
}