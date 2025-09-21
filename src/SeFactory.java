public class SeFactory implements StudentFactory {
    @Override
    public Student createStudent() {
        return new SeStudent();
    }
}
