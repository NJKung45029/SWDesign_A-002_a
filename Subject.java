import java.util.HashMap;
import java.util.Map;

public class Subject {
    private String subjectId;
    private String professorId;
    private String subjectName;
    private Map<String, Integer> studentScores = new HashMap<>(); // 학번별 점수 저장
    private Map<String, String> studentGrades = new HashMap<>();  // 학번별 학점 저장

    public Subject(String subjectId, String subjectName, String professorId) {
        this.subjectId = subjectId;
        this.subjectName = subjectName;
        this.professorId = professorId;
    }

    public boolean addStudent(Student student) {
        // 제약 조건: 과목은 30~35명의 학생이 정원
        if (studentScores.size() >= 35) {
            System.out.println("과목 정원이 초과되었습니다.");
            return false;
        }
        studentScores.put(student.getStudentId(), 0);
        return true;
    }

    public String recordScore(String studentId, int score) {
        if (!studentScores.containsKey(studentId)) {
            return "수강생 목록에 없는 학생입니다.";
        }
        
        String grade = calculateGrade(score);
        studentScores.put(studentId, score);
        studentGrades.put(studentId, grade);
        
        return grade; // 입력 완료 후 학점 반환
    }

    public String calculateGrade(int score) {
        // 요구사항: A: >=90, B: >=80, C: >=70, D: <70
        if (score >= 90) return "A";
        else if (score >= 80) return "B";
        else if (score >= 70) return "C";
        else return "D";
    }

    public String getGradeForStudent(String studentId) {
        return studentGrades.getOrDefault(studentId, "점수가 입력되지 않았습니다.");
    }

    // Getters
    public String getProfessorId() { return professorId; }
    public String getSubjectName() { return subjectName; }
}