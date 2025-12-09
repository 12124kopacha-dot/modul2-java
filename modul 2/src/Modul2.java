public class Modul2 {

    // Клас Student (Базовий Клас)
    static class Student {
        String firstName;
        String lastName;
        String group;
        double averageMark; // Середня оцінка

        // Конструктор
        public Student(String firstName, String lastName, String group, double averageMark) {
            this.firstName = firstName;
            this.lastName = lastName;
            this.group = group;
            this.averageMark = averageMark;
        }

        // Метод, що повертає суму стипендії (Базова логіка)
        public int getScholarship() {
            if (averageMark == 5.0) {
                return 1000; // 1000 грн, якщо оцінка 5
            } else {
                return 800;  // 800 грн, якщо оцінка інша
            }
        }

        @Override
        public String toString() {
            return "Студент: " + firstName + " " + lastName + ", Група: " + group + ", Оцінка: " + averageMark;
        }
    }

    // Клас Aspirant (Похідний Клас)
    static class Aspirant extends Student {
        // Додаткове поле, яке відрізняє аспіранта
        private boolean hasScientificWork;

        // Конструктор
        public Aspirant(String firstName, String lastName, String group, double averageMark, boolean hasScientificWork) {
            super(firstName, lastName, group, averageMark); // Виклик конструктора батьківського класу
            this.hasScientificWork = hasScientificWork;
        }

        // Перевантаження (Override) методу getScholarship()
        @Override
        public int getScholarship() {
            if (averageMark == 5.0) {
                return 2000; // 2000 грн, якщо оцінка 5
            } else {
                return 1800; // 1800 грн, якщо оцінка інша
            }
        }

        @Override
        public String toString() {
            return "Аспірант: " + firstName + " " + lastName + ", Група: " + group + ", Оцінка: " + averageMark;
        }
    }

    // Основний метод для демонстрації
    public static void main(String[] args) {

        // 1. Створення змінної типу Student, яка посилається на об'єкт типу Aspirant.
        // Це називається Upcasting (Висхідне приведення).
        Student aspirantRef = new Aspirant("Василь", "Соджак", "АС-10", 5.0, true);

        // 2. Створення масиву типу Student, що містить об'єкти Student та Aspirant.
        // Демонстрація поліморфізму.
        Student[] people = {
                new Student("Іван", "Гунько", "ІПЗ-21", 4.2),      // Student (800 грн)
                aspirantRef,                                          // Aspirant (2000 грн)
                new Aspirant("Назар", "Цибаняк", "ІПЗ-21", 4.9, true), // Aspirant (1800 грн)
                new Student("Андрій", "Диякон", "ІПЗ-21", 5.0)        // Student (1000 грн)
        };

        System.out.println("--- Список та Стипендії (Демонстрація Поліморфізму) ---");
        for (Student person : people) {
            // Викликається getScholarship() відповідного класу (Student або Aspirant)
            // на основі фактичного типу об'єкта.
            System.out.println(
                    person +
                            " | Стипендія: " + person.getScholarship() + " грн"
            );
        }
    }
}