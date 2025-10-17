class ScienceCourse implements LearningCourse {
    private String title;

    public ScienceCourse(String title) {
        this.title = title;
    }

    @Override
    public void startLearning() {
        System.out.println("🔬 Начинаем изучение курса: " + title);
        System.out.println("   - Лекции по физике и химии");
        System.out.println("   - Лабораторные работы");
        System.out.println("   - Научные эксперименты");
    }

    @Override
    public String getCourseInfo() {
        return "Научный курс: " + title;
    }
}

class ArtCourse implements LearningCourse {
    private String title;

    public ArtCourse(String title) {
        this.title = title;
    }

    @Override
    public void startLearning() {
        System.out.println(" Начинаем творческий курс: " + title);
        System.out.println("   - Уроки рисования и композиции");
        System.out.println("   - Изучение цветовой палитры");
        System.out.println("   - Практические задания");
    }

    @Override
    public String getCourseInfo() {
        return "Творческий курс: " + title;
    }
}
