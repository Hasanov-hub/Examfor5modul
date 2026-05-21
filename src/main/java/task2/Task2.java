package task2;

import com.github.javafaker.Faker;

import java.util.ArrayList;
import java.util.List;

public class Task2 {
    static void main(String[] args) {
     //Lambda
        StringToInt<String,Integer> stringToInt=(a)->{
             return Integer.parseInt(a);
        };

        //Method referance
        StringToInt<String,Integer> stringToInteger= Integer::parseInt;

        String s="123";

            System.out.println("String holati: "+s);
            Integer test = stringToInt.test(s);
            System.out.println("Integer holati: "+s);
            System.out.println(test);

        System.out.println("String holati: "+s);
        Integer test1 = stringToInteger.test(s);
        System.out.println("Integer holati: "+s);
        System.out.println(test1);

    }

    public static List<String> getString(){
        List<String> strings =new ArrayList<>();
        Faker faker=new Faker();
        for (int i = 0; i < 50; i++) {
            String s = faker.name().firstName();
            strings.add(s);
        }
        return strings;
    }
}
