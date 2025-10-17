class ProjectSupportDecorator extends CourseEnhancement {
    public ProjectSupportDecorator(LearningCourse course) {
        super(course);
    }

    @Override
    public void startLearning() {
        enhancedCourse.startLearning();
        provideProjectSupport();
    }

    @Override
    public String getCourseInfo() {
        return enhancedCourse.getCourseInfo() + " [Проектная работа]";
    }

    private void provideProjectSupport() {
        System.out.println(" Доступна поддержка проектов: консультации + ресурсы");
    }
}

class CommunityAccessDecorator extends CourseEnhancement {
    public CommunityAccessDecorator(LearningCourse course) {
        super(course);
    }

    @Override
    public void startLearning() {
        enhancedCourse.startLearning();
        activateCommunity();
    }

    @Override
    public String getCourseInfo() {
        return enhancedCourse.getCourseInfo() + " [Доступ к сообществу]";
    }

    private void activateCommunity() {
        System.out.println(" Открыт доступ к учебному сообществу: форумы, чаты");
    }
}

class CareerGuidanceDecorator extends CourseEnhancement {
    public CareerGuidanceDecorator(LearningCourse course) {
        super(course);
    }

    @Override
    public void startLearning() {
        enhancedCourse.startLearning();
        provideCareerGuidance();
    }

    @Override
    public String getCourseInfo() {
        return enhancedCourse.getCourseInfo() + " [Карьерные консультации]";
    }

    private void provideCareerGuidance() {
        System.out.println(" Доступны карьерные консультации и портфолио-ревью");
    }
}