package task1;

import com.github.javafaker.Faker;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

public class Task1 {


    static void main(String[] args) {
        List<User> users = getUsers();

        FunctinalInterface<Integer> functinalInterface=(age)->{
            return age>30;};

int count=0;
      for (User user:users ){
          if(functinalInterface.test(user.getAge())){
              count++;
              System.out.println("==================");
              System.out.println(user);
              System.out.println("==================");

          }
          System.out.println("Foydalanuvchilar soni: "+count);
      }

    }
    public static List<User> getUsers(){
        Random random=new Random();
        Faker faker=new Faker();
List<User> users=new ArrayList<>();
        for (int i = 0; i <200 ; i++) {
           User user=new User(faker.name().fullName(), random.nextInt(20,50),faker.job().position(),random.nextDouble(1000,5000) );
           users.add(user);
        }
        return users;
    }
}
