package task5;

import java.util.Arrays;
import java.util.function.Function;
import java.util.function.IntPredicate;
import java.util.function.Predicate;
import java.util.stream.IntStream;

public class Task5 {

    static void main(String[] args) {


    //
    // Functional Interface -- bu faqat 1 ta abstract methodga ega bo'lgan interfacega aytiladi.
    //Masalan:
    // Predicate --boolean qaytaradi bizga ma'lim biir shartni tekshirishda yordam beradi
    // Supplier - hech qanday qiymat qabul qilmaydi lekin qiymat qaytaradi.
    //Consumer - qiymat qabul qiladi lekin hech qanday qiymat qaytarmaydi.
    //Function - boshqa qiymat qabul qilib boshqa qiymat qaytaradi  Function<String,Integer>
        // bular functional interface hisoblanadi
        //va shularga mos primitive typelari ham mavjud IntPredicate,IntConsumer..... bular kodni tezroq ishlashini ta'minlab beradi.

    //functional interfacening ichida boshqa abstract bo'lmagan methodlar ham bo'lishi mumkin.



    //Lambda expression -- bu functinal interfacega bog'liq hisoblanadi sababi bu  functional interfacedagi abstract methodning body qismini yaratishga kerak bo'ladi
    //Lambda expression orqali kodlarimiz ancha qisqaradi.
   IntPredicate predicate=
            (n)->{return n>10; };//<--lambda expression

    int[] integers={1,2,45,50,630};
        int[] array = Arrays.stream(integers).filter(predicate).toArray();
        for (int a:array){
            System.out.println(a);
        }

    }}