import java.util.*;
import java.util.regex.PatternSyntaxException;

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

        Scanner scanner = new Scanner(System.in);
        while (true) {
            try {
                System.out.println("Введите выражение:");
                System.out.print(">");
                String input = scanner.nextLine();
                if (input.equals("exit")) { //Введен exit - завершение работы
                    System.out.println("Завершение работы калькулятора");
                    scanner.close();
                    break;
                } else {
                    String inputNoSpace = input.trim(); //удаление пробелов в начале и конце строки
                    String[] partsInput = inputNoSpace.split("\\s+"); //Разбиваем по пробелам и помещаем в массив строк
                    if (!checkPatameters(partsInput)) {
                        System.out.println("Повторите ввод");
                    } else {
                        Calculate(partsInput);  //Расчеты
                    }
                }
            } catch (IllegalStateException | NoSuchElementException e) {
                System.out.println("Ошибка ввода выражения");
            } catch (PatternSyntaxException e) {
                System.out.println("Ошибка в синтаксисе строки");
            }
        }
    }

    private static boolean checkPatameters(String[] inputArray) {
        Set<String> operations = Set.of("+", "-", "*", "/", "^", "//", "%");  // Проверка допустимых операций
        try {
            if (!operations.contains(inputArray[1])) {
                System.out.println("Не удалось найти допустимую операцию");
                return false;
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Выражение введено некорректно");
            return false;
        }
        return true;
    }

    public static void Calculate(String[] inputArray) {
        switch (inputArray[1]) {
            case "+" -> sum(inputArray[0], inputArray[2]);
            case "-" -> sub(inputArray[0], inputArray[2]);
            case "*" -> mult(inputArray[0], inputArray[2]);
            case "/" -> div(inputArray[0], inputArray[2]);
            case "^" -> exp(inputArray[0], inputArray[2]);
            case "//" -> mod(inputArray[0], inputArray[2]);
            case "%" -> remind(inputArray[0], inputArray[2]);
            default -> System.out.println("Операция не найдена");
        }
    }

    public static void sum(String a, String b) {
        try {
            int summa = Integer.parseInt(a) + Integer.parseInt(b);
            System.out.println("Результат:" + summa);
        } catch (NumberFormatException e) {
            System.out.println("Операнды некорректны");
        }
    }

    public static void sub(String a, String b) {
        try {
            int subtract = Integer.parseInt(a) - Integer.parseInt(b);
            System.out.println("Результат:" + subtract);
        } catch (NumberFormatException e) {
            System.out.println("Операнды некорректны");
        }
    }

    public static void mult(String a, String b) {
        try {
            int multiplication = Integer.parseInt(a) * Integer.parseInt(b);
            System.out.println("Результат:" + multiplication);
        } catch (NumberFormatException e) {
            System.out.println("Операнды некорректны");
        }
    }

    public static void div(String a, String b) {
        try {
            float exponent = (float) Integer.parseInt(a) / Integer.parseInt(b);
            if (Double.isInfinite(exponent)) {
                System.out.println("Ошибка деления на ноль");
            } else {
                System.out.println("Результат:" + exponent);
            }
        } catch (NumberFormatException e) {
            System.out.println("Операнды некорректны");
        }
    }

    public static void exp(String a, String b) {
        try {
            double exponent = Math.pow(Integer.parseInt(a), Integer.parseInt(b));
            System.out.println("Результат:" + exponent);
        } catch (NumberFormatException e) {
            System.out.println("Операнды некорректны");
        } catch (ArithmeticException e) {
            System.out.println("Ошибка вычисления");
        }
    }

    // Целая часть от деления
    public static void mod(String a, String b) {
        try {
            int division = Math.divideExact(Integer.parseInt(a), Integer.parseInt(b));
            System.out.println("Результат:" + division);
        } catch (NumberFormatException e) {
            System.out.println("Операнды некорректны");
        } catch (ArithmeticException e) {
            System.out.println("Ошибка вычисления");
        }
    }

    public static void remind(String a, String b) {
        try {
            double reminder = Integer.parseInt(a) % Integer.parseInt(b);
            System.out.println("Результат:" + reminder);
        } catch (NumberFormatException e) {
            System.out.println("Операнды некорректны");
        }catch (ArithmeticException e) {
            System.out.println("Ошибка вычисления");
        }
    }
}





