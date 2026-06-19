import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class TestMain {
    public static void main(String[] args){
        System.out.println("Hello");

        Supplier<String> supp = () -> "Hello";
        Consumer consumer =str-> System.out.println(str);

//        depe wise manager and employee
//        List<Emp> list = List.of(new Emp);
//        Map<String, Optional<Emp>> stringOptionalMap = list.stream()
//                .collect(Collectors.groupingBy(Emp::getManagerId, Collectors.maxBy(Comparator.comparing(Emp::getSal))));
//
//        System.out.println("stringOptionalMap:::"+stringOptionalMap);

    }

}

//select * from
//
//input:
//id  name    sal     dept    mamnagerId
//1   abc     400      HR     0
//2   mno     300     IT      1
//3   xyz     200     IT      1
//4   xxx     200     SUP     1
//5   sadf    100     Sup     1
//
//
//out:
//IT 1 abc 2 mno 300
//SUP 1 abc 4 xxx 200
//
//select dept, managerid, name, id, max(sal) from Emp groupBy dept
//        select managerId from emp where groupBy dept;



class Emp{
    Integer id;
    String name;
    long sal;
    String deptName;
    Integer managerId;

    public Emp(Integer id, String name, long sal, String deptName, Integer managerId) {
        this.id = id;
        this.name = name;
        this.sal = sal;
        this.deptName = deptName;
        this.managerId = managerId;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public long getSal() {
        return sal;
    }

    public String getDeptName() {
        return deptName;
    }

    public Integer getManagerId() {
        return managerId;
    }
}
