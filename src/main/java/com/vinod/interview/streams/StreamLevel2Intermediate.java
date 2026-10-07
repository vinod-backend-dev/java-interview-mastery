package com.vinod.interview.streams;

import com.vinod.interview.model.Employee;
import com.vinod.interview.utility.OutputFormatter;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamLevel2Intermediate {

    private List<Employee> getEmployees() {

        return List.of(new Employee(1, "Vinod", 30, "IT", 95000, List.of("Java", "Spring", "Kafka")), new Employee(2, "Rahul", 25, "HR", 45000, List.of("Recruitment", "Excel")), new Employee(3, "Anjali", 28, "IT", 85000, List.of("Java", "Docker", "AWS")), new Employee(4, "Priya", 35, "Finance", 120000, List.of("Excel", "SAP")), new Employee(5, "Kiran", 40, "IT", 150000, List.of("Java", "Microservices", "Kubernetes")), new Employee(6, "Suresh", 22, "Support", 35000, List.of("Linux", "Networking")));
    }

    /**
     * Problem 31: findEmployeeHighestSalary
     */


    public void problem031_findEmployeeHighestSalary() {

        OutputFormatter.printProblemHeader(31, "problem031_findEmployeeHighestSalary");

        List<Employee> employees = getEmployees();

        Employee employee = employees.stream().max(Comparator.comparingDouble(Employee::salary)).orElseThrow();

        System.out.println("Employee with highest salary = " + employee);

        OutputFormatter.printFooter();


    }

    /**
     * Problem 32: findEmployeeLowestSalary
     */


    public void problem032_findEmployeeLowestSalary() {
        OutputFormatter.printProblemHeader(32, "findEmployeeLowestSalary");

        List<Employee> employees = getEmployees();

        Employee employee = employees.stream().sorted(Comparator.comparingDouble(Employee::salary)).findFirst().orElseThrow();

        System.out.println("Employee with lowest salary = " + employee);

        OutputFormatter.printFooter();

    }

    /**
     * Problem 33: findAverageSalary
     */


    public void problem033_findAverageSalary() {

        // find average salary of all employee
        OutputFormatter.printProblemHeader(33, "problem033_findAverageSalary");

        List<Employee> employees = getEmployees();

        double averageSalary = employees.stream().mapToDouble(Employee::salary).average().orElseThrow();

        System.out.println("All Employee average salary = " + averageSalary);

        OutputFormatter.printFooter();

    }

    /**
     * Problem 34: countEmployees
     */


    public void problem034_countEmployees() {
        //Count all employees
        OutputFormatter.printProblemHeader(34, "problem034_countEmployees");

        List<Employee> employees = getEmployees();

        long count = employees.stream().count();

        System.out.println("total employee = " + count);

        OutputFormatter.printFooter();

    }

    /**
     * Problem 35: findEmployeesGT50000
     */


    // GOAL: Find employees whose sa*ary > 50000
    public void problem035_findEmployeesGT50000() {


        OutputFormatter.printProblemHeader(35, "problem035_findEmployeesGT50000");

        List<Employee> employees = getEmployees();

        List<Employee> empGT50K = employees.stream().filter(emp -> emp.salary() > 50000).toList();

        System.out.println("Employees whose salary greater than 50k are  = " + empGT50K);

        OutputFormatter.printFooter();

    }

    /**
     * Problem 36: findEmployeesFromIT
     */


    // GOAL: Find employees belonging to IT department
    public void problem036_findEmployeesFromIT() {


        OutputFormatter.printProblemHeader(36, "problem036_findEmployeesFromIT");

        List<Employee> employees = getEmployees();

        List<Employee> employeeFromIT = employees.stream().filter(emp -> emp.department().equalsIgnoreCase("IT")).toList();

        System.out.println("List of IT employees are   = " + employeeFromIT);

        OutputFormatter.printFooter();

    }

    /**
     * Problem 37: getEmployeeNames
     */


    public void problem037_getEmployeeNames() {

        // GOAL: Extract employee names

        OutputFormatter.printProblemHeader(37, "problem037_getEmployeeNames");

        List<Employee> employees = getEmployees();

        List<String> employeeNames = employees.stream().map(Employee::name).toList();

        System.out.println("employee names are : " + employeeNames);

        OutputFormatter.printFooter();


    }

    /**
     * Problem 38: sortEmployeesBySalary
     */


    public void problem038_sortEmployeesBySalary() {

        OutputFormatter.printProblemHeader(38, "problem038_sortEmployeesBySalary");

        List<Employee> employees = getEmployees();

        List<Employee> employeeBySalary = employees.stream().sorted(Comparator.comparingDouble(Employee::salary).reversed()).toList();

        System.out.println("Sorted employee by salary  : " + employeeBySalary);

        OutputFormatter.printFooter();


    }

    /**
     * Problem 39: sortEmployeesByAge
     */


    public void problem039_sortEmployeesByAge() {

        // GOAL: Sort employees by age descending

        OutputFormatter.printProblemHeader(39, "problem039_sortEmployeesByAge");

        List<Employee> employeeByAge = getEmployees().stream().sorted(Comparator.comparingInt(Employee::age).reversed()).toList();

        System.out.println("Sorted employee by age  : " + employeeByAge);

        OutputFormatter.printFooter();

    }

    /**
     * Problem 40: sortEmployeesByDepartment
     */


    public void problem040_sortEmployeesByDepartment() {

        // GOAL: Sort employees by age ascending
        OutputFormatter.printProblemHeader(40, "problem040_sortEmployeesByDepartment");
        List<Employee> sortEmployeeByDepartment = getEmployees().stream().sorted(Comparator.comparing(Employee::department)).toList();
        System.out.println("Sorted employee by department  : " + sortEmployeeByDepartment);
        OutputFormatter.printFooter();
    }

    /**
     * Problem 41: sortDepartmentThenSalary
     */


    public void problem041_sortDepartmentThenSalary() {

        //sortDepartmentThenSalary
        OutputFormatter.printProblemHeader(41, "problem041_sortDepartmentThenSalary");
        List<Employee> sortDepartmentThenSalary = getEmployees().stream().sorted(Comparator.comparing(Employee::department).thenComparing(Employee::salary)).toList();
        System.out.println("Sorted employee by department and then Salary  : " + sortDepartmentThenSalary);
        OutputFormatter.printFooter();
    }

    /**
     * Problem 42: findYoungestEmployee
     */


    public void problem042_findYoungestEmployee() {

        // find youngest employee
        OutputFormatter.printProblemHeader(42, "problem042_findYoungestEmployee");
        Employee employee = getEmployees().stream().min(Comparator.comparingInt(Employee::age)).orElseThrow();
        System.out.println("youngest employee is   : " + employee.name());

        OutputFormatter.printFooter();
    }

    /**
     * Problem 43: findOldestEmployee
     */


    public void problem043_findOldestEmployee() {

        // find youngest employee
        OutputFormatter.printProblemHeader(43, "problem043_findOldestEmployee");
        String oldestEmployee = getEmployees().stream().max(Comparator.comparingInt(Employee::age)).orElseThrow().name();
        System.out.println("Oldest employee is   : " + oldestEmployee);

        OutputFormatter.printFooter();

    }

    /**
     * Problem 44: findTop3HighestSalaries
     */


    public void problem044_findTop3HighestSalaries() {

        //  problem044_findTop3HighestSalaries    Find top 3 highest paid employees
        OutputFormatter.printProblemHeader(44, "problem044_findTop3HighestSalaries");

        List<Employee> topThreeHighestPaidEmployee = getEmployees().stream().sorted(Comparator.comparingDouble(Employee::salary).reversed()).limit(3).toList();

        System.out.println(" Top  three highest paid employees are : " + topThreeHighestPaidEmployee);

        OutputFormatter.printFooter();

    }

    /**
     * Problem 45: findBottom3Salaries
     */


    public void problem045_findBottom3Salaries() {

        // problem045_findBottom3Salaries


        OutputFormatter.printProblemHeader(45, "problem045_findBottom3Salaries");

        List<Employee> employees = getEmployees().stream().sorted(Comparator.comparingDouble(Employee::salary)).limit(3).toList();

        System.out.println("Bottom three lowest paid employees are : " + employees);

        OutputFormatter.printFooter();


    }

    /**
     * Problem 46: findSecondHighestSalary
     */


    public void problem046_findSecondHighestSalary() {
        OutputFormatter.printProblemHeader(46, "problem046_findSecondHighestSalary");

        Employee employee = getEmployees().stream().sorted(Comparator.comparingDouble(Employee::salary).reversed()).skip(1).findFirst().orElseThrow();

        System.out.println("second highest paid employee is : " + employee.name() + " : " + employee.salary());
        OutputFormatter.printFooter();

    }

    /**
     * Problem 47: findThirdHighestSalary
     */


    public void problem047_findThirdHighestSalary() {

        OutputFormatter.printProblemHeader(47, "problem047_findThirdHighestSalary");

        Employee thirdHighestSalary = getEmployees().stream().sorted(Comparator.comparingDouble(Employee::salary).reversed()).skip(2).findFirst().orElseThrow();

        System.out.println("Third highest paid employee is : " + thirdHighestSalary.name() + " : " + thirdHighestSalary.salary());
        OutputFormatter.printFooter();
    }

    /**
     * Problem 48: findNthHighestSalary
     */


    public void problem048_findNthHighestSalary() {


        OutputFormatter.printProblemHeader(48, "problem048_findNthHighestSalary");
        int n = 4;

        Employee nthHighestHighestPaidEmployee = getEmployees().stream().sorted(Comparator.comparingDouble(Employee::salary).reversed()).skip(n - 1).findFirst().orElseThrow();

        System.out.println(" n = 4 : nth highest paid employee is : " + nthHighestHighestPaidEmployee.name() + " : " + nthHighestHighestPaidEmployee.salary());
        OutputFormatter.printFooter();
    }

    /**
     * Problem 49: countEmployeesPerDepartment
     */


    public void problem049_countEmployeesPerDepartment() {

        // count employees per each department

        OutputFormatter.printProblemHeader(49, "problem049_countEmployeesPerDepartment");
        Map<String, Long> employeePerEachDepartment = getEmployees().stream().collect(Collectors.groupingBy(Employee::department, Collectors.counting()));

        employeePerEachDepartment.forEach((key, value) -> System.out.println(key + "  :  " + value));
        OutputFormatter.printFooter();
    }

    /**
     * Problem 50: groupEmployeesByDepartment
     */


    public void problem050_groupEmployeesByDepartment() {

        OutputFormatter.printProblemHeader(50, "problem050_groupEmployeesByDepartment");
        Map<String, List<String>> groupEmployeeByDepartment = getEmployees().stream().collect(Collectors.groupingBy(Employee::department, Collectors.mapping(Employee::name, Collectors.toList())));

        groupEmployeeByDepartment.forEach((key, value) -> System.out.println(key + "  :  " + value));
        OutputFormatter.printFooter();
    }

    /**
     * Problem 51: groupEmployeesByAge
     */

    public void problem051_groupEmployeesByAge() {

        // problem051_groupEmployeesByAge
        OutputFormatter.printProblemHeader(51, "problem051_groupEmployeesByAge");

        Map<Integer, List<String>> employeeByAge = getEmployees().stream().collect(Collectors.groupingBy(Employee::age, Collectors.mapping(Employee::name, Collectors.toList())));

        employeeByAge.forEach((key, value) -> System.out.println(key + "  :  " + value));
        OutputFormatter.printFooter();
    }

    /**
     * Problem 52: groupEmployeesBySalaryRange
     */


    public void problem052_groupEmployeesBySalaryRange() {
        OutputFormatter.printProblemHeader(52, "problem052_groupEmployeesBySalaryRange");

        Map<Double, String> groupEmployeeBySalary = getEmployees().stream().collect(Collectors.groupingBy(Employee::salary, Collectors.mapping(Employee::name, Collectors.joining(" , "))));

        groupEmployeeBySalary.forEach((key, value) -> System.out.println(key + "  :  " + value));
        OutputFormatter.printFooter();

        Map<String, String> groupEmployeeBySalaryRange =
                getEmployees().stream()
                        .collect(
                                Collectors.groupingBy(
                                        employee -> {

                                            if (employee.salary() < 50000)
                                                return "LOW";

                                            if (employee.salary() <= 100000)
                                                return "MEDIUM";

                                            return "HIGH";

                                        },
                                        Collectors.mapping(
                                                Employee::name,
                                                Collectors.joining(" , ")
                                        )
                                )
                        );

        groupEmployeeBySalaryRange.forEach((key, value) -> System.out.println(key + "  :  " + value));
        OutputFormatter.printFooter();
    }

    /**
     * Problem 53: partitionBySalary
     */

    public void problem053_partitionBySalary() {

        OutputFormatter.printProblemHeader(53, "problem053_partitionBySalary");

        List<Employee> employees = getEmployees();

        Map<Boolean, List<String>> result = employees.stream().collect(Collectors.partitioningBy(emp -> emp.salary() > 50000, Collectors.mapping(Employee::name, Collectors.toList())));
        result.forEach((key, value) -> System.out.println(key + " : " + value));
        OutputFormatter.printFooter();
    }

    /**
     * Problem 54: partitionByAge
     */

    public void problem054_partitionByAge() {

        OutputFormatter.printProblemHeader(54, "problem054_partitionByAge");

        List<Employee> employees = getEmployees();

        Map<Boolean, List<String>> result = getEmployees().stream().collect(Collectors.partitioningBy(emp -> emp.age() > 30, Collectors.mapping(Employee::name, Collectors.toList())));
        result.forEach((key, value) -> System.out.println(key + " : " + value));

        OutputFormatter.printFooter();
    }

    /**
     * Problem 55: employeeNamesPerDepartment
     */


    public void problem055_employeeNamesPerDepartment() {

        OutputFormatter.printProblemHeader(55, "problem055_employeeNamesPerDepartment");

        Map<String, List<String>> result = getEmployees().stream().collect(Collectors.groupingBy(Employee::department, Collectors.mapping(Employee::name, Collectors.toList())));
        result.forEach((key, value) -> System.out.println(key + " : " + value));

        OutputFormatter.printFooter();
    }

    /**
     * Problem 56: departmentWiseSalarySum
     */

    public void problem056_departmentWiseSalarySum() {

        OutputFormatter.printProblemHeader(56, "problem056_departmentWiseSalarySum");

        Map<String, Double> result = getEmployees().stream().collect(Collectors.groupingBy(Employee::department, Collectors.summingDouble(Employee::salary)));
        result.forEach((key, value) -> System.out.println(key + " : " + value));

        OutputFormatter.printFooter();
    }

    /**
     * Problem 57: departmentWiseAverageSalary
     */


    public void problem057_departmentWiseAverageSalary() {

        OutputFormatter.printProblemHeader(57, "problem057_departmentWiseAverageSalary");
        Map<String, Double> result = getEmployees().stream().collect(Collectors.groupingBy(Employee::department, Collectors.averagingDouble(Employee::salary)));
        result.forEach((key, value) -> System.out.println(key + " : " + value));

        OutputFormatter.printFooter();
    }

    /**
     * Problem 58: departmentWiseMaxSalary
     */

    public void problem058_departmentWiseMaxSalary() {

        OutputFormatter.printProblemHeader(58, "problem058_departmentWiseMaxSalary");


        Map<String, Double> result = getEmployees().stream()
                .collect(Collectors.groupingBy(
                                Employee::department,
                                Collectors.collectingAndThen(
                                        Collectors.maxBy(
                                                Comparator.comparingDouble(Employee::salary)
                                        ),
                                        employee -> employee.map(Employee::salary).orElse(0.0)
                                )
                        )
                );

        result.forEach((key, value) -> System.out.println(key + " : " + value));

        OutputFormatter.printFooter();
    }

    /**
     * Problem 59: departmentWiseMinSalary
     */

    public void problem059_departmentWiseMinSalary() {

        OutputFormatter.printProblemHeader(59, "problem059_departmentWiseMinSalary");

        Map<String, Double> result = getEmployees().stream().collect(
                Collectors.groupingBy(
                        Employee::department,

                        Collectors.collectingAndThen(
                                Collectors.minBy(Comparator.comparingDouble(Employee::salary)),
                                employee -> employee.map(Employee::salary).orElse(0.0)
                        )
                )
        );


        result.forEach((key, value) -> System.out.println(key + " : " + value));

        OutputFormatter.printFooter();
    }

    /**
     * Problem 60: departmentHighestEmployeeCount
     */

    public void problem060_departmentHighestEmployeeCount() {

        // Find department having highest employee count
        // output ==  IT=3

        OutputFormatter.printProblemHeader(60, "problem060_departmentHighestEmployeeCount");

        List<Employee> employees = getEmployees();

        Map.Entry<String, Long> result = getEmployees().stream()
                .collect(
                        Collectors.groupingBy(
                                Employee::department,
                                Collectors.counting()
                        )
                )
                .entrySet().stream()
                .max(Comparator.comparingLong(Map.Entry::getValue)).orElse(null);

        System.out.println(result);

        OutputFormatter.printFooter();


        // tie handling logic
        Map<String, Long> employeeCountMap =
                getEmployees().stream()
                        .collect(
                                Collectors.groupingBy(
                                        Employee::department,
                                        Collectors.counting()
                                )
                        );

        Long maxCount =
                employeeCountMap.values()
                        .stream()
                        .max(Long::compareTo)
                        .orElse(0L);

        List<String> tiedDepartments =
                employeeCountMap.entrySet()
                        .stream()
                        .filter(entry ->
                                entry.getValue().equals(maxCount))
                        .map(Map.Entry::getKey)
                        .toList();

        System.out.println("Department with highest employee count : " + result);

        System.out.println("Tie Handling Departments : " + tiedDepartments);

    }

    /**
     * Problem 61: flattenNestedList
     */

    public void problem061_flattenNestedList() {

        OutputFormatter.printProblemHeader(61, "problem061_flattenNestedList");

        // EXPECTED OUTPUT
        // [1,2,3,4,5,6,7,8,9]

        List<List<Integer>> numbers = List.of(List.of(1, 2, 3), List.of(4, 5, 6), List.of(7, 8, 9));

        List<Integer> result = numbers.stream().flatMap(list -> list.stream()).toList();
        System.out.println(result);

        OutputFormatter.printFooter();
    }


    /**
     * Problem 62: flattenEmployeeSkills
     */


    public void problem062_flattenEmployeeSkills() {

        OutputFormatter.printProblemHeader(62, "problem062_flattenEmployeeSkills");

        List<String> result1 = getEmployees().stream().flatMap(employee -> employee.skills().stream()).toList();

        //Hint :  map(Employee::skills)   where     flatMap(employee -> employee.skills().stream())

        List<String> result = getEmployees().stream().map(emp -> emp.skills()).flatMap(skills -> skills.stream()).toList();

        System.out.println(result);
        OutputFormatter.printFooter();
    }

    /**
     * Problem 63: distinctSkills
     */
    public void problem063_distinctSkills() {

        OutputFormatter.printProblemHeader(63, "problem063_distinctSkills");

        List<Employee> employees = getEmployees();
        List<String> result = getEmployees().stream().flatMap(emp -> emp.skills().stream()).distinct().toList();


        System.out.println(result);
        OutputFormatter.printFooter();
    }


    /**
     * Problem 64: sortedSkills
     */
    public void problem064_sortedSkills() {

        OutputFormatter.printProblemHeader(64, "problem064_sortedSkills");

        List<Employee> employees = getEmployees();
        List<String> employeeSkills = getEmployees().stream().flatMap(list -> list.skills().stream()).distinct().sorted().toList();

        System.out.println(employeeSkills);
        OutputFormatter.printFooter();
    }

    /**
     * Problem 65: countDistinctSkills
     */
    public void problem065_countDistinctSkills() {

        OutputFormatter.printProblemHeader(65, "problem065_countDistinctSkills");

        List<Employee> employees = getEmployees();


        Long result = getEmployees().stream().flatMap(list -> list.skills().stream()).distinct().count();
        System.out.println(result);

        OutputFormatter.printFooter();
    }

    /**
     * Problem 66: skillFrequency
     */
    public void problem066_skillFrequency() {

        OutputFormatter.printProblemHeader(66, "problem066_skillFrequency");

        List<Employee> employees = getEmployees();

        Map<String, Long> result = getEmployees().stream().flatMap(list -> list.skills().stream()).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        result.forEach((key, value) -> System.out.println(key + " : " + value));
        OutputFormatter.printFooter();
    }

    /**
     * Problem 67: mostCommonSkill
     */
    public void problem067_mostCommonSkill() {

        OutputFormatter.printProblemHeader(67, "problem067_mostCommonSkill");

        List<Employee> employees = getEmployees();

        String result = getEmployees().stream().flatMap(list -> list.skills().stream()).collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream().max(Comparator.comparingLong(Map.Entry::getValue)).map(Map.Entry::getKey).orElse(null);
        System.out.println(result);

        OutputFormatter.printFooter();
    }

    /**
     * Problem 68: leastCommonSkill
     */
    public void problem068_leastCommonSkill() {

        OutputFormatter.printProblemHeader(68, "problem068_leastCommonSkill");

        List<Employee> employees = getEmployees();


        String result = getEmployees().stream().flatMap(list -> list.skills().stream()).collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet().stream().min(Comparator.comparingLong(Map.Entry::getValue)).map(Map.Entry::getKey).orElse(null);

        System.out.println(result);

        OutputFormatter.printFooter();

        Map<String, Long> skillFrequency =
                getEmployees().stream()
                        .flatMap(employee ->
                                employee.skills().stream())
                        .collect(
                                Collectors.groupingBy(
                                        Function.identity(),
                                        Collectors.counting()
                                )
                        );

        Long minFrequency =
                skillFrequency.values()
                        .stream()
                        .min(Long::compareTo)
                        .orElse(0L);

        List<String> tiedSkills =
                skillFrequency.entrySet()
                        .stream()
                        .filter(entry ->
                                entry.getValue().equals(minFrequency))
                        .map(Map.Entry::getKey)
                        .toList();

        System.out.println("Least Common Skill : " + result);

        System.out.println("Tie Handling Skills : " + tiedSkills);
    }


    /**
     * Problem 69: employeesHavingJavaSkill
     */
    public void problem069_employeesHavingJavaSkill() {

        OutputFormatter.printProblemHeader(69, "problem069_employeesHavingJavaSkill");

        List<Employee> employees = getEmployees();
        List<String> result = getEmployees().stream().filter(employee -> employee.skills().stream().anyMatch(skill -> skill.equalsIgnoreCase("java"))).map(Employee::name).toList();

        System.out.println(result);
        OutputFormatter.printFooter();
    }

    /**
     * Problem 70: employeesHavingMultipleSkills
     */
    public void problem070_employeesHavingMultipleSkills() {

        OutputFormatter.printProblemHeader(70, "problem070_employeesHavingMultipleSkills");
        List<String> result = getEmployees().stream().filter(employee -> employee.skills().stream().count() > 1).map(employee -> employee.name()).toList();
        System.out.println(result);
        OutputFormatter.printFooter();
    }
}