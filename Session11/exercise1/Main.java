package Session11.exercise1;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);

        System.out.println("Các số chẵn trong danh sách: ");
        numbers.forEach(num -> {
            if (num%2 == 0) System.out.println(num);
        });

        System.out.print("Tổng của tất cả các số trong danh sách: ");
        int sumArr = numbers.stream().reduce(0,(sum,num)->sum+num);
        System.out.println(sumArr);


//        numbers.stream().filter(num -> num%2==0).forEach(System.out::println);
//        numbers.forEach(new Consumer<Integer>() {
//            @Override
//            public void accept(Integer integer) {
//                if (integer%2 == 0) {
//                    System.out.println(integer);
//                }
//            }
//        });

    }
}
