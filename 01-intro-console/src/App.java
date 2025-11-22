public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Типи даних в Java");
        // Примітивні типи даних
        int userAge = 20; // Ціле число
        double height = 175.5; // Число з плаваючою комою
        char grade = 'A'; // Символ
        boolean isStudent = true; // Логічний тип
        
        // Посилальні типи даних
        String name = "John Doe"; // Рядок
        int score = 95; // Обгортковий клас для цілого числа
        Double weight = 70.5; // Обгортковий клас для числа з плаваючою комою

        System.out.println("Ім'я: " + name);
        System.out.println("Вік: " + userAge);
        System.out.println("Зріст: " + height);
        System.out.println("Оцінка: " + grade);
        System.out.println("Студент: " + isStudent);
        System.out.println("Бал: " + score);
        System.out.println("Вага: " + weight);
        
        // Масиви
        int[] numbers = {1, 2, 3, 4, 5};
        System.out.print("Масив чисел: ");
        for (int number : numbers) {
            System.out.print(number + " ");
        }
        // Колекції
        System.out.println();
        java.util.List<String> fruits = new java.util.ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");
        System.out.println("Фрукти: " + fruits);
        // Карти
        java.util.Map<String, Integer> ageMap = new java.util.HashMap<>();
        ageMap.put("Alice", 30);
        ageMap.put("Bob", 25);
        System.out.println("Вікові дані: " + ageMap);
        // Перетворення типів
        String ageString = Integer.toString(userAge);
        System.out.println("Вік у вигляді рядка: " + ageString);
        // Умовні оператори
        if (isStudent) {
            System.out.println(name + " є студентом.");
        } else {
            System.out.println(name + " не є студентом.");
        }

        score = 85;

        /*
        let scoreA = 85;
        */

        if (score >= 90) {
            System.out.println("Відмінно");
        } else if (score >= 81) {
            System.out.println("Добре");
        } else if (score >= 60) {
            System.out.println("Задовільно");
        } else {
            System.out.println("Потрібно покращити");
        }

        // Цикли
        System.out.print("Цикл for: ");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        System.out.print("Цикл while: ");
        int j = 1;
        while (j <= 5) {
            System.out.print(j + " ");
            j++;
        }
        System.out.println();
        System.out.print("Цикл do...while: ");
        int k = 1;
        do {
            System.out.print(k + " ");
            k++;
        } while (k <= 5);
        for (String fruit : fruits) {
            System.out.println("Фрукт: " + fruit);
        }
    }
}
