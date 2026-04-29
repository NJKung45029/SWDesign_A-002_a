import java.util.ArrayList;
import java.util.List;

public class Professor {
    private String professorId;
    private String password;
    private String name;
    private List<Subject> managedSubjects = new ArrayList<>();

    public Professor(String professorId, String password, String name) {
        this.professorId = professorId;
        this.password = password;
        this.name = name;
    }

    public void register() {
        System.out.println(name + " 교수 등록이 완료되었습니다.");
    }

    public Professor search() {
        return this;
    }

    public boolean authenticate(String id, String pw) {
        return this.professorId.equals(id) && this.password.equals(pw);
    }

    public void registerSubject(String subjectId, String subjectName) {
        // 제약 조건: 교수는 1~3 과목을 등록할 수 있음
        if (managedSubjects.size() >= 3) {
            System.out.println("더 이상 과목을 등록할 수 없습니다 (최대 3과목).");
            return;
        }
        Subject newSubject = new Subject(subjectId, subjectName, this.professorId);
        managedSubjects.add(newSubject);
        System.out.println(subjectName + " 과목 등록 완료.");
    }

    public String inputScore(Subject subject, String studentId, int score) {
        // 과목은 교수 1명에 의해서만 관리됨 (본인 과목인지 확인)
        if (subject.getProfessorId().equals(this.professorId)) {
            return subject.recordScore(studentId, score);
        }
        return "해당 과목을 수정할 권한이 없습니다.";
    }
}