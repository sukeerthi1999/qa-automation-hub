package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SanityTest extends BaseTest {

    @Test
    public void verifyAppLaunch() {
        Assert.assertTrue(driver.getTitle().contains("OrangeHRM"));
    }
}
