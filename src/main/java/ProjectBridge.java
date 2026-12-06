public interface ProjectBridge {

    OperationResult addProject(
        String projectName,
        String description,
        int estimatedHours,
        String firstName,
        String lastName,
        String email,
        String phone,
        String organization
    );

    OperationResult registerProject(
        String projectCode,
        String[] studentIds,
        String supervisorName
    );
    void simulateNetworkFailureOnSubmit();
    int getRegisteredStudentsCount(String projectCode);
    void resetSystem();
    void prepareRegistrationScenario();
}