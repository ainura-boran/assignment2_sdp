public class Client {
    private Student student;

    public Client(StudentFactory factory) {
        student = factory.createStudent();
    }

    public Student getStudent() {
        return student;
    }
}
