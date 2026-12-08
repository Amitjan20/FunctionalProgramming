import java.util.*;
import java.util.AbstractMap;
import java.util.stream.Collectors;

/**
 * Java 8 Stream Operations Examples on List
 * All examples use terminal operations like collect, reduce, count, min, max, etc.
 * No forEach is used as a terminal operation
 */
public class ListStreamExample {

    public static void main(String[] args) {
        // Create a sample List
        List<Integer> numbers = Arrays.asList(45, 23, 78, 12, 90, 34, 56, 89, 11, 67);

        System.out.println("Original List: " + numbers);
        System.out.println("\n=== STREAM OPERATIONS EXAMPLES ON LIST ===\n");

        // 1. FILTER - Get numbers greater than 50
        System.out.println("1. FILTER - Numbers greater than 50:");
        List<Integer> filteredNumbers = numbers.stream()
                .filter(num -> num > 50)
                .collect(Collectors.toList());
        System.out.println("   " + filteredNumbers);

        // 2. MAP - Double all numbers
        System.out.println("\n2. MAP - Double all numbers:");
        List<Integer> doubledNumbers = numbers.stream()
                .map(num -> num * 2)
                .collect(Collectors.toList());
        System.out.println("   " + doubledNumbers);

        // 3. MAP - Convert to String
        System.out.println("\n3. MAP - Convert numbers to Strings:");
        List<String> stringNumbers = numbers.stream()
                .map(String::valueOf)
                .collect(Collectors.toList());
        System.out.println("   " + stringNumbers);

        // 4. FILTER + MAP - Square numbers greater than 30
        System.out.println("\n4. FILTER + MAP - Square numbers > 30:");
        List<Integer> squaredFiltered = numbers.stream()
                .filter(num -> num > 30)
                .map(num -> num * num)
                .collect(Collectors.toList());
        System.out.println("   " + squaredFiltered);

        // 5. SORTED - Sort in ascending order
        System.out.println("\n5. SORTED - Numbers in ascending order:");
        List<Integer> sortedAscending = numbers.stream()
                .sorted()
                .collect(Collectors.toList());
        System.out.println("   " + sortedAscending);

        // 6. SORTED - Sort in descending order
        System.out.println("\n6. SORTED - Numbers in descending order:");
        List<Integer> sortedDescending = numbers.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
        System.out.println("   " + sortedDescending);

        // 7. DISTINCT - Remove duplicates
        System.out.println("\n7. DISTINCT - Remove duplicate numbers:");
        List<Integer> duplicateNumbers = Arrays.asList(5, 2, 8, 2, 9, 5, 1, 8);
        List<Integer> distinctNumbers = duplicateNumbers.stream()
                .distinct()
                .collect(Collectors.toList());
        System.out.println("   Original with duplicates: " + duplicateNumbers);
        System.out.println("   After distinct: " + distinctNumbers);

        // 8. COLLECT to Set
        System.out.println("\n8. COLLECT - Convert List to Set:");
        Set<Integer> numberSet = duplicateNumbers.stream()
                .collect(Collectors.toSet());
        System.out.println("   " + numberSet);

        // 9. REDUCE - Sum all numbers
        System.out.println("\n9. REDUCE - Sum of all numbers:");
        int sum = numbers.stream()
                .reduce(0, Integer::sum);
        System.out.println("   Total Sum: " + sum);

        // 10. REDUCE - Multiply all numbers
        System.out.println("\n10. REDUCE - Product of all numbers:");
        Optional<Integer> product = numbers.stream()
                .reduce((a, b) -> a * b);
        System.out.println("   Product: " + product);

        // 11. COUNT - Count elements matching criteria
        System.out.println("\n11. COUNT - Count of numbers > 40:");
        long count = numbers.stream()
                .filter(num -> num > 40)
                .count();
        System.out.println("   Count: " + count);

        // 12. MIN - Find minimum value
        System.out.println("\n12. MIN - Find minimum value:");
        Optional<Integer> minimum = numbers.stream()
                .min(Comparator.naturalOrder());
        System.out.println("   Minimum: " + minimum);

        // 13. MAX - Find maximum value
        System.out.println("\n13. MAX - Find maximum value:");
        Optional<Integer> maximum = numbers.stream()
                .max(Comparator.naturalOrder());
        System.out.println("   Maximum: " + maximum);

        // 14. COLLECT to Joining String
        System.out.println("\n14. COLLECT - Join numbers as String:");
        String joinedNumbers = numbers.stream()
                .map(String::valueOf)
                .collect(Collectors.joining(", "));
        System.out.println("   Joined: [" + joinedNumbers + "]");

        // 15. COLLECT to Map
        System.out.println("\n15. COLLECT - Convert List to Map (index as key):");
        Map<Integer, Integer> numberMap = numbers.stream()
                .distinct()
                .collect(Collectors.toMap(
                        num -> num,
                        num -> num * 10
                ));
        System.out.println("   " + numberMap);

        // 16. GROUPING - Group by odd/even
        System.out.println("\n16. GROUPING - Group numbers by odd/even:");
        Map<String, List<Integer>> groupedByOddEven = numbers.stream()
                .collect(Collectors.groupingBy(
                        num -> num % 2 == 0 ? "Even" : "Odd"
                ));
        System.out.println("   " + groupedByOddEven);

        // 17. GROUPING - Group by range
        System.out.println("\n17. GROUPING - Group numbers by range:");
        Map<String, List<Integer>> groupedByRange = numbers.stream()
                .collect(Collectors.groupingBy(
                        num -> num < 30 ? "Low" : num < 70 ? "Medium" : "High"
                ));
        System.out.println("   " + groupedByRange);

        // 18. PARTITIONING - Partition into two groups
        System.out.println("\n18. PARTITIONING - Partition into numbers > 50 and <= 50:");
        Map<Boolean, List<Integer>> partitioned = numbers.stream()
                .collect(Collectors.partitioningBy(num -> num > 50));
        System.out.println("   " + partitioned);

        // 19. ANYMATCH - Check if any number matches
        System.out.println("\n19. ANYMATCH - Is there any number > 85?:");
        boolean anyMatch = numbers.stream()
                .anyMatch(num -> num > 85);
        System.out.println("   Result: " + anyMatch);

        // 20. ALLmatch - Check if all numbers match criteria
        System.out.println("\n20. ALLmatch - Are all numbers positive?:");
        boolean allMatch = numbers.stream()
                .allMatch(num -> num > 0);
        System.out.println("   Result: " + allMatch);

        // 21. NONEMATCH - Check if no number matches
        System.out.println("\n21. NONEMATCH - Is there no number less than 0?:");
        boolean noneMatch = numbers.stream()
                .noneMatch(num -> num < 0);
        System.out.println("   Result: " + noneMatch);

        // 22. FINDFIRST - Get first element matching criteria
        System.out.println("\n22. FINDFIRST - First number > 60:");
        Optional<Integer> firstMatch = numbers.stream()
                .filter(num -> num > 60)
                .findFirst();
        System.out.println("   " + firstMatch);

        // 23. FINDANY - Get any element matching criteria
        System.out.println("\n23. FINDANY - Any number > 60:");
        Optional<Integer> anyElement = numbers.stream()
                .filter(num -> num > 60)
                .findAny();
        System.out.println("   " + anyElement);

        // 24. LIMIT - Get first N elements
        System.out.println("\n24. LIMIT - First 5 elements:");
        List<Integer> limited = numbers.stream()
                .limit(5)
                .collect(Collectors.toList());
        System.out.println("   " + limited);

        // 25. SKIP - Skip first N elements
        System.out.println("\n25. SKIP - Skip first 5 elements:");
        List<Integer> skipped = numbers.stream()
                .skip(5)
                .collect(Collectors.toList());
        System.out.println("   " + skipped);

        // 26. LIMIT + SKIP - Pagination
        System.out.println("\n26. LIMIT + SKIP - Pagination (skip 3, take 4):");
        List<Integer> paginated = numbers.stream()
                .skip(3)
                .limit(4)
                .collect(Collectors.toList());
        System.out.println("   " + paginated);

        // 27. COLLECTING with Joining
        System.out.println("\n27. COLLECT - Join filtered numbers:");
        String filteredJoined = numbers.stream()
                .filter(num -> num > 40)
                .map(String::valueOf)
                .collect(Collectors.joining(" | "));
        System.out.println("   Filtered & Joined: [" + filteredJoined + "]");

        // 28. COLLECT with Averaging
        System.out.println("\n28. COLLECT - Average of all numbers:");
        double average = numbers.stream()
                .collect(Collectors.averagingInt(Integer::intValue));
        System.out.println("   Average: " + average);

        // 29. COLLECT with Summarizing
        System.out.println("\n29. COLLECT - Summary statistics:");
        IntSummaryStatistics stats = numbers.stream()
                .collect(Collectors.summarizingInt(Integer::intValue));
        System.out.println("   " + stats);

        // 30. FLATMAP - Flatten nested lists
        System.out.println("\n30. FLATMAP - Flatten nested lists:");
        List<List<Integer>> nestedList = Arrays.asList(
                Arrays.asList(1, 2, 3),
                Arrays.asList(4, 5),
                Arrays.asList(6, 7, 8, 9)
        );
        List<Integer> flattened = nestedList.stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());
        System.out.println("   Original nested: " + nestedList);
        System.out.println("   Flattened: " + flattened);

        // 31. Complex: Filter, Map, Sort, Collect
        System.out.println("\n31. COMPLEX - Filter > 30, double, sort, collect:");
        List<Integer> complex = numbers.stream()
                .filter(num -> num > 30)
                .map(num -> num * 2)
                .sorted()
                .collect(Collectors.toList());
        System.out.println("   " + complex);

        // 32. COLLECT with grouping and counting
        System.out.println("\n32. COLLECT - Count of numbers in each range:");
        Map<String, Long> countByRange = numbers.stream()
                .collect(Collectors.groupingBy(
                        num -> num < 30 ? "Low" : num < 70 ? "Medium" : "High",
                        Collectors.counting()
                ));
        System.out.println("   " + countByRange);

        // 33. FLATMAP - With User-Defined Objects (Student and Courses)
        System.out.println("\n33. FLATMAP - Extract all courses from multiple students:");
        List<Student> students = Arrays.asList(
                new Student("Alice", Arrays.asList("Java", "Python", "SQL")),
                new Student("Bob", Arrays.asList("JavaScript", "React", "Node.js")),
                new Student("Charlie", Arrays.asList("Java", "Spring Boot", "Docker"))
        );
        System.out.println("   Students and their courses: " + students);
        
        List<String> allCourses = students.stream()
                .flatMap(student -> student.getCourses().stream())
                .collect(Collectors.toList());
        System.out.println("   All courses (flattened): " + allCourses);

        // 34. FLATMAP with User-Defined Objects - Get distinct courses
        System.out.println("\n34. FLATMAP - Distinct courses from all students:");
        List<String> distinctCourses = students.stream()
                .flatMap(student -> student.getCourses().stream())
                .distinct()
                .collect(Collectors.toList());
        System.out.println("   Distinct courses: " + distinctCourses);

        // 35. FLATMAP with User-Defined Objects - Map to Course objects
        System.out.println("\n35. FLATMAP - Create Course objects with student enrollment:");
        List<Course> coursesWithEnrollment = students.stream()
                .flatMap(student -> student.getCourses().stream()
                        .map(courseName -> new Course(courseName, student.getName())))
                .collect(Collectors.toList());
        System.out.println("   Course enrollments: " + coursesWithEnrollment);

        // 36. FLATMAP - Group courses by name with students enrolled
        System.out.println("\n36. FLATMAP - Group courses by name with enrolled students:");
        Map<String, List<String>> courseStudents = students.stream()
                .flatMap(student -> student.getCourses().stream()
                        .map(courseName -> new AbstractMap.SimpleEntry<>(courseName, student.getName())))
                .collect(Collectors.groupingBy(
                        AbstractMap.SimpleEntry::getKey,
                        Collectors.mapping(AbstractMap.SimpleEntry::getValue, Collectors.toList())
                ));
        System.out.println("   " + courseStudents);

        // 37. FLATMAP - Filter and collect specific courses from students
        System.out.println("\n37. FLATMAP - Java-related courses from all students:");
        List<String> javaCourses = students.stream()
                .flatMap(student -> student.getCourses().stream()
                        .filter(course -> course.toLowerCase().contains("java")))
                .collect(Collectors.toList());
        System.out.println("   Java-related courses: " + javaCourses);
    }

    /**
     * User-Defined Class: Student
     */
    static class Student {
        private String name;
        private List<String> courses;

        public Student(String name, List<String> courses) {
            this.name = name;
            this.courses = courses;
        }

        public String getName() {
            return name;
        }

        public List<String> getCourses() {
            return courses;
        }

        @Override
        public String toString() {
            return name + " -> " + courses;
        }
    }

    /**
     * User-Defined Class: Course
     */
    static class Course {
        private String name;
        private String enrolledStudent;

        public Course(String name, String enrolledStudent) {
            this.name = name;
            this.enrolledStudent = enrolledStudent;
        }

        public String getName() {
            return name;
        }

        public String getEnrolledStudent() {
            return enrolledStudent;
        }

        @Override
        public String toString() {
            return name + " (Student: " + enrolledStudent + ")";
        }
    }
}

