//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println();
        System.out.println("Task 1");
        System.out.println();
        int firstFriday = 5;

        for (int day = 1; day <= 31; day++) {

            if ((day - firstFriday) % 7 == 0 && day >= firstFriday) {
                System.out.println("Сегодня пятница, " + day + "-е число, необходимо подготовить отчёт!");
            }

        }

        System.out.println();
        System.out.println("Task 2");
        System.out.println();

        int distanceCompleted = 0;

        do {

            int distance = 42195 - distanceCompleted;
            distanceCompleted += 500;

            System.out.println("Отлично! Продолжайте бежать, осталось " + distance);

        } while (distanceCompleted <= 42195);

        System.out.println();
        System.out.println("2 VERSION, for");
        System.out.println();


        for (int distanceCompleted2 = 0; distanceCompleted2 <= 42195; distanceCompleted2 += 500) {
            int distance2 = 42195 - distanceCompleted2;
            System.out.println("Отлично, продолжайте бежать, осталось " + distance2 + " метров.");

        }


        System.out.println();
        System.out.println("Task 3");
        System.out.println();

        Scanner budget = new Scanner(System.in);
        int money = 0;
        System.out.println("Стоимость парковки на день 100 рублей.");
        System.out.print("Внесите деньги. Введите сумму: ");
        money = budget.nextInt();
        int days = 0;
        int parkingPrice = 100;

        while (money >= parkingPrice) {
            days++;
            money -= parkingPrice;
            System.out.println("Вам доступно " + days + " дней парковки.");
            if (days % 5 == 0) {
                System.out.println("Каждый 5й день парковка бесплатная!");
                days++;
                System.out.println("Вам доступно " + days + " дней парковки.");
                continue;
            }

        }
        System.out.println("Остаток средств: " + money + " рублей");
        if (money >= 0 && money <= 99) {
            System.out.println("Недостаточно средств для оплаты следующего дня");
        }

        System.out.println();
        System.out.println("2 VERSION, for");
        System.out.println();

        Scanner cash = new Scanner(System.in);
        int money2 = 0;
        System.out.println("Стоимость одного дня парковки 100 рублей.");
        System.out.print("Внесите деньги. Введите сумму: ");
        money2 = cash.nextInt();
        int parkingPrice2 = 100;

        for (int days2 = 0; money2 >= parkingPrice2; money2 -= parkingPrice2) {
            days2++;
            System.out.println("Вам доступно " + days2 + " дней парковки.");
            if (days2 % 5 == 0) {
                System.out.println("Каждый 5й день парковка бесплатная!");
                days2++;
                System.out.println("Вам доступно " + days2 + " дней парковки.");
                continue;
            }


        }
        System.out.println("Остаток средств: " + money2 + " рублей");
        if (money2 >= 0 && money2 <= 99) {
            System.out.println("Недостаточно средств для оплаты следующего дня");
        }

        System.out.println();
        System.out.println("Task 4");
        System.out.println();
        int month = 0;
        double total = 0;

        while (true) {
            month++;
            total += 15000;

            if (month % 6 == 0) {
                total += total * 0.07;
            }

            System.out.println("Месяц " + month + ": " + String.format("%.2f", total) + " ₽");

            if (total >= 12000000) {
                break;
            }
        }

        System.out.println();
        System.out.println("Task 5");
        System.out.println();

        int charge = 20;
        int minute = 0;
        int overheats = 0;
        while (charge <= 100 && overheats <= 3) {


            if (minute % 10 == 0) {
                overheats++;
                minute += 2;
                continue;
            }
            minute++;
            charge += 2;
            if (overheats == 3) {
                System.out.println("Время зарядки составило " + minute + " минут.");
                break;

            }
        }


    }
}