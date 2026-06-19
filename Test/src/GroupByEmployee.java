import java.util.*;
import java.util.stream.Collectors;

public class GroupByEmployee {
    public static void main(String[] args) {
        List<Employee> employeeList = Arrays.asList(
                new Employee("John", "IT", 5000L),
                new Employee("Lucy", "IT", 4500L),
                new Employee("Jack", "HR", 3500L),
                new Employee("Matt", "HR", 4000L),
                new Employee("Raja", "ADMIN", 4200L),
                new Employee("Rakesh", "ADMIN", 4800L)
        );

        Map<String, Optional<Employee>> maxSalaryOfEachDept = employeeList.stream()
                .collect(Collectors.groupingBy(Employee::getDept, Collectors.maxBy(Comparator.comparing(Employee::getSal))));
        System.out.println("MAX SALARY OF EACH DEPT: "+maxSalaryOfEachDept);

        Map<String, Long> sumSalOfEachDept = employeeList.stream()
                .collect(Collectors.groupingBy(Employee::getDept, Collectors.summingLong(Employee::getSal)));
        System.out.println("TOTAL SALARY OF EACH DEPT: "+sumSalOfEachDept);

        List<Employee> salaryGreaterThan4000 = employeeList.stream()
                .filter(employee -> employee.getSal() >= 4000)
                .toList();
        System.out.println("EMPLOYEES WITH SALARY GREATER THAN 4000: "+salaryGreaterThan4000);

        List<String> sortedEmpNames = employeeList.stream()
                .sorted(Comparator.comparing(Employee::getEmpName))
                .map(Employee::getEmpName)
                .toList();
        System.out.println("SORTED EMPLOYEE NAMES: "+sortedEmpNames);

        Employee employee = employeeList.stream()
                .sorted(Comparator.comparing(Employee::getSal).reversed())
                .skip(1)
                .findFirst()
                .orElse(null);
        System.out.println("SECOND HIGHEST SALARY:  "+employee.getSal());
    }
}
