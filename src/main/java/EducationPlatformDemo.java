public class EducationPlatformDemo {
    public static void main(String[] args) {
        LearningPortalFacade portal = new LearningPortalFacade();

        System.out.println("🎓 ПЛАТФОРМА ОНЛАЙН-ОБРАЗОВАНИЯ");
        System.out.println("===================================");

        LearningCourse physics = new ScienceCourse("Квантовая физика");
        LearningCourse design = new ArtCourse("Графический дизайн");

        LearningCourse enhancedPhysics = new ProjectSupportDecorator(
                new CommunityAccessDecorator(physics)
        );

        LearningCourse enhancedDesign = new CareerGuidanceDecorator(
                new CommunityAccessDecorator(
                        new ProjectSupportDecorator(design)
                )
        );

        portal.enrollInPremiumCourse(enhancedPhysics);
        portal.startLearningJourney(enhancedDesign);

        LearningCourse biology = new ScienceCourse("Молекулярная биология");
        LearningCourse ultimateBiology = new CareerGuidanceDecorator(
                new ProjectSupportDecorator(
                        new CommunityAccessDecorator(biology)
                )
        );

        portal.completeCourseWithBenefits(ultimateBiology);

        System.out.println("\n🎪 ДОПОЛНИТЕЛЬНАЯ ДЕМОНСТРАЦИЯ");
        LearningCourse simpleArt = new ArtCourse("Основы живописи");
        portal.startLearningJourney(simpleArt);

        LearningCourse artWithCareer = new CareerGuidanceDecorator(simpleArt);
        portal.completeCourseWithBenefits(artWithCareer);
    }
}