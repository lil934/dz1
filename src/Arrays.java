import java.util.Random;

public class Arrays {
    public static void main(String[] args) {
      //1) Найти максимум, минимум в двумерном массиве
 /*       int[][] matrice = {{24, 4, 65}, {17, 29, 11}, {23, 32, 43}};
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < matrice.length; i++) {
            for (int j = 0; j < matrice[i].length; j++) {
                if (matrice[i][j] > max)
                    max = matrice[i][j];
                if (matrice[i][j] < min)
                    min = matrice[i][j];
            }
        }
        System.out.println("Мнимальное значение = " + min + " Максимальное значение = " + max);
        */

//2) Перевернуть массив (строки становятся столбцами)
//
//Вход:
//1 2 3
//4 5 6
//7 8 9
//
//Выход:
//1 4 7
//2 5 8
//3 6 9
 /*       int arr[][] = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int arr1[][] = new int[3][3];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr1[i][j] = arr[j][i];
                System.out.print(arr1[i][j] + " ");
            }
            System.out.println();
        }
        */


//3) Сумма по главной и побочной диагонали
//главная диагональ (от arr[0][0] до arr[n-1][n-1])
//побочная диагональ (от arr[0][n-1] до arr[n-1][0]).
        int arr[][] = new int[4][4];
        Random random = new Random();
        int sum1 = 0;
        int sum2 = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = random.nextInt(1, 100);
                System.out.print(arr[i][j] + " ");
                if (i == j)
                    sum1 += arr[i][j];

                if (i + j == 3)
                    sum2 += arr[i][j];
            }
            System.out.println();
        }
        System.out.println("сумма по главной диагонали = " + sum1);
        System.out.println("сумма по побочной диагонали = " + sum2);



    }
}
