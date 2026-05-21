package task3;

import com.github.javafaker.Faker;
import task1.User;

import java.util.*;
import java.util.stream.Collectors;

public class Task3 {
    static void main(String[] args) {
//Har bitta positiondagi eng yosh va qari ishchilar
//        List<Employee> employees = getEmployees();
//        Map<String, List<Employee>> collect = employees.stream().sorted(Comparator.comparing(Employee::getAge)).collect(Collectors.groupingBy(Employee::getJob));
//        collect.forEach((a,list)->{
//            System.out.println("=====================================");
//            System.out.println("Position : "+a);
//            System.out.println("=====================================");
//            System.out.println("Eng yosh ishchi: "+list.getFirst());
//            System.out.println("Eng qari ishchi: "+list.getLast());
//        });

//        //Oylik kamayish tartibida sortlash (department bo'yicha)
//        List<Employee> employee = getEmployees();
//        Map<String, List<Employee>> collects = employee.stream().sorted(Comparator.comparing(Employee::getOylik, Comparator.reverseOrder())).collect(Collectors.groupingBy(Employee::getJob));
//        collects.forEach((a, list) -> {
//            System.out.println("=====================================");
//            System.out.println("Position : " + a);
//            System.out.println("=====================================");
//            list.forEach(System.out::println);
//        });


        //Yoshi 40 dan oshganlar orasida eng kkop oylik oladiganlar


        List<Employee> employee = getEmployees();
        employee.stream()
                .filter((emp)->{ return emp.getAge()>40;})
                .sorted(Comparator.comparing(Employee::getOylik,Comparator.reverseOrder()))
                .limit(3).forEach(System.out::println);

    }

    public static List<Employee> getEmployees() {
        Random random = new Random();
        Faker faker = new Faker();
        List<Employee> users = new ArrayList<>();

        for (int i = 0; i < 200; i++) {
            String gender;
            if (random.nextBoolean()) {
                gender = "Female";

            } else {
                gender = "Male";
            }
            Employee user = new Employee(i, faker.name().fullName(), random.nextInt(20, 50), faker.job().position(), random.nextDouble(1000, 5000), gender);
            users.add(user);
        }
        return users;
    }
}
