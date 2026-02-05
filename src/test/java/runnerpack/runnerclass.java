package runnerpack;


import basepack.baseclass;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(features ="src/test/java/featurefile/intro.feature",glue ="stepdef" )

public class runnerclass extends baseclass {
@BeforeClass
    public static void start(){
        browserlaunch();

    }


@AfterClass
public static void end() throws InterruptedException {
        quit();
}




}
