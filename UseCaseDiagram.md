```mermaid
graph LR
    %% Actors Definition
    Student((학생))
    Professor((교수))

    subgraph "학사관리 시스템 (LMS)"
        %% Common Use Cases
        UC_SubjectSearch(과목조회)

        %% Student Use Cases
        UC_StudentReg(학생등록)
        UC_StudentSearch(학생조회)
        UC_StudentAuth(학생인증)
        UC_ApplySubject(수강신청)
        UC_GradeView(학점조회)

        %% Professor Use Cases
        UC_ProfReg(교수등록)
        UC_ProfSearch(교수조회)
        UC_ProfAuth(교수인증)
        UC_SubjectReg(과목등록)
        UC_ScoreInput(과목점수입력)
        UC_GradeCalc(학점 반환/저장)

        %% Include Relationships
        UC_ApplySubject -.-> |&lt;&lt;include&gt;&gt;| UC_StudentAuth
        UC_GradeView -.-> |&lt;&lt;include&gt;&gt;| UC_StudentAuth

        UC_SubjectReg -.-> |&lt;&lt;include&gt;&gt;| UC_ProfAuth
        UC_ScoreInput -.-> |&lt;&lt;include&gt;&gt;| UC_ProfAuth
        UC_ScoreInput -.-> |&lt;&lt;include&gt;&gt;| UC_SubjectSearch
        UC_ScoreInput -.-> |&lt;&lt;include&gt;&gt;| UC_StudentSearch
        UC_ScoreInput -.-> |&lt;&lt;include&gt;&gt;| UC_GradeCalc
    end

    %% Actor Connections
    Student --> UC_StudentReg
    Student --> UC_StudentSearch
    Student --> UC_StudentAuth
    Student --> UC_ApplySubject
    Student --> UC_GradeView
    Student --> UC_SubjectSearch

    Professor --> UC_ProfReg
    Professor --> UC_ProfSearch
    Professor --> UC_ProfAuth
    Professor --> UC_SubjectReg
    Professor --> UC_ScoreInput
    Professor --> UC_SubjectSearch