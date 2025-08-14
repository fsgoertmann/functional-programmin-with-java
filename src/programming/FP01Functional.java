package programming;

import java.util.List;

public class FP01Functional {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(12,9,45,87,52,62,3,57,74,85,4,24,9,45);
        printAllNumberInListFunctional(numbers);
        printEvenNumberInListFunctional(numbers);
        printSquaresOfEvenNumberInListFunctional(numbers);
        //-------------------------------Exercises--------------------------------\\
        printOddNumberInListFunctional(numbers);
        List<String> courses = List.of("Spring", "Spring Boot", "API", "Microservices",
                "AWS", "PCF", "Azure", "Docker", "Kubernets");
        printAllCourses(courses);
        printAllCoursesWithAWord(courses,"Spring");
        printAllCoursesWithAtLeast(courses, 4);
        printCubeOfOddNumbers(numbers);
        printNumberOfCharacters(courses);
    }

    private static void printAllNumberInListFunctional(List<Integer> numbers) {
        //What to do?
        System.out.println("All numbers in list:");
        numbers.stream()
                .forEach(System.out::println);
    }

    private static void printEvenNumberInListFunctional(List<Integer> numbers) {
        System.out.println("Even numbers in list:");
        numbers.stream()
                .filter(number -> number % 2 == 0)
                .forEach(System.out::println);
    }

    private static void printSquaresOfEvenNumberInListFunctional(List<Integer> numbers) {
        System.out.println("Squares of even numbers in list:");
        numbers.stream()
                .filter(number -> number % 2 == 0)
                .map(number -> number * number)
                .forEach(System.out::println);
    }

    //--------------------------------- Exercises ----------------------------------\\
    private static void printOddNumberInListFunctional(List<Integer> numbers) {
        System.out.println("Odd numbers in list:");
        numbers.stream()
                .filter(number -> number % 2 != 0)
                .forEach(System.out::println);
    }

    private static void printAllCourses(List<String> courses) {
        System.out.println("All courses:");
        courses.stream()
                .forEach(System.out::println);
    }

    private static void printAllCoursesWithAWord(List<String> courses, String word) {
        System.out.println("All courses with a word:");
        courses.stream()
                .filter(course -> course.contains(word))
                .forEach(System.out::println);
    }

    private static void printAllCoursesWithAtLeast(List<String> courses, int atLeast) {
        System.out.println("All courses with at least:");
        courses.stream()
                .filter(course -> course.length() >= atLeast)
                .forEach(System.out::println);
    }

    private static void printCubeOfOddNumbers(List<Integer> numbers) {
        System.out.println("Cube of odd numbers:");
        numbers.stream()
                .filter(number -> number % 2 != 0)
                .map(number -> Math.pow(number, 3))
                .forEach(System.out::println);
    }

    private static void printNumberOfCharacters(List<String> values) {
        System.out.println("Number of characters:");
        values.stream()
                .map(value -> value.replaceAll("\\s+", "").length())
                .forEach(System.out::println);
    }
}
