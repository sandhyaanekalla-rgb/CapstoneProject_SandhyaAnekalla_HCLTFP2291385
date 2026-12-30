
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.Test;


public class LoginTest {

    private static final Logger log =
            LogManager.getLogger(LoginTest.class);

@Test
    public void loginTest() {

        log.info("Login test started");

        log.debug("Opening application");

        log.warn("Invalid login attempt");

        log.error("Login test failed");

        log.fatal("Critical error occurred");

    }
}
