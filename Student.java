import java.util.ArrayList;
import java.util.List;

public class Student {
    private String studentId;
    private String password;
    private String name;
    private List<Subject> enrolledSubjects = new ArrayList<>();

    public Student(String studentId, String password, String name) {
        this.studentId = studentId;
        this.password = password;
        this.name = name;
    }

    public void register() {
        System.out.println(name + " 학생 등록이 완료되었습니다.");
    }

    public Student search() {
        return this;
    }

    public boolean authenticate(String id, String pw) {
        return this.studentId.equals(id) && this.password.equals(pw);
    }

    public void applySubject(Subject subject) {
        // 제약 조건: 학생은 3~5개의 과목을 수강 신청할 수 있음
        if (enrolledSubjects.size() >= 5) {
            System.out.println("이미 최대 수강 과목 수(5개)에 도달했습니다.");
            return;
        }

        if (subject.addStudent(this)) {
            enrolledSubjects.add(subject);
            System.out.println(subject.getSubjectName() + " 수강 신청 완료.");
        }
    }

    public String viewGrade(Subject subject) {
        return subject.getGradeForStudent(this.studentId);
    }

    // Getter
    public String getStudentId() { return studentId; }
}