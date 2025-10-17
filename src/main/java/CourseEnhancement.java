abstract class CourseEnhancement implements LearningCourse {
    protected LearningCourse enhancedCourse;

    public CourseEnhancement(LearningCourse course) {
        this.enhancedCourse = course;
    }

    @Override
    public void startLearning() {
        enhancedCourse.startLearning();
    }

    @Override
    public String getCourseInfo() {
        return enhancedCourse.getCourseInfo();
    }
}

