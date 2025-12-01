class School {
    private Student _st;

    public void setStudent(Student s) {
        _st = s;
    }

    public void showStudent() {
        _st.showName();
    }
}

class Student {
    private String _name;

    public Student(String name) {
        _name = name;
    }

    public String getName() {
        return _name;
    }

    public void setName(String name) {
        _name = name;
    }

    public void showName() {
        String name = getName();
        System.out.println(name);
    }
}

class Test {
    public static void main(String[] args) {
        School c = new School();
        Student s1 = new Student("suzuki");
        c.setStudent(s1);
        c.showStudent();

    }
}
