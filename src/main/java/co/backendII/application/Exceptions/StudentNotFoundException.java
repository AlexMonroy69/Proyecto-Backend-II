package co.backendII.application.Exceptions;

public class StudentNotFoundException extends BusinessException {

    private static final long serialVersionUID = 1L;

    public StudentNotFoundException(Long id) {
        super("Student not found: " + id);
    }
}
