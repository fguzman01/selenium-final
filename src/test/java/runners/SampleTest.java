package runners;

import org.testng.Assert;
import org.testng.annotations.Test;

public class SampleTest {

    @Test
    public void sampleTestShouldPass() {
        Assert.assertTrue(true, "Sample test passed");
    }
}