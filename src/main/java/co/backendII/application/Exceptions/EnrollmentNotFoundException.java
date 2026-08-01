package co.backendII.application.Exceptions;

public class EnrollmentNotFoundException extends BusinessException {

    private static final long serialVersionUID = 1L;

    public EnrollmentNotFoundException(Long id) {
        super("Enrollment not found: " + id);
    }
}
