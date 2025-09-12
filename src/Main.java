import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//11.138. В массиве хранится информация о среднедневной температуре за каждый
//день июля. Определить даты двух самых теплых дней.
/*

        int[] arr = new int[31];
        int maxDate1 = 0;
        int maxDate2 = 0;
        int maxValue1 = 0;
        int maxValue2 = 0;

        Random random = new Random();
        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(5, 30);
            if (arr[i] > maxValue1) {
                maxValue2 = maxValue1;
                maxDate2 = maxDate1;
                maxValue1 = arr[i];
                maxDate1 = i + 1;
            } else if (arr[i] > maxValue2) {
                maxValue2 = arr[i];
                maxDate2 = i + 1;
            }
            System.out.print(i + 1 + " июля - ");
            System.out.println(arr[i] + " градусов");

        }
        System.out.println();
        System.out.println("самый теплый день был " + (maxDate1) + " июля и " + (maxDate2) + " июля");

*/


//        11.139. В массиве хранится информация о количестве людей, живущих на каждом
//        из 15 этажей дома (на первом этаже — в первом элементе массива, на втором — во втором и т. д.).
//        Определить два этажа, на которых проживает меньше всего людей.
/*
        Scanner sc = new Scanner(System.in);
        int minValue1 = Integer.MAX_VALUE;
        int minValue2 = Integer.MAX_VALUE;
        int minFloor1 = 0;
        int minFloor2 = 0;
        int arr[] = new int[15];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
            if (arr[i] < minValue1) {
                minValue2 = minValue1;
                minFloor2 = minFloor1;
                minValue1 = arr[i];
                minFloor1 = i + 1;
            } else if (arr[i] < minValue2 && arr[i] != minValue1) {
                minValue2 = arr[i];
                minFloor2 = i + 1;
            }
        }
        System.out.println("Меньше всего людей живет на " + minFloor1 + " и на " + minFloor2 + " этажах");

*/


//11.125. Дан массив вещественных чисел. Выяснить:

/*
        double[] numbers = new double[10];
        double maxValue = Double.MIN_VALUE;
        double minValue = Double.MAX_VALUE;
        Random random = new Random();
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(-10, 30);
            System.out.print(numbers[i] + " ");
            if (numbers[i] > maxValue)
                maxValue = numbers[i];
            if (numbers[i] < minValue)
                minValue = numbers[i];

        }
        System.out.println();
        System.out.println("Минимальный элемент = " + minValue);
        System.out.println("Максимальный элемент = " + maxValue);
//а) верно ли, что максимальный элемент превышает минимальный не более чем на 25
        String answerA = (maxValue - minValue <= 25) ? "Верно" : "Неверно";
        System.out.println(answerA);
//б) верно ли, что минимальный элемент меньше максимального более чем в 2 раза.
        String answerB = (Math.abs(maxValue / minValue) > 2) ? "Верно" : "Неверно";
        System.out.println(answerB);
*/

        //11.124. Дан массив. Найти номера всех элементов:
        //а) с минимальным значением;
        //б) с максимальным значением.
/*
        int[] arr = new int[15];
        int minValue1 = 30;
        int minIndex = 0;
        String allMinIndex = "";
        int maxValue1 = 0;
        int maxIndex = 0;
        String allMaxIndex = "";
        Random random = new Random();

        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(1, 10);
            System.out.print(arr[i] + " ");
            if (arr[i] < minValue1) {
                minValue1 = arr[i];
                minIndex = i;
            }
            if (arr[i] > maxValue1) {
                maxValue1 = arr[i];
                maxIndex = i;
            }
        }
        for (int j = minIndex; j < arr.length; j++) {
            if (arr[minIndex] == arr[j]) {
                allMinIndex += " " + j;
            }
        }
        for (int k = maxIndex; k < arr.length; k++) {
            if (arr[maxIndex] == arr[k]) {
                allMaxIndex += " " + k;
            }
        }
        System.out.println();
        System.out.println("Индексы минимальных элементов: " + allMinIndex);
        System.out.println("Индексы максимальных элементов: " + allMaxIndex);
*/

//11.71. В массиве записаны оценки ученика по 10 предметам. Определить общее количество четверок и пятерок.
  /*      int[] arr = new int[10];
        int sum4 = 0;
        int sum5 = 0;
        Random random = new Random();
        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(2, 6);
            System.out.print(arr[i] + " ");
            if (arr[i] == 4) {
                sum4 += 1;
            }
            if (arr[i] == 5) {
                sum5 += 1;
            }
        }
        System.out.println();
        System.out.println("Количество четверок = " + sum4);
        System.out.println("Количество пятерок = " + sum5);
*/
//11.72. Определить количество положительных и количество отрицательных элементов массива.
      /*  int[] arr = new int[15];
        Random random = new Random();
        int sumPozitiveNumbers = 0;
        int sumNegativeNumbers = 0;
        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(-15, 15);
            System.out.print(arr[i] + " ");
            if (arr[i] > 0) {
                sumPozitiveNumbers++;
            } else
                sumNegativeNumbers++;
        }
        System.out.println();
        System.out.println("Положительных чисел = " + sumPozitiveNumbers);
        System.out.println("Отрицательных чисел = " + sumNegativeNumbers);*/


    //    11.76. Найти число пар соседних элементов массива, являющихся четными числами.
       /* int[] arr = new int[10];
        Random random = new Random();
        int result = 0;

        for (int i = 0; i < arr.length; i++) {
            arr[i] = random.nextInt(1, 10);
            System.out.print(arr[i] + " ");
        }
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] % 2 == 0 && arr[i - 1] % 2 == 0) {
                result++;
            }
        }
        System.out.println();
        System.out.println("Число пар четных соседних элементов = " + result);*/

 //       11.77. Найти число пар соседних элементов массива, оканчивающихся нулем.

  /*      int[] arr = {12, 23, 20, 30, 40, 60, 14, 100, 90};
        int result = 0;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] % 10 == 0 && arr[i - 1] % 10 == 0) {
                result++;
            }
        }
        System.out.println();
        System.out.println("Число пар  соседних элементов оканчивающихся нулем = " + result);
*/

        //Известны данные о количестве осадков, выпавших за каждый день марта.
        //Верно ли, что осадков не было 10 дней в месяц?
  /*      int[] arr = new int[30];
        Random ran = new Random();
        int noOsadki = 0;

        for (int i = 0; i < arr.length; i++) {
            arr[i] = ran.nextInt(-10, 30);
            System.out.print(arr[i] + " ");
            if (arr[i] <= 0) {
                noOsadki++;
            }
        }
        System.out.println();
        System.out.println("Дней без осадков = " + noOsadki);
        System.out.println(noOsadki == 10 ? "Yes" : "No");
        */
        //Найти среднее арифметическое элементов массива, больших числа 10.
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        int[]arr = new int [n];
        Random random = new Random();
        int result =0;
        for (int i=0; i< arr.length; i++) {
            arr[i]= random.nextInt();
        }
    }

}