public class Lessons_1 {
    public static void main(String[] args) {
        printThreeWords();
        checkSumSign();
        printColor();
        compareNumbers();
        System.out.println(checkSum(5, 10));
        printNum(-25);
        System.out.println(checkNum(-1));
        manyLines("Aston", 2);
        System.out.println(fourYear(1900));
        oneZero();
        longMassive();
        factorMassive();
        squareMassive();
        enterMassive ();
    }

    public static void printThreeWords() {
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");
    }

    public static void checkSumSign() {
        int a = 2;
        int b = 3;
        int i = a + b;
        if (0 <= i) {
            System.out.println("Сумма положительная");
        } else {
            System.out.println("Сумма отрицательная");
        }
    }

    public static void printColor() {
        int value = 5;
        if (value <= 0) {
            System.out.println("Красный");
        } else if (value <= 100) {
            System.out.println("Желтый");
        } else {
            System.out.println("Зеленый");
        }
    }

    public static void compareNumbers() {
        int a = 30;
        int b = 210;
        if (a >= b) {
            System.out.println(a + " >= " + b);
        } else {
            System.out.println(a + " < " + b);
        }
    }

    public static boolean checkSum(int a, int b) {
        int sum = a + b;
        return sum >= 10 && sum <= 20;
    }

    public static void printNum(int a) {
        if (a >= 0) {
            System.out.println("Число положительное");
        } else {
            System.out.println("Число отрицательное");
        }
    }

    public static boolean checkNum(int a) {
        return a < 0;
    }

    public static void manyLines(String txt, int amount) {
        for (int a = 0; a < amount; a++) {
            int c = a + 1;
            System.out.println(txt + " x " + c);
        }
    }

    public static boolean fourYear(int year) {
        if (year % 400 == 0) {
            return true;
        } else if (year % 100 == 0) {
            return false;
        } else {
            return year % 4 == 0;
        }
    }

    public static void oneZero() {
        int[] array = {1, 1, 0, 0, 1, 0, 1, 1, 0, 0};
        for (int i = 0; i < array.length; i++) {
            array[i] = 1 - array[i];
            System.out.print(array[i] + " ");
        }
    }

    public static void longMassive() {
        int[] array = new int[101];
        for (int i = 0; i < array.length; i++) {
            array[i] = i;
            System.out.println(array[i] + " ");
        }
    }

    public static void factorMassive() {
        int[] array = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        for (int i = 0; i < array.length; i++) {
            if (array[i] < 6) {
                array[i] = array[i] * 2;
            }
            System.out.print(array[i] + " ");
        }
    }

    public static void squareMassive() {
        System.out.println();
        int a = 5;
        int[][] matrix = new int[a][a];
        for (int i = 0; i < a; i++) {
            matrix[i][i] = 1;
        }
        for (int i = 0; i < a; i++) {
            for (int l = 0; l < a; l++) {
                System.out.print(matrix[i][l] + " ");
            }
            System.out.println();
        }
    }

    public static int[] createArray(int len, int initialValue) {
        int[] array = new int[len];
        for (int i = 0; i < len; i++) {
            array[i] = initialValue;
        }
        return array;
    }
    public static void enterMassive () {
        int len = 5;
        int initialValue = 7;
        int[] myArray = createArray(len, initialValue);
        System.out.print("Массив: ");
        for (int i = 0; i < myArray.length; i++) {
            System.out.print(myArray[i] + " ");
        }
    }
}