package factory;

import product.*;
import product.MediaTechnology.*;

public class MtFactory implements StudentFactory {
    @Override
    public Student createStudent() { return new MtStudent(); }
    @Override
    public CoursePlan createCoursePlan() { return new MtCoursePlan(); }
    @Override
    public CaseForm createCaseForm() { return new MtCaseForm(); }
}

