import java.time.LocalDate;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    //Задача 1
    public  static void leapYear(int year){
        if((year % 4 == 0 && year % 100 != 0) || year % 400 == 0){
            System.out.println(year + " год является високосным");
        }
        else {
            System.out.println(year + " год не является високосным");
        }
    }

    //Задача 2
    public static void applicationVersion (int clientOs, int clientDeviceYear){
        int currentYear = LocalDate.now().getYear();
        if(clientOs == 0 && clientDeviceYear < currentYear){
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        }
        else if (clientOs == 1 && clientDeviceYear < currentYear) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        }
        else if (clientOs == 0 && clientDeviceYear == currentYear) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        }
        else if (clientOs == 1 && clientDeviceYear == currentYear){
            System.out.println("Установите версию приложения для Android по ссылке");
        }
    }

    //Задача 3
    public static void calculationDaysDelivery (int deliveryDistance){
        int deliveryDays = 0;
        if(deliveryDistance > 100){
            System.out.println("Доставки нет!");
        }
        else if (deliveryDistance <= 20){
            deliveryDays += 1;
            System.out.println("Потребуется дней: " + deliveryDays);
        }
        else if (deliveryDistance > 20 && deliveryDistance <= 60) {
            deliveryDays += 2;
            System.out.println("Потребуется дней: " + deliveryDays);
        }
        else {
            deliveryDays += 3;
            System.out.println("Потребуется дней: " + deliveryDays);
        }
    }
    public static void main(String[] args) {
        //Задача 1
        System.out.println("\nЗадача 1");
        leapYear(2020);


        //Задача 2
        System.out.println("\nЗадача 2");
        applicationVersion(0, 2025);



        //Задача 3
        System.out.println("\nЗадача 3");
        calculationDaysDelivery(95);
    }
}