package co.backendII.application.Exceptions;

public class CourseNotFoundException extends BusinessException {

    private static final long serialVersionUID = 1L;

    public CourseNotFoundException(Long id) {
        super("Course not found: " + id);
    }
}
