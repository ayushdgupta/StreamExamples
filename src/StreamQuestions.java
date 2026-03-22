import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamQuestions {

    public static void practiceStream(){

        List<Integer> numberList1 = createList(new int[]{2 ,4 ,1 ,55 ,34 ,12 ,5 ,2 ,8 ,22 ,13 , 12});

        // need to count and extract the numbers starting with one and with distinct numbers
        System.out.println("Count of members starts with 1 is "+numberList1.stream()
                .filter(n -> isStartsWithNumber(n, 1)).count());
        System.out.println("Members starts with 1 are "+numberList1.stream()
                .filter(n -> isStartsWithNumber(n, 1)).toList());
        System.out.println("Members starts with 1 are "+numberList1.stream()
                .filter(n -> isStartsWithNumber(n, 1)).distinct().toList());

        // using string logic
        System.out.println("with string logic is "+numberList1.stream()
                .map(String::valueOf).filter(n -> n.startsWith("1")).toList());

        // min and max values in list
        System.out.println("Max value is "+numberList1.stream().max(Comparator.naturalOrder()).get());
        System.out.println("Min value is "+numberList1.stream().min(Comparator.naturalOrder()).get());

        List<Employee> employeeList1 = createEmpList();

        // find the employee with the longest name
        System.out.println("Employee with longest name "+employeeList1.stream()
                .max(Comparator.comparing(Employee::getName, Comparator.comparingInt(String::length))).get());

        // combine the employees by their department
        // M1-> by using groupingBy
        System.out.println("Combined result of employee by their department");
        System.out.println("Using groupingBy "+employeeList1.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment)));

        // M2-> by using toMap
        System.out.println("Using toMap "+employeeList1.stream()
                .collect(Collectors.toMap(Employee::getDepartment, x -> {
                    List<Employee> employeeList = new ArrayList<>();
                    employeeList.add(x);
                    return employeeList;
                }, (existingEmp, newEmp) -> {
                    existingEmp.addAll(newEmp);
                    return existingEmp;
                })));

        // do the counts of employees department wise
        System.out.println("department wise counting "+employeeList1.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting())));

        // collect the names of employees department wise
        System.out.println("department wise names "+employeeList1.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.mapping(Employee::getName, Collectors.toList()))));

        // count the words occurrences in a string
        String s = "this is a test this is only for test";
        System.out.println("Words with counting "+Arrays.stream(s.split(" "))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting())));

        System.out.println("Words with counting using toMap"+Arrays.stream(s.split(" "))
                .collect(Collectors.toMap(k -> k, v -> 1, Integer::sum)));

        // all above groupingBy problems can be solved using toMap so when to use groupingBy or when to use
        // toMap, generally if we have the requirement of comparison with older existing value then go for toMap
        // because in groupingBy we don't have any control over existing value but in toMap we do have using
        // mapper function
        // e.g. suppose if I want the longest name (length wise) in each department
        System.out.println("Longest name in department wise "+employeeList1.stream()
                .collect(
                        Collectors.toMap(Employee::getDepartment, Employee::getName,
                                (oldValue, newValue) -> oldValue.length() > newValue.length() ? oldValue : newValue)
                )
        );

        // Merging of two lists w/o duplicates
        // M1-> using Stream.concat()
        List<Integer> numberList2 = createList(new int[]{2,4,1,5,32,12,22,45,65,22,3,4,0});
        List<Integer> numberList3 = createList(new int[]{12,13,1,2,44,32,7,56,43,86,27});
        System.out.println("merging of two list w/o duplicates "+
                Stream.concat(numberList2.stream(), numberList3.stream()).distinct().sorted().toList());

        // M2-> using Stream.of()
        System.out.println("merging of two list w/o duplicates "+
                Stream.of(numberList2, numberList3).flatMap(List::stream).sorted().distinct().toList());

        // sum of even no in a list
        System.out.println("sum of even numbers is "+numberList1.stream()
                .filter(StreamQuestions::isEven).mapToInt(x -> x).sum());

        System.out.println("sum of even numbers is "+numberList1.stream()
                .filter(StreamQuestions::isEven).reduce(0, Integer::sum));

        // counting total length
        List<String> words = Arrays.asList("Our", "Mathematical", "Universe");
        int totalLength = words.stream().reduce(
                0, // identity: initial total length is 0 (type U is Integer)
                (sum, word) -> {
                    System.out.println("sum "+sum);
                    return sum + word.length();
                }, // accumulator: adds word length to sum (T is String, U is Integer)
                (a, b) -> {
                    System.out.println("calling sum "+a+b);
                    try {
                        Thread.sleep(10000);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    return a+b;
                } // combiner: merges partial sums in parallel processing
        );

        System.out.println(totalLength); // Output: 27

        // reversing a string
        String s1 = "Ayush is a good boy";

        int length = s1.length();
        String reduce = IntStream.range(0, length)
                .mapToObj(i -> s1.charAt(length - i - 1))
                .map(String::valueOf)
                .reduce("", (a, b) -> a + b);

        System.out.println("Reverse "+reduce);
        
        // count consonants and vowels in a string
        String vowels = "aeiou";
        Map<Boolean, Set<String>> vowelsMap = Arrays.stream(s1.split(""))
                .filter(ss -> !ss.isBlank())            // remove empty space
                .collect(Collectors.partitioningBy(c -> vowels.contains(c.toLowerCase()), Collectors.toSet())); // used set here to collect
                                                                                                                // distinct elements
        System.out.println("vowels map "+vowelsMap);

        Map<Boolean, Long> collect = Arrays.stream(s1.split(""))
                .filter(ss -> !ss.isBlank())
                .collect(Collectors.groupingBy(c -> vowels.contains(c.toLowerCase()), Collectors.counting()));
        System.out.println("counting "+collect);

        // 2nd highest salary of employee department wise
        List<Employee> empList = createEmpList();
        Map<String, Object> secondHighestSalaryMap = empList.stream()
                .collect(
                        Collectors.groupingBy(Employee::getDepartment,
                                Collectors.collectingAndThen(Collectors.toList(),
                                        employees -> employees.stream()
                                                .sorted(Comparator.comparing(Employee::getSalary, Comparator.reverseOrder()))
                                                .map(Employee::getSalary)
                                        .skip(1)
                                        .findFirst().orElse(0L)))
                );

        System.out.println("second highest salary map "+secondHighestSalaryMap);

    }

    private static boolean isEven(Integer integer) {
        return integer % 2 == 0;
    }

    private static List<Employee> createEmpList() {
        List<Employee> employeeList =new ArrayList<>();
        employeeList.add(new Employee("Ayush Gupta", "IT", 100000L, 123L));
        employeeList.add(new Employee("Animesh Agarwal", "ASSET", 200000L, 223L));
        employeeList.add(new Employee("Ankur raheja", "IT", 120000L, 111L));
        employeeList.add(new Employee("Rohit bajaj", "SERVICES", 50000L, 113L));
        employeeList.add(new Employee("Sanaya mehra", "HR", 5000L, 34L));
        return employeeList;
    }

    private static boolean isStartsWithNumber(int number, int value) {
        while (number >= 10){
            number = number / 10;
        }
        return number == value;
    }

    private static List<Integer> createList(int[] ints) {
        return Arrays.stream(ints).boxed().collect(Collectors.toList());
    }
}
