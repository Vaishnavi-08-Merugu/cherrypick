// attendanceTest.java
public class AttendanceTest {
    public static void main(String[] args) {
        Attendance a = new Attendance(18);
        System.out.println(a); // calls toString()
        System.out.println("Days present via getter: " + a.getDaysPresent());
    }
}
