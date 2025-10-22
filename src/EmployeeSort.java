import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class EmployeeSort {

    //logic for sorting by salary and if salary is same then name in ascending order will determine the order

    private int id;
    private String name;
    private double salary;

    public EmployeeSort(int id,String name, double salary)
    {
        this.id=id;
        this.name=name;
        this.salary=salary;
    }

    public int getId(){
        return id;
    }

    public String getName()
    {
        return name;
    }

    public double getSalary()
    {
        return salary;
    }

    @Override
    public String toString()
    {
        return id + " "+ name+ " "+ salary;
    }

    public static void main(String[] args) {

        List<EmployeeSort> employees= Arrays.asList(
              new EmployeeSort(101, "Khushi", 50000), new EmployeeSort(102, "Pankhudi", 30000),
                new EmployeeSort(103, "Riya", 50000), new EmployeeSort(104, "Shriti",10000),
                new EmployeeSort(105, "Tripti",30000)
        );

        List<EmployeeSort> sorted= employees.stream().sorted(Comparator.comparing(EmployeeSort::getSalary).reversed().thenComparing(EmployeeSort::getName)).collect(Collectors.toList());
        System.out.println(sorted);
    }
}
