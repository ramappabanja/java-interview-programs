public class Employee {

    private String empName;
    private String dept;
    private Long sal;

    public Employee(String empName, String dept, Long sal) {
        this.empName = empName;
        this.dept = dept;
        this.sal = sal;
    }

    public String getEmpName() {
        return empName;
    }

    public String getDept() {
        return dept;
    }

    public Long getSal() {
        return sal;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "empName='" + empName + '\'' +
                ", dept='" + dept + '\'' +
                ", sal=" + sal +
                '}';
    }
}
