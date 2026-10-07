
Important note:
- Problems 1–104 are implemented
- Problem 103 is not present in the repo
- Problems 106–150 are mostly blank stubs / “NOT_STARTED”
- So the real working set is 1–104, with 106–150 as placeholders

Below is a compact 5-column table with:
1) Problem No.
2) Problem / Goal
3) Expected Output
4) Major Java Stream Functions Used
5) Typical Mistakes / Notes

| Problem No. | Problem / Goal | Expected Output | Major Java Stream Functions Used | Typical Mistakes / Notes |
|---|---|---|---|---|
| 1 | findAllEvenNumbers | [2, 4, 6, 10] | stream(), filter(), toList() | forgetting distinct() before filter |
| 2 | findAllOddNumbers | [1, 3, 5, 7] | stream(), filter(), toList() | default list may include duplicates if not distinct |
| 3 | countEvenNumbers | 4 | stream(), filter(), count() | counting before filtering incorrectly |
| 4 | countOddNumbers | 4 | stream(), filter(), count() | using wrong condition |
| 5 | findMaximumNumber | 10 | stream(), max(), Integer::compareTo | not handling empty list |
| 6 | findMinimumNumber | 1 | stream(), min(), mapToInt() | no orElse fallback |
| 7 | findAverage | 4.75 | stream(), mapToInt(), average() | compute sum/count manually with integer division |
| 8 | findSum | 38 | stream(), mapToInt(), sum() | using int overflow on large data |
| 9 | squareEveryNumber | [1, 4, 9, 16, 25, 36, 49, 100] | stream(), map() | applying map on wrong list or missing boxing |
| 10 | cubeEveryNumber | [1, 8, 27, 64, 125, 216, 343, 512, 729, 1000] | IntStream.rangeClosed(), map(), boxed(), toList() | wrong range, not converting IntStream to List |
| 11 | removeDuplicates | [1, 2, 3, 4, 5, 6, 7, 10] | stream(), distinct() | duplicate removal on mutable list must be applied before transform |
| 12 | sortAscending | [2, 2, 3, 4, 5, 6, 7, 7, 10, 12] | stream(), sorted() | sorting in place not stream-based |
| 13 | sortDescending | [10, 9, 8, 7, 6, 5, 4, 3, 2, 1] | stream(), sorted(Comparator.reverseOrder()) | using reverse on primitive arrays incorrectly |
| 14 | findFirstElement | 1 | stream(), findFirst() | forgetting orElse(-1) fallback |
| 15 | findFirstEvenNumber | 2 | stream(), filter(), findFirst() | calling findFirst before filter |
| 16 | findFirstOddNumber | 1 | stream(), filter(), findFirst() | wrong parity check |
| 17 | findAnyElement | any odd value | stream(), filter(), findAny() | assuming findAny() always returns first item |
| 18 | convertStringsToUppercase | VINOD ,KUMAR ,REDDY | stream(), map(String::toUpperCase), collect(joining()) | not joining with separator |
| 19 | convertStringsToLowercase | vinod ,kumar ,reddy | stream(), map(String::toLowerCase) | forgetting to transform each string |
| 20 | findStringLengths | {vinodKumarReddy=15, ALTIMERTRIK=10} | stream(), collect(toMap()) | duplicate keys cause IllegalStateException |
| 21 | countLongStrings (>4) | 5 | stream(), filter(), count() | using length >= 4 instead of > 4 |
| 22 | findLongestString | Microservices | stream(), max(Comparator.comparing(String::length)) | not handling empty input |
| 23 | findShortestString | Java | stream(), min(Comparator.comparing(String::length)) | wrong comparator or ignoring empty case |
| 24 | joinStringsWithComma | Java, SpringBoot, Microservices, Kafka, Docker, Kubernetes | stream(), collect(Collectors.joining(", ")) | forgetting delimiter |
| 25 | checkAllPositive | false | stream(), allMatch() | using allMatch() with no null guard |
| 26 | checkAnyNegative | true | stream(), anyMatch() | wrong condition sign |
| 27 | checkNoneNull | false | stream(), allMatch(str -> str != null && !str.isBlank()) | null values can crash if not checked |
| 28 | countOccurrences | character frequency map for Microservices | chars(), mapToObj(), groupingBy(), counting() | not converting char to object stream correctly |
| 29 | findDuplicateNumbers | [1, 2, 4] | groupingBy(), counting(), filter() | not using Map.Entry::getValue > 1 |
| 30 | findUniqueNumbers | [3, 5, 6, 7, 8] | groupingBy(), counting(), filter() | unique distinction is easy to confuse with duplicate logic |
| 31 | findEmployeeHighestSalary | highest salary employee | stream(), max(Comparator.comparingDouble(Employee::salary)) | not handling empty list |
| 32 | findEmployeeLowestSalary | lowest salary employee | stream(), sorted(...).findFirst() | sorting before filtering is unnecessary |
| 33 | findAverageSalary | average salary across employees | stream(), mapToDouble(Employee::salary), average() | integer division issue if not using double |
| 34 | countEmployees | total employee count | stream(), count() | forgetting count() on stream |
| 35 | findEmployeesGT50000 | employees whose salary > 50000 | stream(), filter() | using >= instead of > |
| 36 | findEmployeesFromIT | employees in IT department | stream(), filter(emp -> dept.equalsIgnoreCase("IT")) | case-sensitivity mismatch |
| 37 | getEmployeeNames | list of names | stream(), map(Employee::name) | forgetting to collect to List |
| 38 | sortEmployeesBySalary | highest salary first | stream(), sorted(Comparator.comparingDouble(...).reversed()) | not using comparator correctly |
| 39 | sortEmployeesByAge | oldest first | stream(), sorted(Comparator.comparingInt(...).reversed()) | sorting ascending vs descending confusion |
| 40 | sortEmployeesByDepartment | alphabetic dept order | stream(), sorted(Comparator.comparing(Employee::department)) | comparator on String requires natural order |
| 41 | sortDepartmentThenSalary | grouped by department then salary | stream(), sorted(Comparator.comparing(...).thenComparing(...)) | wrong ordering precedence |
| 42 | findYoungestEmployee | lowest age employee | stream(), min(Comparator.comparingInt(Employee::age)) | using max for youngest |
| 43 | findOldestEmployee | highest age employee | stream(), max(Comparator.comparingInt(Employee::age)) | using min for oldest |
| 44 | findTop3HighestSalaries | top 3 employees by salary | stream(), sorted(...).limit(3) | forgetting limit() |
| 45 | findBottom3Salaries | bottom 3 employees by salary | stream(), sorted(...).limit(3) | sorting ascending but not using correct comparator |
| 46 | findSecondHighestSalary | second highest employee | sorted(...).skip(1).findFirst() | skipping wrong number |
| 47 | findThirdHighestSalary | third highest employee | sorted(...).skip(2).findFirst() | off-by-one bug |
| 48 | findNthHighestSalary | n-th highest employee | sorted(...).skip(n - 1).findFirst() | using wrong index when n=1 |
| 49 | countEmployeesPerDepartment | map dept -> count | groupingBy(Employee::department, counting()) | duplicate keys are handled automatically |
| 50 | groupEmployeesByDepartment | map dept -> employee names | groupingBy(Employee::department, mapping(Employee::name, toList())) | grouping before mapping is key |
| 51 | groupEmployeesByAge | map age -> list of names | groupingBy(Employee::age, mapping(Employee::name, toList())) | age duplicates can group correctly |
| 52 | groupEmployeesBySalaryRange | LOW / MEDIUM / HIGH buckets | groupingBy(employee -> condition, mapping(...)) | range boundaries are often wrong |
| 53 | partitionBySalary | salary > 50000 split into true/false | partitioningBy(emp -> emp.salary() > 50000, mapping(...)) | forgetting collector with mapping |
| 54 | partitionByAge | age > 30 split into true/false | partitioningBy(emp -> emp.age() > 30) | using >= instead of > |
| 55 | employeeNamesPerDepartment | department -> list of names | groupingBy(Employee::department, mapping(Employee::name, toList())) | forgetting mapping collector |
| 56 | departmentWiseSalarySum | total salary per department | groupingBy(Employee::department, summingDouble(Employee::salary)) | summing with wrong field |
| 57 | departmentWiseAverageSalary | average salary per department | groupingBy(Employee::department, averagingDouble(Employee::salary)) | using count instead of average |
| 58 | departmentWiseMaxSalary | max salary in each department | groupingBy(..., collectingAndThen(maxBy(...), employee -> employee.map(Employee::salary).orElse(0.0))) | maxBy on Optional is easy to mishandle |
| 59 | departmentWiseMinSalary | min salary in each department | groupingBy(..., collectingAndThen(minBy(...), employee -> employee.map(Employee::salary).orElse(0.0))) | using max instead of min |
| 60 | departmentHighestEmployeeCount | department with most employees | groupingBy(..., counting()), entrySet().stream().max(...) | tie handling is ignored unless coded |
| 61 | flattenNestedList | [1,2,3,4,5,6,7,8,9] | flatMap(list -> list.stream()) | not flattening nested lists before collecting |
| 62 | flattenEmployeeSkills | all skills in one list | flatMap(employee -> employee.skills().stream()) | mapping vs flattening confusion |
| 63 | distinctSkills | unique skill list | flatMap(...), distinct() | duplicates remain if distinct() is missed |
| 64 | sortedSkills | alphabetically sorted unique skills | flatMap(...), distinct(), sorted() | sorting before distinct can be fine but not required |
| 65 | countDistinctSkills | number of unique skills | flatMap(...), distinct(), count() | counting raw skills instead of unique skills |
| 66 | skillFrequency | skill -> frequency | flatMap(...), groupingBy(Function.identity(), counting()) | using count() without grouping |
| 67 | mostCommonSkill | most frequent skill | groupingBy(..., counting()), max(Comparator.comparingLong(Map.Entry::getValue)) | tie handling is often forgotten |
| 68 | leastCommonSkill | least frequent skill | groupingBy(..., counting()), min(...) | tie handling ignored |
| 69 | employeesHavingJavaSkill | names with Java skill | filter(employee -> employee.skills().stream().anyMatch(skill -> skill.equalsIgnoreCase("java"))) | case-sensitive compare without equalsIgnoreCase |
| 70 | employeesHavingMultipleSkills | names with >1 skill | filter(employee -> employee.skills().stream().count() > 1) | using size() on list not stream count |
| 71 | frequencyMapNumbers | {1=1, 2=2, 3=3, 4=4} | groupingBy(Function.identity(), counting()) | forgetting to avoid duplicates |
| 72 | frequencyMapWords | {java=3, spring=2, docker=1} | groupingBy(Function.identity(), counting()) | using String::length instead of identity |
| 73 | frequencyMapCharacters | character frequencies in “java” | chars(), mapToObj(), groupingBy(), counting() | not handling char cast properly |
| 74 | firstNonRepeatedCharacter | t in “stress” | groupingBy(..., counting()), filter(entry -> value == 1), findFirst() | wrong order if not using LinkedHashMap |
| 75 | firstRepeatedCharacter | r in “programming” | groupingBy(..., counting()), filter(value > 1), findFirst() | scanning order not preserved without LinkedHashMap |
| 76 | mostRepeatedCharacter | highest-frequency char in “programming” | groupingBy(..., counting()), max(...) | ties are not handled cleanly |
| 77 | mostRepeatedWord | java | groupingBy(..., counting()), max(Map.Entry.comparingByValue()) | tie handling is ignored |
| 78 | leastRepeatedWord | spring (tie possible with docker) | groupingBy(..., counting()), min(Map.Entry.comparingByValue()) | ties need deterministic handling |
| 79 | findDuplicatesInStringList | [java, spring] | groupingBy(..., counting()), filter(value > 1) | duplicates list may not preserve insertion order |
| 80 | findDuplicateCharacters | repeated letters from “programming” | groupingBy(..., counting()), filter(value > 1) | must convert to char stream correctly |
| 81 | countVowels | 7 in “java stream API” | filter(ch -> "aeiou".indexOf(ch) != -1) | not converting to lowercase before checking |
| 82 | countConsonants | 6 in “java stream API” | filter(ch -> "aeiouAEIOU".indexOf(ch) == -1) | counting spaces accidentally |
| 83 | groupStringsByLength | groups by word length | groupingBy(String::length) | forgetting to convert to list after grouping |
| 84 | groupAnagrams | {aet=[eat, tea, ate], abt=[bat, tab]} | groupingBy(word -> sortedChars(word)) | not normalizing word keys |
| 85 | findPalindromeStrings | [madam, racecar, level] | filter(word -> reverse equals original) | case differences not normalized |
| 86 | countPalindromeStrings | 3 | filter(...).count() | not handling palindrome check carefully |
| 87 | longestPalindrome | malayalam | filter(...).max(Comparator.comparing(String::length)) | tie handling not implemented |
| 88 | partitionEvenOdd | {false=[1,3,5,7,9], true=[2,4,6,8,10]} | partitioningBy(number -> number % 2 == 0) | comparing with 0 but not using Boolean split |
| 89 | partitionEmployeesAge | split by age > 30 | partitioningBy(employee -> employee.age() > 30) | wrong age threshold or field |
| 90 | partitionSalaries | split by salary > 3000 | partitioningBy(employee -> employee.salary() > 3000, mapping(...)) | all true if salary values are large |
| 91 | highestSalaryPerDepartment | map dept -> max salary | groupingBy(Employee::department, collectingAndThen(maxBy(...), employee -> ...)) | using wrong comparator or empty result |
| 92 | lowestSalaryPerDepartment | map dept -> min salary | groupingBy(..., collectingAndThen(minBy(...), ...)) | missing Optional fallback |
| 93 | secondHighestSalaryPerDepartment | second highest employee per department | groupingBy(...).entrySet().stream().collect(toMap(...)) + sorted skip(1) | complex nested logic can be error-prone |
| 94 | youngestEmployeePerDepartment | youngest employee by dept | groupingBy(..., collectingAndThen(minBy(...), ...)) | using max instead of min |
| 95 | oldestEmployeePerDepartment | oldest employee by dept | groupingBy(..., collectingAndThen(maxBy(...), ...)) | using min instead of max |
| 96 | groupEmployeesByDepartmentAndAge | nested map dept -> age -> employees | groupingBy(Employee::department, groupingBy(Employee::age)) | nested map is tricky to print correctly |
| 97 | multiLevelGrouping | dept -> whether salary > 100000 -> employees | groupingBy(Employee::department, groupingBy(emp -> emp.salary() > 100000)) | forgetting nested collector type |
| 98 | departmentHighestAvgSalary | department with highest average salary | groupingBy(..., averagingDouble(Employee::salary)), entrySet().stream().max(...) | tie handling ignored |
| 99 | departmentLowestAvgSalary | department with lowest average salary | groupingBy(..., averagingDouble(...)), min(...) | off-by-one in min logic |
| 100 | employeesSortedSalaryDescAgeAsc | employees sorted by salary descending, then age ascending | sorted(Comparator.comparingDouble(Employee::salary).reversed().thenComparing(Employee::age)) | wrong ordering precedence between salary and age |
| 101 | salaryHistogram | LOW / MEDIUM / HIGH salary buckets | groupingBy(emp -> {if ...}, counting()) | missing else / wrong boundary values |
| 102 | employeeMapById | Map<Integer, Employee> keyed by id | toMap(Employee::id, Function.identity()) | duplicate IDs cause exception |
| 103 | [not found in repo] | missing implementation | — | repo has no Problem 103 source |
| 104 | handleDuplicateKeysToMap | duplicate keys resolved by keeping first value | toMap(keyMapper, valueMapper, (existing, duplicate) -> existing) | using merge logic without duplicate resolver causes exception |
