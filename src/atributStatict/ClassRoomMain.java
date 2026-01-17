package atributStatict;

public class ClassRoomMain {
    public static void main(String[] args) {
        ClassRoom student1 = new ClassRoom("Alice");
        ClassRoom student2 = new ClassRoom("Bob");

        student1.showInfo();
        student2.showInfo();

        ClassRoom.setSchoolName("Java School - Middle High");

        student1.showInfo();
        student2.showInfo();
    }
}
