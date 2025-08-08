import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FunctionalInterfaceDemo {
    public static void main(String[] args) {
        NamePrinter printer=(name)-> System.out.println(name);
        printer.printerName("Deepika");

        Consumer<String> printerr=(s)->System.out.println(s);
        printerr.accept("Consumer is here......");

        Consumer<Integer[]> arr=(i)->{
            int sum=0;
            for(int j=0;j<i.length;j++) {
                sum += i[j];
            }
            System.out.println("Sum of all elements: "+sum);
        };
        arr.accept(new Integer[]{1,2,3});

      Predicate<Integer> isOdd=(i)->(i%2)!=0;
        System.out.println(isOdd.test(7));
        System.out.println(isOdd.test(2));

        Function<Integer,String> concatInt=(n)->"Number - "+n;
        System.out.println(concatInt.apply(120));

        Function<Integer,Integer> power=(n)->n*n;
        System.out.println(power.apply(120));

        Supplier<Integer> getmax=()->Math.max(5,7);
        Supplier<Double> getRandomShortcut=Math::random;
        System.out.println(getRandomShortcut.get());
        System.out.println(getmax.get());

        Supplier<Double> getRandom = ()->Math.random();
        System.out.println(getRandom.get());

        //streams API
        List<String> names= List.of("Ea","Eb","A","C","","D","F","G","H");
        names.stream()
                .filter((s)->!s.isEmpty())
                .sorted()
                .map((s)->s.toUpperCase())
                .forEach(e-> System.out.println(e));

        long count=names.stream().filter(s->s.startsWith("E")).count();
        System.out.println("Count " +count);

        //filter even numbers from the list
        List<Integer> l=List.of(1,2,3,4,5,6);
        Func func=new Func();
        func.filterevenNum(l);

        //names of developers from the list of employees
        Emp emp1=new Emp("Deep","Developer",2000);
        Emp emp2=new Emp("Akash","Developer",30000);
        Emp emp3=new Emp("Deep","Manager",100);

        ArrayList<Emp> employees= new ArrayList<>(List.of(emp1,emp2,emp3));
        Emp.getDev(employees);


        List<String> words=List.of("Apple","Banana","Orange","Ant","Animal");
        WordsWithA.getWords(words);

        List<Integer> nums=List.of(1,8,2,3,2,4,5,6,4,5,5);
        RemoveDupliacates.getListwithoutDuplicates(nums);

        SortEmpBySalary.getFinalSalList(employees);





    }
}
