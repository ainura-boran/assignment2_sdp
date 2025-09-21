public class MtFactory implements StudentFactory {
    @Override
    public Student createStudent() {
        return new MtStudent();
    }
}
