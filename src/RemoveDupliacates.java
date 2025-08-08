import java.util.List;
import java.util.stream.Collectors;

public class RemoveDupliacates {
    public static void getListwithoutDuplicates(List<Integer> nums){
        List<Integer> finalList= nums.stream()
                .distinct()
                .sorted()
                .collect(Collectors.toList());

        System.out.println(finalList);
    }
}
