public class ProjectBridgeStub implements ProjectBridge {

    @Override
    public OperationResult addProject(
        String projectName,
        String description,
        int estimatedHours,
        String firstName,
        String lastName,
        String email,
        String phone,
        String organization
    ) {
        throw new UnsupportedOperationException("Not implemented yet");
    }

    @Override
    public OperationResult registerProject(
        String projectCode,
        String[] studentIds,
        String supervisorName
    ) {
        throw new UnsupportedOperationException("Not implemented yet");
    }
    @Override
public void simulateNetworkFailureOnSubmit() {
    throw new UnsupportedOperationException("Not implemented yet");
}
@Override
public int getRegisteredStudentsCount(String projectCode) {
    throw new UnsupportedOperationException(
        "Not implemented yet"
    );
}
@Override
public void resetSystem() {
    // No state to reset in the temporary stub.
}
@Override
public void prepareRegistrationScenario() {
    // Temporary stub - no real system yet.
}
}