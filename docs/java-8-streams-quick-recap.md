# Java 8 Streams Interview Quick Recap

Short answers and copy-ready patterns for last-minute revision. The snippets use Java 8 APIs; this repository currently targets Java 17 and uses records/`Stream.toList()`, which are not available in Java 8.

## Input setup

```java
List<Integer> numbers = Arrays.asList(4, 1, 2, 4, 3, 5);
List<String> words = Arrays.asList("java", "streams", "java", "api");

class Employee {
    private final int id;
    private final String name, department;
    private final int age;
    private final double salary;
    Employee(int id, String name, String department, int age, double salary) {
        this.id = id; this.name = name; this.department = department;
        this.age = age; this.salary = salary;
    }
    int getId() { return id; }
    String getName() { return name; }
    String getDepartment() { return department; }
    int getAge() { return age; }
    double getSalary() { return salary; }
}

List<Employee> employees = Arrays.asList(
    new Employee(1, "Ava", "IT", 28, 90000),
    new Employee(2, "Ben", "HR", 35, 70000),
    new Employee(3, "Cal", "IT", 31, 110000)
);
List<List<String>> employeeSkills = Arrays.asList(
    Arrays.asList("Java", "SQL"), Arrays.asList("Java", "AWS"), Arrays.asList("SQL", "Docker")
);
```

Required imports for these examples: `java.util.*`, `java.util.stream.*`, and `java.util.function.*`.

## Common interview questions — one-line answers

| Question | One-line answer |
|---|---|
| What is a Stream? | A pipeline that processes elements from a source declaratively without storing data itself. |
| Collection vs Stream? | A collection stores data; a stream describes a one-time computation over data. |
| Intermediate vs terminal operation? | Intermediate operations return a lazy stream; a terminal operation runs the pipeline and produces a result/side effect. |
| Are streams lazy? | Yes; intermediate stages run only when a terminal operation is invoked. |
| Can a stream be reused? | No; a stream is consumed after a terminal operation, so create a new stream from its source. |
| `map` vs `flatMap`? | `map` transforms each element; `flatMap` transforms and flattens nested results into one stream. |
| `filter`? | Keeps only elements for which its predicate returns true. |
| `distinct`? | Removes duplicates using `equals`/`hashCode` while preserving encounter order for ordered streams. |
| `sorted`? | Sorts naturally or by a comparator; it is a stateful intermediate operation. |
| `findFirst` vs `findAny`? | `findFirst` respects encounter order; `findAny` may return any match, especially in parallel. |
| `anyMatch`, `allMatch`, `noneMatch`? | They test whether any, all, or no elements satisfy a predicate and short-circuit when possible. |
| What do match operations return on an empty stream? | `anyMatch` is false; `allMatch` and `noneMatch` are true (vacuous truth). |
| Why does `findFirst` return `Optional`? | The stream may be empty, so `Optional` represents a possibly absent result safely. |
| `reduce` vs `collect`? | `reduce` combines values into one result; `collect` accumulates elements into a mutable/container result. |
| `groupingBy` vs `partitioningBy`? | `groupingBy` groups by arbitrary keys; `partitioningBy` splits into predicate-based true/false groups. |
| Why use `mapToInt`/`mapToDouble`? | Primitive streams avoid boxing and provide operations such as `sum`, `average`, and primitive statistics. |
| What is a short-circuit operation? | An operation such as `limit`, `findFirst`, or `anyMatch` that can stop processing before all elements are visited. |
| Is `peek` for business logic? | No; use it mainly for debugging because its execution depends on pipeline evaluation. |
| When use parallel streams? | Only when work is independent, sufficiently large, and measured; shared mutable state and blocking work can hurt correctness/performance. |
| What is a common `toMap` pitfall? | Duplicate keys throw unless a merge function is provided. |

## Coding patterns to memorize

```java
// Filter, transform, sort, collect (use collect(toList()) for Java 8)
List<Integer> squares = numbers.stream().filter(n -> n % 2 == 0)
    .map(n -> n * n).sorted().collect(Collectors.toList());

// Sum / average / maximum
int sum = numbers.stream().mapToInt(Integer::intValue).sum();
double average = numbers.stream().mapToInt(Integer::intValue).average().orElse(0.0);
Optional<Integer> max = numbers.stream().max(Integer::compareTo);

// Frequency and duplicates
Map<String, Long> counts = words.stream()
    .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
List<String> duplicates = counts.entrySet().stream().filter(e -> e.getValue() > 1)
    .map(Map.Entry::getKey).collect(Collectors.toList());

// Group employees and aggregate a field
Map<String, List<String>> namesByDepartment = employees.stream().collect(
    Collectors.groupingBy(Employee::getDepartment,
        Collectors.mapping(Employee::getName, Collectors.toList())));
Map<String, Double> salaryByDepartment = employees.stream().collect(
    Collectors.groupingBy(Employee::getDepartment, Collectors.summingDouble(Employee::getSalary)));

// Flatten nested values; then deduplicate
List<String> skills = employeeSkills.stream().flatMap(Collection::stream)
    .distinct().collect(Collectors.toList());

// Top two distinct salaries (employees can share a salary)
List<Double> topTwoSalaries = employees.stream().map(Employee::getSalary)
    .distinct().sorted(Comparator.reverseOrder()).limit(2).collect(Collectors.toList());

// Build a map safely when keys can repeat (keep the first value)
Map<Integer, Employee> byId = employees.stream().collect(Collectors.toMap(
    Employee::getId, Function.identity(), (first, duplicate) -> first));
```

**Interview checklist:** explain the source → intermediate operations → terminal operation; mention empty-input/`Optional` handling; use `Collectors.toList()` for Java 8; avoid mutating shared state inside a stream.
