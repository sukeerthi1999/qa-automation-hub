package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import utils.DBUtils;

import java.sql.ResultSet;

public class DBValidationTest {

    @Test
    public void validateUserRecord() throws Exception {

        ResultSet rs =
                DBUtils.executeQuery(
                        "SELECT username FROM users WHERE id = 1"
                );

        rs.next();
        Assert.assertEquals(rs.getString("username"), "Admin");
    }
}
