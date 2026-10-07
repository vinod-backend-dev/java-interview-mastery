package com.vinod.interview.streams;

import com.vinod.interview.model.Employee;
import com.vinod.interview.utility.OutputFormatter;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamLevel3Advanced {

    /**
     * Problem 71: frequencyMapNumbers
     */
    public void problem071_frequencyMapNumbers() {

        OutputFormatter.printProblemHeader(71, "problem071_frequencyMapNumbers");

        List<Integer> numbers = List.of(1, 2, 2, 3, 3, 3, 4, 4, 4, 4);

        // GOAL:
        // Build frequency map of numbers

        // EXPECTED OUTPUT:
        // {1=1, 2=2, 3=3, 4=4}

        // BUSINESS LOGIC HERE

        Map<Integer, Long> result = numbers.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        result.forEach((k, v) -> System.out.println(k + " : :  " + v));

        OutputFormatter.printFooter();
    }

    /**
     * Problem 72: frequencyMapWords
     */
    public void problem072_frequencyMapWords() {

        OutputFormatter.printProblemHeader(72, "problem072_frequencyMapWords");

        List<String> words = List.of("java", "spring", "java", "docker", "spring", "java");

        // GOAL:
        // Build frequency map of words

        // BUSINESS LOGIC HERE

        Map<String, Long> frequencyMap = words.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        frequencyMap.forEach((k, v) -> System.out.println(k + " : :  " + v));

        OutputFormatter.printFooter();
    }

    /**
     * Problem 73: frequencyMapCharacters
     */
    public void problem073_frequencyMapCharacters() {

        OutputFormatter.printProblemHeader(73, "problem073_frequencyMapCharacters");

        String input = "java";


        Map<Character, Long> frequencyMap = input.chars().mapToObj(ch -> (char) ch).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        // GOAL:
        // Build frequency map of characters

        // BUSINESS LOGIC HERE

        frequencyMap.forEach((k, v) -> System.out.println(k + " : :  " + v));

        OutputFormatter.printFooter();
    }

    /**
     * Problem 74: firstNonRepeatedCharacter
     */
    public void problem074_firstNonRepeatedCharacter() {

        OutputFormatter.printProblemHeader(74, "problem074_firstNonRepeatedCharacter");

        String input = "stress";

        // GOAL:
        // Find first non repeated character

        // BUSINESS LOGIC HERE

        Character result = input.chars().mapToObj(ch -> (char) ch).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting())).entrySet().stream().filter(entry -> entry.getValue() == 1).map(Map.Entry::getKey).findFirst().orElse(null);

        System.out.println("First Non Repeated Character : " + result);

        OutputFormatter.printFooter();
    }

    /**
     * Problem 75: firstRepeatedCharacter
     */
    public void problem075_firstRepeatedCharacter() {

        OutputFormatter.printProblemHeader(75, "problem075_firstRepeatedCharacter");

        String input = "programming";

        // GOAL:
        // Find first repeated character

        // BUSINESS LOGIC HERE

        Character result = input.chars().mapToObj(ch -> (char) ch).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting())).entrySet().stream().filter(entry -> entry.getValue() > 1).map(Map.Entry::getKey).findFirst().orElse(null);

        System.out.println("First Repeated Character : " + result);

        OutputFormatter.printFooter();
    }

    /**
     * Problem 76: mostRepeatedCharacter
     */
    public void problem076_mostRepeatedCharacter() {

        OutputFormatter.printProblemHeader(76, "problem076_mostRepeatedCharacter");

        String input = "programming";

        Character result = input.chars().mapToObj(ch -> (char) ch).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting())).entrySet().stream().max(Comparator.comparingLong(Map.Entry::getValue)).map(Map.Entry::getKey).orElse(null);


        System.out.println("Most Repeated Character : " + result);

        OutputFormatter.printFooter();
    }

    /**
     * Problem 77: mostRepeatedWord
     */
    public void problem077_mostRepeatedWord() {

        OutputFormatter.printProblemHeader(77, "problem077_mostRepeatedWord");

        List<String> words = List.of("java", "spring", "java", "docker", "java");

        // GOAL:
        // Find most repeated word

        // BUSINESS LOGIC HERE

        String mostRepeatedWord = words.stream().collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting())).entrySet().stream().max(Map.Entry.comparingByValue()).map(Map.Entry::getKey).orElse(null);


        System.out.println("Most Repeated Word : " + mostRepeatedWord);

        OutputFormatter.printFooter();
    }

    /**
     * Problem 78: leastRepeatedWord
     */
    public void problem078_leastRepeatedWord() {

        OutputFormatter.printProblemHeader(78, "problem078_leastRepeatedWord");

        List<String> words = List.of("java", "spring", "java", "docker", "java");


        String leastRepeatedValue = words.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream().sorted(Comparator.comparingLong(Map.Entry::getValue)).map(Map.Entry::getKey).findFirst().orElse(null);

        // GOAL:
        // Find least repeated word

        // BUSINESS LOGIC HERE

        System.out.println("Least Repeated Word : " + leastRepeatedValue);

        OutputFormatter.printFooter();
    }

    /**
     * Problem 79: findDuplicatesInStringList
     */
    public void problem079_findDuplicatesInStringList() {

        OutputFormatter.printProblemHeader(79, "problem079_findDuplicatesInStringList");

        List<String> words = List.of("java", "spring", "java", "docker", "spring");

        // GOAL:
        // Find duplicate words

        // BUSINESS LOGIC HERE

        List<String> result = words.stream().collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting())).entrySet().stream().filter(entry -> entry.getValue() > 1).map(Map.Entry::getKey).toList();

        System.out.println("Duplicate Words : " + result);

        OutputFormatter.printFooter();
    }

    /**
     * Problem 80: findDuplicateCharacters
     */
    public void problem080_findDuplicateCharacters() {

        OutputFormatter.printProblemHeader(80, "problem080_findDuplicateCharacters");

        String input = "programming";

        // GOAL:
        // Find duplicate characters

        // BUSINESS LOGIC HERE

        List<Character> result = input.chars().mapToObj(ch -> (char) ch).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting())).entrySet().stream().filter(entry -> entry.getValue() > 1).map(Map.Entry::getKey).toList();

        System.out.println("Duplicate Characters : " + result);

        OutputFormatter.printFooter();
    }

    /**
     * Problem 81: countVowels
     */
    public void problem081_countVowels() {

        OutputFormatter.printProblemHeader(81, "problem081_countVowels");

        String input = "java stream API";

        // GOAL:
        // Count vowels

        // BUSINESS LOGIC HERE

        long result = input.toLowerCase().chars().mapToObj(ch -> (char) ch).filter(ch -> ch != ' ').filter(ch -> "aeiou".indexOf(ch) != -1).count();

        System.out.println("Total Vowels : " + result);

        OutputFormatter.printFooter();
    }

    /**
     * Problem 82: countConsonants
     */
    public void problem082_countConsonants() {

        OutputFormatter.printProblemHeader(82, "problem082_countConsonants");

        String input = "java stream API";

        // GOAL:
        // Count consonants

        // BUSINESS LOGIC HERE

        long result = input.chars().mapToObj(ch -> (char) ch).filter(ch -> ch != ' ').filter(ch -> "aeiouAEIOU".indexOf(ch) == -1).count();

        System.out.println("Total Consonants : " + result);

        OutputFormatter.printFooter();
    }

    /**
     * Problem 83: groupStringsByLength
     */
    public void problem083_groupStringsByLength() {

        OutputFormatter.printProblemHeader(83, "problem083_groupStringsByLength");

        List<String> words = List.of("java", "spring", "aws", "docker", "kafka");

        // GOAL:
        // Group strings by length

        // BUSINESS LOGIC HERE

        Map<Integer, List<String>> result = words.stream().collect(Collectors.groupingBy(String::length));

        System.out.println("Strings Grouped By Length : ");
        result.forEach((k, v) -> System.out.println(k + " : " + v));

        OutputFormatter.printFooter();
    }

    /**
     * Problem 84: groupAnagrams
     */
    public void problem084_groupAnagrams() {

        OutputFormatter.printProblemHeader(84, "problem084_groupAnagrams");

        List<String> words = List.of("eat", "tea", "ate", "bat", "tab");

        // GOAL:
        // Group anagrams

        // BUSINESS LOGIC HERE

        Map<String, List<String>> result = words.stream().collect(Collectors.groupingBy(word -> {
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            return new String(chars);
        }));

        System.out.println("Grouped Anagrams : ");
        result.forEach((k, v) -> System.out.println(k + " : " + v));


        OutputFormatter.printFooter();
    }

    /**
     * Problem 85: findPalindromeStrings
     */
    public void problem085_findPalindromeStrings() {

        OutputFormatter.printProblemHeader(85, "problem085_findPalindromeStrings");

        List<String> words = List.of("madam", "racecar", "java", "level", "spring");

        List<String> palindromeStrings = words.stream().filter(word -> word.equalsIgnoreCase(new StringBuilder(word).reverse().toString())).toList();

        System.out.println("Palindrome Strings : " + palindromeStrings);

        OutputFormatter.printFooter();
    }

    /**
     * Problem 86: countPalindromeStrings
     */
    public void problem086_countPalindromeStrings() {

        OutputFormatter.printProblemHeader(86, "problem086_countPalindromeStrings");

        List<String> words = List.of("madam", "racecar", "java", "level", "spring");

        // GOAL:
        // Count palindrome strings

        // BUSINESS LOGIC HERE

        long count = words.stream().filter(word -> word.equalsIgnoreCase(new StringBuilder(word).reverse().toString())).count();
        System.out.println("Total Palindrome Strings : " + count);

        OutputFormatter.printFooter();
    }

    /**
     * Problem 87: longestPalindrome
     */
    public void problem087_longestPalindrome() {

        OutputFormatter.printProblemHeader(87, "problem087_longestPalindrome");

        List<String> words = List.of("madam", "racecar", "java", "level", "malayalam");

        // GOAL:
        // Find longest palindrome

        // BUSINESS LOGIC HERE

        String longestPalindrome = words.stream().filter(word -> word.equalsIgnoreCase(new StringBuilder(word).reverse().toString())).max(Comparator.comparing(String::length)).orElse(null);

        System.out.println("Longest Palindrome : " + longestPalindrome);

        OutputFormatter.printFooter();
    }

    /**
     * Problem 88: partitionEvenOdd
     */
    public void problem088_partitionEvenOdd() {

        OutputFormatter.printProblemHeader(88, "problem088_partitionEvenOdd");

        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // GOAL:
        // Partition numbers into even and odd

        // BUSINESS LOGIC HERE

        Map<Boolean, List<Integer>> map = numbers.stream().collect(Collectors.partitioningBy(number -> number % 2 == 0));

        map.forEach((k, v) -> System.out.println(k + " : " + v));

        OutputFormatter.printFooter();
    }

    private List<Employee> getEmployees() {

        return List.of(new Employee(1, "Vinod", 30, "IT", 95000, List.of("Java", "Spring", "Kafka")), new Employee(2, "Rahul", 25, "HR", 45000, List.of("Recruitment", "Excel")), new Employee(3, "Anjali", 28, "IT", 85000, List.of("Java", "Docker", "AWS")), new Employee(4, "Priya", 35, "Finance", 120000, List.of("Excel", "SAP")), new Employee(5, "Kiran", 40, "IT", 150000, List.of("Java", "Microservices", "Kubernetes")), new Employee(6, "Suresh", 22, "Support", 35000, List.of("Linux", "Networking")));
    }

    /**
     * Problem 89: partitionEmployeesAge
     */
    public void problem089_partitionEmployeesAge() {

        OutputFormatter.printProblemHeader(89, "problem089_partitionEmployeesAge");

        // GOAL:
        // Partition employees based on age > 30

        // BUSINESS LOGIC HERE

        Map<Boolean, List<Employee>> result = getEmployees().stream().collect(Collectors.partitioningBy(employee -> employee.age() > 30));

        result.forEach((k, v) -> System.out.println(k + " : " + v));

        OutputFormatter.printFooter();
    }

    /**
     * Problem 90: partitionSalaries
     */
    public void problem090_partitionSalaries() {

        OutputFormatter.printProblemHeader(90, "problem090_partitionSalaries");

        // GOAL:
        // Partition employees based on salary > 100000

        // BUSINESS LOGIC HERE

        Map<Boolean, List<String>> partitionBySalary = getEmployees().stream().collect(Collectors.partitioningBy(employee -> employee.salary() > 3000, Collectors.mapping(Employee::name, Collectors.toList())));

        partitionBySalary.forEach((k, v) -> System.out.println(k + " : " + v));

        OutputFormatter.printFooter();
    }

    /**
     * Problem 91: highestSalaryPerDepartment
     */
    public void problem091_highestSalaryPerDepartment() {

        OutputFormatter.printProblemHeader(91, "problem091_highestSalaryPerDepartment");

        // GOAL:
        // Find highest paid employee per department

        // BUSINESS LOGIC HERE

        Map<String, Double> highestSalaryPerDepartment = getEmployees().stream().collect(Collectors.groupingBy(Employee::department, Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparingDouble(Employee::salary)), employee -> employee.map(Employee::salary).orElse(0.0))));

        highestSalaryPerDepartment.forEach((k, v) -> System.out.println(k + " : " + v));

        OutputFormatter.printFooter();
    }

    /**
     * Problem 92: lowestSalaryPerDepartment
     */
    public void problem092_lowestSalaryPerDepartment() {

        OutputFormatter.printProblemHeader(92, "problem092_lowestSalaryPerDepartment");

        Map<String, Employee> result = getEmployees().stream().collect(Collectors.groupingBy(Employee::department, Collectors.collectingAndThen(Collectors.minBy(Comparator.comparingDouble(Employee::salary)), Optional::get)));

        result.forEach((k, v) -> System.out.println(k + " : " + v.name() + " : " + v.salary()));

        OutputFormatter.printFooter();
    }


    /**
     * Problem 93: secondHighestSalaryPerDepartment
     */
    public void problem093_secondHighestSalaryPerDepartment() {

        OutputFormatter.printProblemHeader(93, "problem093_secondHighestSalaryPerDepartment");

        Map<String, Optional<Employee>> result = getEmployees().stream().collect(Collectors.groupingBy(Employee::department)).entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, entry -> entry.getValue().stream().sorted(Comparator.comparingDouble(Employee::salary).reversed()).skip(1).findFirst()));

        result.forEach((k, v) -> System.out.println(k + " : " + v));

        OutputFormatter.printFooter();
    }


    /**
     * Problem 94: youngestEmployeePerDepartment
     */
    public void problem094_youngestEmployeePerDepartment() {

        OutputFormatter.printProblemHeader(94, "problem094_youngestEmployeePerDepartment");

        Map<String, Employee> result = getEmployees().stream().collect(Collectors.groupingBy(Employee::department, Collectors.collectingAndThen(Collectors.minBy(Comparator.comparingInt(Employee::age)), Optional::get)));

        result.forEach((k, v) -> System.out.println(k + " : " + v.name() + " : " + v.age()));

        OutputFormatter.printFooter();
    }

    /**
     * Problem 95: oldestEmployeePerDepartment
     */
    public void problem095_oldestEmployeePerDepartment() {

        OutputFormatter.printProblemHeader(95, "problem095_oldestEmployeePerDepartment");

        Map<String, Employee> result = getEmployees().stream().collect(Collectors.groupingBy(Employee::department, Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparingInt(Employee::age)), Optional::get)));

        result.forEach((k, v) -> System.out.println(k + " : " + v.name() + " : " + v.age()));

        OutputFormatter.printFooter();
    }

    /**
     * Problem 96: groupEmployeesByDepartmentAndAge
     */
    public void problem096_groupEmployeesByDepartmentAndAge() {

        OutputFormatter.printProblemHeader(96, "problem096_groupEmployeesByDepartmentAndAge");

        Map<String, Map<Integer, List<Employee>>> result = getEmployees().stream().collect(Collectors.groupingBy(Employee::department, Collectors.groupingBy(Employee::age)));

        System.out.println(result);

        OutputFormatter.printFooter();
    }

    /**
     * Problem 97: multiLevelGrouping
     */
    public void problem097_multiLevelGrouping() {

        OutputFormatter.printProblemHeader(97, "problem097_multiLevelGrouping");

        Map<String, Map<Boolean, List<Employee>>> result = getEmployees().stream().collect(Collectors.groupingBy(Employee::department, Collectors.groupingBy(emp -> emp.salary() > 100000)));

        System.out.println(result);

        OutputFormatter.printFooter();
    }

    /**
     * Problem 98: departmentHighestAvgSalary
     */
    public void problem098_departmentHighestAvgSalary() {

        OutputFormatter.printProblemHeader(98, "problem098_departmentHighestAvgSalary");

        Map.Entry<String, Double> result = getEmployees().stream().collect(Collectors.groupingBy(Employee::department, Collectors.averagingDouble(Employee::salary))).entrySet().stream().max(Map.Entry.comparingByValue()).orElse(null);

        System.out.println("Department With Highest Average Salary : " + result);

        OutputFormatter.printFooter();
    }

    /**
     * Problem 99: departmentLowestAvgSalary
     */
    public void problem099_departmentLowestAvgSalary() {

        OutputFormatter.printProblemHeader(99, "problem099_departmentLowestAvgSalary");

        Map.Entry<String, Double> result = getEmployees().stream().collect(Collectors.groupingBy(Employee::department, Collectors.averagingDouble(Employee::salary))).entrySet().stream().min(Map.Entry.comparingByValue()).orElse(null);

        System.out.println("Department With Lowest Average Salary : " + result);

        OutputFormatter.printFooter();
    }


    /**
     * Problem 100: employeesSortedSalaryDescAgeAsc
     */
    public void problem100_employeesSortedSalaryDescAgeAsc() {

        OutputFormatter.printProblemHeader(100, "problem100_employeesSortedSalaryDescAgeAsc");

        List<Employee> result = getEmployees().stream().sorted(Comparator.comparingDouble(Employee::salary).reversed().thenComparing(Employee::age)).toList();

        System.out.println("Employees Sorted By Salary Descending And Age Ascending : " + result);

        OutputFormatter.printFooter();
    }

    /**
     * Problem 101: salaryHistogram
     */
    public void problem101_salaryHistogram() {

        OutputFormatter.printProblemHeader(101, "problem101_salaryHistogram");

        Map<String, Long> result = getEmployees().stream().collect(Collectors.groupingBy(emp -> {
            if (emp.salary() < 50000) return "LOW";

            if (emp.salary() <= 100000) return "MEDIUM";

            return "HIGH";
        }, Collectors.counting()));

        result.forEach((k, v) -> System.out.println(k + " : " + v));

        OutputFormatter.printFooter();
    }

    /**
     * Problem 102: employeeMapById
     */

    public void problem102_employeeMapById() {

        OutputFormatter.printProblemHeader(102, "problem102_employeeMapById");

        Map<Integer, Employee> result = getEmployees().stream().collect(Collectors.toMap(Employee::id, Function.identity()));

        System.out.println(result);

        OutputFormatter.printFooter();
    }

    /**
     * Problem 104: handleDuplicateKeysToMap
     */
    public void problem104_handleDuplicateKeysToMap() {

        OutputFormatter.printProblemHeader(104, "problem104_handleDuplicateKeysToMap");

        List<String> words = List.of("java", "spring", "java", "docker");

        Map<String, String> result = words.stream().collect(Collectors.toMap(Function.identity(), Function.identity(), (existing, duplicate) -> existing));

        System.out.println("Map After Handling Duplicate Keys : " + result);

        OutputFormatter.printFooter();
    }

}