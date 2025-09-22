package factory;
import product.*;
import product.SoftwareEngineering.*;

public class SeFactory implements StudentFactory {
    @Override
    public Student createStudent() { return new SeStudent(); }
    @Override
    public CoursePlan createCoursePlan() { return new SeCoursePlan(); }
    @Override
    public CaseForm createCaseForm() { return new SeCaseForm(); }
}

