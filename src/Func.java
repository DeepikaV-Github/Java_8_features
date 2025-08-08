import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Func {
    public void filterevenNum(List<Integer> list){
    List<Integer> eveNum=list.stream()
            .filter(n->n%2==0)
            .collect(Collectors.toList());
    System.out.println(eveNum);
    }
}
