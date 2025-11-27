package co.my.ed.space.domain.model.student;

public class Student {
    private StudentId id;
    private String name;
    private String email;

    public Student(StudentId id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public StudentId getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}
