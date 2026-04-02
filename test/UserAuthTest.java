

import java.util.HashMap;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Student
 */
public class UserAuthTest {

    /**
     * Test of writeData method, of class UserAuth.
     */
    @Test
    public void testWriteData() {
        System.out.println("writeData");
        String user = "ThisUserThird";
        String pass = "12345";
        UserAuth.writeData(user, pass);
        // TODO review the generated test code and remove the default call to fail.
    }

    /**
     * Test of readData method, of class UserAuth.
     */
    @Test
    public void testReadData() {
        System.out.println("readData");
        HashMap<String, String> expResult = UserAuth.readData();
        HashMap<String, String> result = UserAuth.readData();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
    }
    
}
