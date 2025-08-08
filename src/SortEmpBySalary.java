import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class SortEmpBySalary {
    public static void getFinalSalList(List<Emp> salList){
        List<Integer> empNames=salList.stream()
                .sorted(Comparator.comparing(Emp::getSalary))
                .map(Emp::getSalary)
                .collect(Collectors.toList());
        System.out.println(empNames);

    }
}
