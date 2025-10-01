package org.example;

import com.google.gson.Gson;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Демонстрація роботи з Person та JSON ===\n");

        // Крок 2a: Створюємо екземпляр Person
        Person originalPerson = new Person("Шевченко", "Тарас", 30);
        System.out.println("1. Оригінальний об'єкт: " + originalPerson);

        // Крок 2b: Конвертуємо в JSON
        Gson gson = new Gson();
        String json = gson.toJson(originalPerson);
        System.out.println("\n2. JSON представлення:");
        System.out.println(json);

        // Крок 2c: Конвертуємо назад в об'єкт
        Person deserializedPerson = gson.fromJson(json, Person.class);
        System.out.println("\n3. Десеріалізований об'єкт: " + deserializedPerson);

        // Крок 2d: Перевіряємо equals
        boolean areEqual = originalPerson.equals(deserializedPerson);
        System.out.println("\n4. Перевірка рівності:");
        System.out.println("   areEqual = " + areEqual);

        if (areEqual) {
            System.out.println("    Об'єкти рівні після серіалізації/десеріалізації");
        } else {
            System.out.println("    Помилка! Об'єкти не рівні");
        }

        // Додаткові перевірки
        System.out.println("\n5. Додаткові перевірки:");
        System.out.println("   HashCode оригіналу: " + originalPerson.hashCode());
        System.out.println("   HashCode десеріалізованого: " + deserializedPerson.hashCode());
        System.out.println("   HashCode збігається: " + (originalPerson.hashCode() == deserializedPerson.hashCode()));
    }
}
