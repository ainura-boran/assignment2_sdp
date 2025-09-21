public class Main {
    public static void main(String[] args) {
       StudentFactory SeStudentFactory = new SeFactory();
       Client SeStudentClient = new Client(SeStudentFactory);
       Student seStudent = SeStudentClient.getStudent();
       seStudent.printStudent();

       StudentFactory MtStudentFactory = new MtFactory();
       Client MtStudentClient = new Client(MtStudentFactory);
       Student mtStudent = MtStudentClient.getStudent();
       mtStudent.printStudent();
    }
}