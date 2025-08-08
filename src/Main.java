import org.w3c.dom.ls.LSOutput;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
AddOperations a = new AddOperations();

//using class implement interface
        System.out.println(a.operate(1,2));
SubOperation s=new SubOperation();
        System.out.println(s.operate(1,2));

//using interface
MathOpr add=new MathOpr() {
    @Override
    public int operate(int a, int b) {
        return a+b;
    }
};
        System.out.println(add.operate(1,2));

        //using lamda syntax parameter->{...body...}
        MathOpr addLamda=(x,y)->x+y;
        System.out.println(addLamda.operate(2,2));
        MathOpr sub=(q,r)->q-r;
        System.out.println(sub.operate(2,7));

        //streams
        MathOpr addUsingStreams=Integer::sum;
        System.out.println(addUsingStreams.operate(2,7));


    }


}