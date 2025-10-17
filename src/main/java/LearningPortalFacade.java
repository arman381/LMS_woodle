class LearningPortalFacade {
    public void enrollInPremiumCourse(LearningCourse course) {
        System.out.println("\n✨ ПРЕМИУМ ЗАПИСЬ НА КУРС ✨");
        System.out.println("Курс: " + course.getCourseInfo());
        course.startLearning();
        System.out.println("✅ Запись завершена успешно!");
        System.out.println("──────────────────────────────────");
    }

    public void startLearningJourney(LearningCourse course) {
        System.out.println("\n🚀 НАЧАЛО ОБУЧЕНИЯ");
        System.out.println("Текущий курс: " + course.getCourseInfo());
        course.startLearning();
        System.out.println("📈 Прогресс сохранен, продолжайте в том же духе!");
        System.out.println("──────────────────────────────────");
    }

    public void completeCourseWithBenefits(LearningCourse course) {
        System.out.println("\n🎯 ЗАВЕРШЕНИЕ КУРСА С БОНУСАМИ");
        System.out.println("Поздравляем с завершением: " + course.getCourseInfo());
        course.startLearning();
        System.out.println("🏆 Достижения разблокированы! Рекомендации получены!");
        System.out.println("──────────────────────────────────");
    }
}