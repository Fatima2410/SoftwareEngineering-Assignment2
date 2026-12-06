import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

public class AddProjectTest {

  private ProjectBridge bridge =
    ProjectBridgeFactory.createBridge();
@BeforeEach
public void setUp() {
    bridge.resetSystem();
}
    @Test
    public void testAddProjectSuccess() {

        // Arrange
        String projectName = "בית חכם";
        String description = "מערכת לניהול הבית מרחוק באמצעות אפליקציה ושליטה אוטומטית במכשירים בהתאם להרגלי המשתמש";
        int estimatedHours = 120;

        // Act
        OperationResult result = bridge.addProject(
            projectName,
            description,
            estimatedHours,
            "Luna",
            "Cohen",
            "luna@example.com",
            "0541234567",
            "Sapir College"
        );

        // Assert
        assertTrue(result.success);
        assertNotNull(result.code);
        assertFalse(result.code.isBlank());
    }
   
@Test
public void testAddProjectInvalidEmail() {

    // Arrange
    String projectName = "בית חכם";
    String description = "מערכת לניהול הבית מרחוק באמצעות אפליקציה ושליטה אוטומטית במכשירים בהתאם להרגלי המשתמש";
    int estimatedHours = 120;

    // Act
    OperationResult result = bridge.addProject(
        projectName,
        description,
        estimatedHours,
        "Luna",
        "Cohen",
        "lunaexample.com",
        "0541234567",
        "Sapir College"
    );

    // Assert
    assertFalse(result.success);
    assertNull(result.code);
    assertNotNull(result.message);
    assertTrue(result.message.contains("דוא\"ל"));
}
@Test
public void testAddProjectNetworkFailure() {

    // Arrange
    String projectName = "בית חכם";
    String description = "מערכת לניהול הבית מרחוק באמצעות אפליקציה ושליטה אוטומטית במכשירים בהתאם להרגלי המשתמש";
    int estimatedHours = 120;

    bridge.simulateNetworkFailureOnSubmit();

    // Act
    OperationResult result = bridge.addProject(
        projectName,
        description,
        estimatedHours,
        "Luna",
        "Cohen",
        "luna@example.com",
        "0541234567",
        "Sapir College"
    );

    // Assert
    assertFalse(result.success);
    assertNull(result.code);
}
@Test
public void testAddProjectMissingDescription() {

    // Arrange
    String projectName = "בית חכם";
    String description = "";
    int estimatedHours = 120;

    // Act
    OperationResult result = bridge.addProject(
        projectName,
        description,
        estimatedHours,
        "Luna",
        "Cohen",
        "luna@example.com",
        "0541234567",
        "Sapir College"
    );

    // Assert
    assertFalse(result.success);
    assertNull(result.code);
}
}