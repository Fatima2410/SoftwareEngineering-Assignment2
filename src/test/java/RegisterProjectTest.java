import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.concurrent.*;
import org.junit.jupiter.api.BeforeEach;
public class RegisterProjectTest {

  private ProjectBridge bridge = ProjectBridgeFactory.createBridge();
  
@BeforeEach
public void setUp() {
    bridge.resetSystem();
    bridge.prepareRegistrationScenario();
}
    @Test
    public void testRegisterProjectSuccess() {

        // Arrange
        String projectCode = "P001";
        String[] studentIds = {"320000005", "320000013"};
        String supervisorName = "שילת";

        // Act
        OperationResult result = bridge.registerProject(
            projectCode,
            studentIds,
            supervisorName
        );

        // Assert
        assertTrue(result.success);
        assertNotNull(result.code);
        assertFalse(result.code.isBlank());
    }
    @Test
public void testRegisterProjectInvalidStudentId() {

    // Arrange
    String projectCode = "P001";
    String[] studentIds = {"320000005", "3200001"};
    String supervisorName = "שילת";

    // Act
    OperationResult result = bridge.registerProject(
        projectCode,
        studentIds,
        supervisorName
    );

    // Assert
    assertFalse(result.success);
    assertNull(result.code);
    assertNotNull(result.message);
    assertTrue(result.message.contains("תעודת זהות"));
}
@Test
public void testConcurrentRegistration() throws Exception {

    // Arrange
    String projectCode = "P001";
    String supervisorName = "שילת";

    String[] firstGroup = {"320000005", "320000013"};
    String[] secondGroup = {"320000021", "320000039"};

    ExecutorService executor = Executors.newFixedThreadPool(2);
    CountDownLatch start = new CountDownLatch(1);

    try {
        // Act
        Future<OperationResult> first = executor.submit(() -> {
            start.await();
            return bridge.registerProject(
                projectCode, firstGroup, supervisorName
            );
        });

        Future<OperationResult> second = executor.submit(() -> {
            start.await();
            return bridge.registerProject(
                projectCode, secondGroup, supervisorName
            );
        });

        start.countDown();

        OperationResult result1 = first.get(5, TimeUnit.SECONDS);
        OperationResult result2 = second.get(5, TimeUnit.SECONDS);

        // Assert
        assertTrue(result1.success ^ result2.success);

        OperationResult successful =
            result1.success ? result1 : result2;

        OperationResult failed =
            result1.success ? result2 : result1;

        assertNotNull(successful.code);
        assertFalse(successful.code.isBlank());

        assertNull(failed.code);
        assertNotNull(failed.message);
        assertTrue(failed.message.contains("מלא"));

        assertEquals(2,
            bridge.getRegisteredStudentsCount(projectCode));

    } finally {
        executor.shutdownNow();
    }
}
@Test
public void testRegisterProjectMissingSupervisor() {

    // Arrange
    String projectCode = "P001";
    String[] studentIds = {"320000005", "320000013"};
    String supervisorName = "";

    // Act
    OperationResult result = bridge.registerProject(
        projectCode,
        studentIds,
        supervisorName
    );

    // Assert
    assertFalse(result.success);
    assertNull(result.code);
    assertNotNull(result.message);
    assertTrue(result.message.contains("מנחה"));
}
}