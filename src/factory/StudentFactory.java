package factory;

import product.*;

public interface StudentFactory {
    Student createStudent();
    CoursePlan createCoursePlan();
    CaseForm createCaseForm();
}
