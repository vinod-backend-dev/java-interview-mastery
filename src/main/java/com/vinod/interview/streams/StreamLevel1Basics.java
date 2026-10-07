package com.vinod.interview.streams;

import com.vinod.interview.utility.OutputFormatter;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class StreamLevel1Basics {
    /**
     * Problem 1: findAllEvenNumbers
     */
    // DIFFICULTY: TBD
    // STATUS: NOT_STARTED
    public void problem001_findAllEvenNumbers() {

        OutputFormatter.printProblemHeader(1, "problem001_findAllEvenNumbers");

        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 10);

        List<Integer> result = nums.stream().distinct().filter(n -> n % 2 == 0).toList();

        result.forEach(ele -> System.out.println(ele + " "));

        OutputFormatter.printFooter();


    }

    /**
     * Problem 2: findAllOddNumbers
     */
    // DIFFICULTY: TBD
    // STATUS: NOT_STARTED
    public void problem002_findAllOddNumbers() {

        OutputFormatter.printProblemHeader(2, "problem002_findAllOddNumbers");
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 10);

        List<Integer> result = nums.stream().distinct().filter(n -> n % 2 != 0).toList();

        result.forEach(ele -> System.out.println(ele + " "));

        OutputFormatter.printFooter();
    }

    /**
     * Problem 3: countEvenNumbers
     */
    // DIFFICULTY: TBD
    // STATUS: NOT_STARTED
    public void problem003_countEvenNumbers() {


        OutputFormatter.printProblemHeader(3, "problem003_countEvenNumbers");
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 10);

        long count = nums.stream().distinct().filter(num -> num % 2 == 0).count();

        System.out.println("The count pf all even numbers is " + count);
        OutputFormatter.printFooter();


    }

    /**
     * Problem 4: countOddNumbers
     */
    // DIFFICULTY: TBD
    // STATUS: NOT_STARTED
    public void problem004_countOddNumbers() {

        OutputFormatter.printProblemHeader(4, "problem004_countOddNumbers");
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 10);

        long count = nums.stream().distinct().filter(num -> num % 2 != 0).count();

        System.out.println("The count of all odd numbers is " + count);
        OutputFormatter.printFooter();


    }

    /**
     * Problem 5: findMaximumNumber
     */
    // DIFFICULTY: TBD
    // STATUS: NOT_STARTED
    public void problem005_findMaximumNumber() {


        OutputFormatter.printProblemHeader(5, "problem005_findMaximumNumber");
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 10);

        int maxNumber = nums.stream().distinct().max(Integer::compareTo).orElse(-1);

        System.out.println("The max of all  numbers is " + maxNumber);
        OutputFormatter.printFooter();
    }

    /**
     * Problem 6: findMinimumNumber
     */
    // DIFFICULTY: TBD
    // STATUS: NOT_STARTED
    public void problem006_findMinimumNumber() {

        OutputFormatter.printProblemHeader(6, "problem006_findMinimumNumber");
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 10);

        int min = nums.stream().mapToInt(Integer::intValue).min().orElse(Integer.MAX_VALUE);

        System.out.println("The min of all  numbers is " + min);
        OutputFormatter.printFooter();

    }

    /**
     * Problem 7: findAverage
     */
    // DIFFICULTY: TBD
    // STATUS: NOT_STARTED
    public void problem007_findAverage() {
        OutputFormatter.printProblemHeader(7, "problem007_findAverage");
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 10);

        double avg = nums.stream().mapToInt(Integer::intValue).average().orElseThrow();


        System.out.println("The average of all  numbers is " + avg);
        OutputFormatter.printFooter();

    }

    /**
     * Problem 8: findSum
     */
    // DIFFICULTY: TBD
    // STATUS: NOT_STARTED
    public void problem008_findSum() {

        OutputFormatter.printProblemHeader(8, "problem008_findSum");
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 10);

        int sum = nums.stream().mapToInt(Integer::intValue).sum();

        System.out.println("The sum of all  numbers is " + sum);
        OutputFormatter.printFooter();

    }

    /**
     * Problem 9: squareEveryNumber
     */
    // DIFFICULTY: TBD
    // STATUS: NOT_STARTED
    public void problem009_squareEveryNumber() {


        OutputFormatter.printProblemHeader(9, "problem009_squareEveryNumber");
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 10);

        List<Integer> result = nums.stream().map(ele -> ele * ele).toList();

        System.out.println("The squares of  numbers is " + result);
        OutputFormatter.printFooter();
    }

    /**
     * Problem 10: cubeEveryNumber
     */
    // DIFFICULTY: TBD
    // STATUS: NOT_STARTED
    public void problem010_cubeEveryNumber() {

        OutputFormatter.printProblemHeader(10, "problem010_cubeEveryNumber");

        List<Integer> result = IntStream.rangeClosed(1, 10).map(ele -> ele * ele * ele).boxed().toList();


        System.out.println("cubeEveryNumber  " + result);
        OutputFormatter.printFooter();
    }

    /**
     * Problem 11: removeDuplicates
     */
    // DIFFICULTY: TBD
    // STATUS: NOT_STARTED
    public void problem011_removeDuplicates() {

        OutputFormatter.printProblemHeader(11, "problem011_removeDuplicates");

        List<Integer> nums = Arrays.asList(1, 2, 2, 3, 4, 5, 6, 7, 7, 10);

        // from intStream to List<integer>

        List<Integer> result = nums.stream().distinct().toList();


        System.out.println("problem011_removeDuplicates  " + result);
        OutputFormatter.printFooter();

    }

    /**
     * Problem 12: sortAscending
     */
    // DIFFICULTY: TBD
    // STATUS: NOT_STARTED
    public void problem012_sortAscending() {

        OutputFormatter.printProblemHeader(12, "problem012_sortAscending");

        List<Integer> nums = Arrays.asList(12, 2, 2, 3, 4, 5, 6, 7, 7, 10);

        // from intstrem to List<integer>

        List<Integer> result = nums.stream().sorted().toList();  // natural order sorting


        System.out.println("problem012_sortAscending  " + result);
        OutputFormatter.printFooter();

    }

    /**
     * Problem 13: sortDescending
     */
    // DIFFICULTY: TBD
    // STATUS: NOT_STARTED
    public void problem013_sortDescending() {


        OutputFormatter.printProblemHeader(13, "problem013_sortDescending");

        List<Integer> nums = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> result = nums.stream().sorted(Comparator.reverseOrder()).toList();


        System.out.println("problem013_sortDescending  " + result);
        OutputFormatter.printFooter();
    }

    /**
     * Problem 14: findFirstElement
     */
    // DIFFICULTY: TBD
    // STATUS: NOT_STARTED
    public void problem014_findFirstElement() {
        OutputFormatter.printProblemHeader(14, "problem014_findFirstElement");
        List<Integer> nums = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8));

        int num = nums.stream().mapToInt(Integer::intValue).findFirst().orElse(-1);

        System.out.println("problem014_findFirstElement  " + num);
        OutputFormatter.printFooter();
    }

    /**
     * Problem 15: findFirstEvenNumber
     */
    // DIFFICULTY: TBD
    // STATUS: NOT_STARTED
    public void problem015_findFirstEvenNumber() {
        OutputFormatter.printProblemHeader(15, "problem015_findFirstEvenNumber");
        List<Integer> nums = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8));

        int result = nums.stream().filter(num -> num % 2 == 0).findFirst().orElse(-1);

        System.out.println("problem015_findFirstEvenNumber  " + result);
        OutputFormatter.printFooter();

    }

    /**
     * Problem 16: findFirstOddNumber
     */
    // DIFFICULTY: TBD
    // STATUS: NOT_STARTED
    public void problem016_findFirstOddNumber() {

        OutputFormatter.printProblemHeader(16, "problem016_findFirstOddNumber");
        List<Integer> nums = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8));

        int result = nums.stream().filter(num -> num % 2 != 0).findFirst().orElse(-1);

        System.out.println("problem016_findFirstOddNumber  " + result);
        OutputFormatter.printFooter();
    }

    /**
     * Problem 17: findAnyElement
     */
    // DIFFICULTY: TBD
    // STATUS: NOT_STARTED
    public void problem017_findAnyElement() {

        OutputFormatter.printProblemHeader(17, "problem017_findAnyElement");
        List<Integer> nums = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8));

        int result = nums.stream().filter(num -> num % 2 != 0).findAny().orElse(-1);

        System.out.println("problem017_findAnyElement  " + result);
        OutputFormatter.printFooter();
    }

    /**
     * Problem 18: convertStringsToUppercase
     */
    // DIFFICULTY: TBD
    // STATUS: NOT_STARTED
    public void problem018_convertStringsToUppercase() {


        OutputFormatter.printProblemHeader(18, "problem018_convertStringsToUppercase");
        List<String> names = new ArrayList<>(List.of("Vinod", "kumar" , "reddy"));

        String result = names.stream().map(String :: toUpperCase).collect(Collectors.joining(" ,"));

        System.out.println("problem018_convertStringsToUppercase  " + result);
        OutputFormatter.printFooter();


    }

    /**
     * Problem 19: convertStringsToLowercase
     */
    // DIFFICULTY: TBD
    // STATUS: NOT_STARTED
    public void problem019_convertStringsToLowercase() {


        OutputFormatter.printProblemHeader(19, "problem019_convertStringsToLowercase");
        List<String> names = new ArrayList<>(List.of("Vinod", "kumar" , "reddy"));

        String result = names.stream().map(String :: toLowerCase).collect(Collectors.joining(" ,"));

        System.out.println("problem019_convertStringsToLowercase  " + result);
        OutputFormatter.printFooter();

    }

    /**
     * Problem 20: findStringLengths
     */
    // DIFFICULTY: TBD
    // STATUS: NOT_STARTED
    public void problem020_findStringLengths() {

        OutputFormatter.printProblemHeader(20, "problem020_findStringLengths");

        List<String> str = List.of("vinodKumarReddy", "ALTIMERTRIK");

        Map<String, Integer> result = str.stream().collect(Collectors.toMap(Function.identity(), String::length));
        result.entrySet().forEach(a-> System.out.println(a.getKey() + " : " + a.getValue()));

        OutputFormatter.printFooter();
    }

    /**
     * Problem 21: countLongStrings  Goal: Count the number of strings whose length is greater than a given threshold.
     */
    // DIFFICULTY: TBD
    // STATUS: NOT_STARTED
    public void problem021_countLongStrings() {

        OutputFormatter.printProblemHeader(21, "problem021_countLongStrings");

        List<String> words = List.of(
                "Java",
                "SpringBoot",
                "Microservices",
                "Kafka",
                "Docker",
                "Kubernetes"
        );

  //     long count =  words.stream().map(String::length).filter(x->x>4).count();

        long count = words.stream().filter(word -> word.length() > 4).count();


       System.out.println("the number of strings whose length is greater than 4 is  : " + count);

        OutputFormatter.printFooter();

    }

    /**
     * Problem 22: findLongestString
     */
    // DIFFICULTY: TBD
    // STATUS: NOT_STARTED
    public void problem022_findLongestString() {


        OutputFormatter.printProblemHeader(22, "problem022_findLongestString");

        List<String> words = List.of(
                "Java",
                "SpringBoot",
                "Microservices",
                "Kafka",
                "Docker",
                "Kubernetes"
        );

        String longest = words.stream().max(Comparator.comparing(String :: length)).orElseThrow();

        System.out.println("he longest string from a list using Java Streams  : " + longest);

        OutputFormatter.printFooter();

    }

    /**
     * Problem 23: findShortestString
     */
    // DIFFICULTY: TBD
    // STATUS: NOT_STARTED
    public void problem023_findShortestString() {

        OutputFormatter.printProblemHeader(23, "problem023_findShortestString");

        List<String> words = List.of(
                "Java",
                "SpringBoot",
                "Microservices",
                "Kafka",
                "Docker",
                "Kubernetes"
        );

        String shortest = words.stream().min(Comparator.comparing(String :: length)).orElseThrow();
        System.out.println("The shortest string from a list using Java Streams  : " + shortest);

        OutputFormatter.printFooter();
    }

    /**
     * Problem 24: joinStringsWithComma
     */
    // DIFFICULTY: TBD
    // STATUS: NOT_STARTED
    public void problem024_joinStringsWithComma() {


        OutputFormatter.printProblemHeader(24, "problem024_joinStringsWithComma");

        List<String> words = List.of(
                "Java",
                "SpringBoot",
                "Microservices",
                "Kafka",
                "Docker",
                "Kubernetes"
        );

        String sentence = words.stream().collect(Collectors.joining(", "));

        System.out.println("problem024_joinStringsWithComma :  "+ sentence);
        OutputFormatter.printFooter();

    }

    /**
     * Problem 25: checkAllPositive
     */
    // DIFFICULTY: TBD
    // STATUS: NOT_STARTED
    public void problem025_checkAllPositive() {


        OutputFormatter.printProblemHeader(25, "problem025_checkAllPositive");
        List<Integer> nums = new ArrayList<>(List.of(1, -2, 3, 4, 5, 6, 7, 8));

        boolean allPositive = nums.stream().allMatch(num -> num >0 );

        System.out.println("problem025_checkAllPositive  " + allPositive);
        OutputFormatter.printFooter();


    }

    /**
     * Problem 26: checkAnyNegative
     */
    // DIFFICULTY: TBD
    // STATUS: NOT_STARTED
    public void problem026_checkAnyNegative() {

        OutputFormatter.printProblemHeader(26, "problem026_checkAnyNegative");
        List<Integer> nums = new ArrayList<>(List.of(1, -2, 3, 4, 5, 6, 7, 8));

        boolean anyNegative = nums.stream().anyMatch(num -> num < 0 );

        System.out.println("problem025_checkAllPositive  " + anyNegative);
        OutputFormatter.printFooter();
    }

    /**
     * Problem 27: checkNoneNull
     */
    // DIFFICULTY: TBD
    // STATUS: NOT_STARTED
    public void problem027_checkNoneNull() {


        OutputFormatter.printProblemHeader(23, "problem024_joinStringsWithComma");

        List<String> words = Arrays.asList(
                "Java",
                "SpringBoot",
                "Microservices",
                "Kafka",
                "Docker",
                "Kubernetes",
                null
        );

        boolean anyNull = words.stream().allMatch(str -> str!=null &&  !str.isBlank() );
        System.out.println("problem027_checkNoneNull  " + anyNull);
        OutputFormatter.printFooter();

    }

    /**
     * Problem 28: countOccurrences
     */
    // DIFFICULTY: TBD
    // STATUS: NOT_STARTED
    public void problem028_countOccurrences() {
        OutputFormatter.printProblemHeader(28, "problem028_countOccurrences");

        String str = "Microservices";

        Map<Character, Long> frequencyMap = str.toLowerCase().chars()
                .mapToObj(ch-> (char) ch)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap :: new ,Collectors.counting()));

        frequencyMap.forEach((key, value) -> System.out.println(key + " -> " + value));
        OutputFormatter.printFooter();




    }

    /**
     * Problem 29: findDuplicateNumbers
     */
    // DIFFICULTY: TBD
    // STATUS: NOT_STARTED
    public void problem029_findDuplicateNumbers() {

        OutputFormatter.printProblemHeader(29, "problem029_findDuplicateNumbers");

        List<Integer> numbers = List.of(1, 2, 3, 2, 4, 5, 1, 6, 7, 4, 8);


       List<Integer> duplicates = numbers.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream().filter(entry->entry.getValue() > 1 ).map(Map.Entry::getKey).toList();

        System.out.println("Duplicate Numbers : " + duplicates);

        OutputFormatter.printFooter();
    }

    /**
     * Problem 30: findUniqueNumbers
     */
    // DIFFICULTY: TBD
    // STATUS: NOT_STARTED
    public void problem030_findUniqueNumbers() {

        OutputFormatter.printProblemHeader(30, "problem030_findUniqueNumbers");

        List<Integer> numbers = List.of(1, 2, 3, 2, 4, 5, 1, 6, 7, 4, 8);


        List<Integer> uniqueNumbers = numbers.stream().collect(Collectors.groupingBy(Function.identity() , Collectors.counting())).entrySet().stream().filter(entry-> entry.getValue() == 1).map(Map.Entry::getKey).toList();


        System.out.println("Unique Numbers : " + uniqueNumbers);

        OutputFormatter.printFooter();
    }



}