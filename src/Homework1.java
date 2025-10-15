import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Homework1 {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("---------------------------------------");
        System.out.println("Запуск простого калькулятора");
        System.out.println("Операнды могут быть только целыми числами. Знак минус должен быть перед числом");
        System.out.println("Доступные операции: +, -, *, /, ^ , // , %");
        System.out.println("Для завершения работы введите команду exit");
        System.out.println("Между операндами и операцией необходимо указывать ПРОБЕЛЫ");
        System.out.println("Пример запроса: 1 + 2");
        System.out.println("---------------------------------------");

        boolean finish = false;
        Scanner scanner = new Scanner(System.in);
        while (finish == false) {
            System.out.println("Введите выражение:");
            System.out.print(">");
            String inputConc = scanner.nextLine();
            if (inputConc.equals("exit")){ //Введен exit - завершение работы
                finish = true;
                System.out.println("Завершение работы калькулятора");}
            else {
                String input =  inputConc.trim(); //удаление пробелов в начале и конце строки
                String[] partsInput = input.split("\\s+"); //Разбиваем input по пробелам и помещаем в массив строк
                boolean checkInput = checkPatameters(partsInput); // Функция для проверки ввода с консоли
                if (checkInput == false) {
                    System.out.println("Повторите ввод");}
                else {
                    Calculate(partsInput);  //Расчеты
                }
            }
        }
        scanner.close();
    }

    //Проверка на корректность ввода выражения
    private  static boolean checkPatameters( String[] inputArray) {
        boolean result = true;
        if ( inputArray.length == 0 ) {
            System.out.println("Выражение не введено!");
            result = false;
        } else if (inputArray.length != 3) {
            System.out.println("Выражение не корректно. Пример ввода 1 + 2");
            result = false;
        } else  { // Проверка допустимых операций
            String[] operations = {"+", "-", "*", "/", "^" , "//", "%"};
            boolean exitCheck = false;
            int endArray = operations.length;
            int count = 0;
            while (exitCheck == false && count < endArray ) {
                if (inputArray[1].equals(operations[count])) { // Второй элемент массива всегда должен быть операцией
                    exitCheck = true;
                }
                count ++;
            }
            if ( exitCheck == false) {
                System.out.println("Не удалось найти допустимую операцию");
                result = false;
            }
            else { //Если проверка на операцию прошла успешно, то проверяем что оба оператора - целые числа
                String reg = "^[-]?\\d+$"; // могут быть только числа и знак минус

                boolean checkOper1 = inputArray[0].matches(reg); //проверка первого операнда
                if ( checkOper1 == false ) {
                    System.out.println("Операнд:" + inputArray[0] + "не является целым числом");
                    result = false;
                }
                else {
                    boolean checkOper2 = inputArray[2].matches(reg); //проверка второго операнда
                    if (checkOper2 == false) {
                        System.out.println("Операнд:" + inputArray[2] + "не является целым числом");
                        result = false;
                    }
                }
            }
        }
        return result;
    }
    //Обработка операций и вызов соответствующей функции для расчета
    public static void Calculate(String[] inputArray) {
        if (inputArray[1].equals("+")) {
            sum(inputArray[0], inputArray[2]);
        } else if (inputArray[1].equals("-")) {
            sub(inputArray[0], inputArray[2]);
        } else if (inputArray[1].equals("*")) {
            mult(inputArray[0], inputArray[2]);
        } else if (inputArray[1].equals("/")) {
            div(inputArray[0], inputArray[2]);
        } else if(inputArray[1].equals("^")) {
            exp(inputArray[0], inputArray[2]);
        } else if (inputArray[1].equals("//")) {
            mod(inputArray[0], inputArray[2]);
        } else if (inputArray[1].equals("%")) {
            remind(inputArray[0], inputArray[2]);
        }
    }

    // Обработка допустимых арифметических операций
    //Cложение
    public static void sum( String a, String b) {
        int operator1 = Integer.parseInt(a);  // перевод строк в числа
        int operator2 = Integer.parseInt(b);
        int summa = operator1 + operator2;
        System.out.println("Результат:" + summa );
    }
    // Вычитание
    public static void sub( String a, String b) {
        int operator1 = Integer.parseInt(a);
        int operator2 = Integer.parseInt(b);
        int subtract = operator1 - operator2;
        System.out.println("Результат:" + subtract);
    }
    //Умножение
    public static void mult( String a, String b) {
        int operator1 = Integer.parseInt(a);
        int operator2 = Integer.parseInt(b);
        int multiplication = operator1 * operator2;
        System.out.println("Результат:" + multiplication );
    }
    //Деление
    public static void div( String a, String b) {
        int operator1 = Integer.parseInt(a);
        int operator2 = Integer.parseInt(b);
        if ( operator2 == 0) { // проверка на деление на ноль
            System.out.println("Ошибка. Деление на ноль запрещено");
        }
        else{
            double division = (double) operator1 / operator2;
            System.out.println("Результат:" + division);
        }
    }
    //Степень
    public static void exp(String a, String b) {
        double operator1 = Integer.parseInt(a);
        double operator2 = Integer.parseInt(b);
        if ( operator2 < 0 &&  operator1 == 0) {
            System.out.println("Ошибка. Нельзя возводить ноль в отрицательную степень");
        }
        else {
            double exponent = Math.pow(operator1, operator2) ;
            System.out.println("Результат:" + exponent );
        }
    }
    // Целая часть от деления
    public static void mod(String a, String b) {
        int operator1 = Integer.parseInt(a);
        int operator2 = Integer.parseInt(b);
        if ( operator2 == 0) { // проверка на деление на ноль
            System.out.println("Ошибка. Деление на ноль запрещено");
        }
        else{
            int division =  operator1 / operator2;
            System.out.println("Результат:" + division);
        }
    }
    //Остаток от деления
    public static  void remind(String a, String b) {
        int operator1 = Integer.parseInt(a);
        int operator2 = Integer.parseInt(b);
        if ( operator2 == 0) { // проверка на деление на ноль
            System.out.println("Ошибка. Деление на ноль запрещено");
        }
        else{
            double reminder =  operator1 % operator2;
            System.out.println("Результат:" + reminder);
        }
    }
}



