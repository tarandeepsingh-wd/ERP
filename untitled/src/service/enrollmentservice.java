//import java.util.List;
//
//public class EnrollmentService {
//    private EnrollmentDAO enrollmentDAO;
//    private CourseDAO courseDAO; // Optional if you want to check course capacity
//
//    public EnrollmentService() {
//        this.enrollmentDAO = new EnrollmentDAO();
//        this.courseDAO = new CourseDAO();
//    }
//
//    public boolean enrollStudent(int studentId, String sectionId) {
//        // Check if already enrolled
//        List<String> enrolled = enrollmentDAO.getStudentEnrollments(studentId);
//        if (enrolled.contains(sectionId)) {
//            System.out.println("❌ Student already enrolled in this course.");
//            return false;
//        }
//
//        // (Optional) Check capacity
//        if (!courseDAO.hasCapacity(sectionId)) {
//            System.out.println("❌ Course is full.");
//            return false;
//        }
//
//        // Enroll
//        boolean result = enrollmentDAO.addEnrollment(studentId, sectionId, "enrolled");
//        if (result) {
//            courseDAO.decrementCapacity(sectionId); // Optional
//            System.out.println("✅ Student enrolled successfully.");
//        }
//        return result;
//    }
//
//    public boolean dropStudent(int studentId, String sectionId) {
//        boolean result = enrollmentDAO.removeEnrollment(studentId, sectionId);
//        if (result) {
//            courseDAO.incrementCapacity(sectionId); // Optional
//            System.out.println("✅ Student dropped successfully.");
//        }
//        return result;
//    }
//
//    public List<String> getEnrolledCourses(int studentId) {
//        return enrollmentDAO.getStudentEnrollments(studentId);
//    }
//
//    public boolean updateEnrollmentStatus(int studentId, String sectionId, String newStatus) {
//        return enrollmentDAO.updateStatus(studentId, sectionId, newStatus);
//    }
//}
