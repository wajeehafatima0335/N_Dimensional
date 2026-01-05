package N_Dimensional;
import java.util.*;
public class Test_ND {
    public static void main(String[]args) {
        VectorND v1 = new VectorND(Arrays.asList(3.0, 6.0, 7.0));
        VectorND v2 = new VectorND(Arrays.asList(4.0, 8.0, 4.0));

        System.out.println("v1 = " + v1);
        System.out.println("v1 = " + v2);

        System.out.println("v[0]= " + v1.get(0));
        v1.set(0, 5);
        System.out.println("v1 after set" + v1);

        System.out.println("length of v1 = " + v1.length());

        VectorND v3 = v1.add(v2);
        System.out.println("v1+v2" + v3);

        VectorND v4 = v1.clone();
        System.out.println("clone of v1 = " + v4);

        System.out.println("Iterating v1: ");
        for (double val : v1) {
            System.out.println(val + " ");
        }
    }
}
