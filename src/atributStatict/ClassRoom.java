package atributStatict;

public class ClassRoom {
    private  String studentName;
    private static String schoolName = "Java School - Zero High"; // Compartido por todas las instancias

    public ClassRoom(String studentName) {
        this.studentName = studentName;
    }
    public void showInfo() {
        System.out.println("Student Name: " + studentName + ", School Name: " + schoolName);
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public static String getSchoolName() {
        return schoolName;
    }

    public static void setSchoolName(String schoolName) {
        ClassRoom.schoolName = schoolName;
    }
}
