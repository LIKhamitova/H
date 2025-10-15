import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.


public class Homework2 {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.startCalculator();
    }
}

class Calculator {

    private final Scanner scanner;
    private final Validation validation;
    private double operandA;
    private double operandB;
    private listOperation operation;

    public Calculator(){
        System.out.println("---------------------------------------");
        System.out.println("Запуск простого калькулятора");
        System.out.println("Операнды могут быть только целыми числами. Знак минус должен быть перед числом");
        System.out.println("Доступные операции: +, -, *, /, ^ , // , %");
        System.out.println("Для завершения работы введите команду exit");
        System.out.println("Между операндами и операцией необходимо указывать ПРОБЕЛЫ");
        System.out.println("Пример запроса: 1 + 2");
        System.out.println("---------------------------------------");

        scanner = new Scanner(System.in);
        validation = new Validation();

    }

    public void startCalculator() {
        while ( true){
            System.out.println("Введите выражение:");
            System.out.print(">");
            String inputConc = this.scanner.nextLine();
            if (inputConc.equals("exit")) {
                break;
            }
            else {
                String input =  inputConc.trim(); //удаление пробелов в начале и конце строки
                String[] partsInput = input.split("\\s+"); //Парсим

                if ( this.validation.runValidation(partsInput)  ) { //Проверка на валидность
                    splitInput(partsInput); //Приведение типов
                    start(); //Выбор и запуск расчета
                }
            }
        }
        System.out.println("Завершение работы калькулятора");
        this.scanner.close();
    }

    private void start( ) {
        switch (operation){
            case ADDITION:
                Operation addition = new operationAddition( this.operandA, this.operandB );
                addition.calculate();
                break;
            case SUBTRACTION:
                Operation subtraction = new operationSubtraction( this.operandA, this.operandB );
                subtraction.calculate();
                break;
            case MULTIPLICATION:
                Operation multiplication = new operationMultiplication( this.operandA, this.operandB );
                multiplication.calculate();
                break;
            case DIVISION:
                Operation division = new operationDivision( this.operandA, this.operandB );
                division.calculate();
                break;
            case INTEGER:
                Operation Integer = new operationInteger( this.operandA, this.operandB );
                Integer.calculate();
                break;
            case REMAINDER:
                Operation Remainder = new operationRemainder ( this.operandA, this.operandB );
                Remainder.calculate();
                break;
            case EXPONENTIATION:
                Operation Exponentiation = new operationExponentiation ( this.operandA, this.operandB );
                Exponentiation.calculate();
                break;
            default:
                System.out.println("Не удалось провести расчет.Повторите попытку");
        }
    }
    private void splitInput(String[] input){
        this.operandA = Double.parseDouble(input[0]);
        this.operandB = Double.parseDouble(input[2]);
        try {
            this.operation =  listOperation.getName(input[1]);
        } catch (IllegalArgumentException e){
            System.out.println("Не удалось определить операцию"); // не должно возникать никогда
        };

    }
}

// Список допустимых операций
enum listOperation {
    // Здесь список допустимых операций и получение имени константы по значению
    ADDITION("+"),
    SUBTRACTION("-"),
    MULTIPLICATION("*"),
    DIVISION("/"),
    EXPONENTIATION("^"),
    INTEGER("//"),
    REMAINDER("%");

    private final String value;

    listOperation(String operation) {
        this.value = operation;
    }

    public static listOperation getName (String value) {
        for (listOperation nameOperation : values()) {
            if (nameOperation.value.equals( value)) {
                return  nameOperation;
            }
        }
        throw new IllegalArgumentException();
    }
};

//Валидация
class  Validation{
    public boolean runValidation(String[] input) {
        boolean result = false;
        /* Список доступных проверок:
        1. Строка не должна быть пустой
        2. Выражение должно содержать только три аргумента
        3. Проверка, что каждый операнд - целое число
        4. Проверка на допустимую операцию
       */
        if (this.checkLength(input)) {
            if(this.checkOperand(input[0])){
                if(this.checkOperand(input[2])){
                    if(this.checkOperation(input[1] )){
                        result = true;
                    }
                }
            }
        }

        if (!result) {
            System.out.println("Повторите ввод");
        }
        return  result;
    }

    // Проверка операндов
    private boolean checkOperand(String operand) {
        String reg = "^[-]?\\d+$"; // могут быть только числа и знак минус
        boolean checkResult = operand.matches(reg); //проверка первого операнда
        if(!checkResult) {
            System.out.println("Операнд:" + operand + "не является целым числом");
        }
        return checkResult;
    }
    // Проверка размерности строки
    private boolean checkLength(String[] input) {
        if (input.length == 0) {
            System.out.println("Выражение не введено!");
            return false;
        } else if (input.length != 3) {
            System.out.println("Выражение не корректно. Пример ввода 1 + 2");
            return false;
        } else {
            return true;
        }
    }
    //Проверка операции
    private boolean checkOperation( String input) {
        boolean result = false;
        try{
            listOperation name =  listOperation.getName(input);
            result = true;
        }
        catch(IllegalArgumentException e) {
            System.out.println("Не удалось найти допустимую операцию");
        };

        return  result;
    }
}

//Обработка арифметических операций
abstract  class Operation{
    protected double a;
    protected  double b;

    public  Operation( double a, double b ) {
        this.a = a;
        this.b = b;
    }
    public abstract void calculate( );
}
//Сложение
class operationAddition extends Operation {
    public operationAddition(double a, double b) {
        super(a, b);
    }
    @Override
    public void calculate( ){
        double result = this.a + this.b;
        System.out.println("Результат:" + result );
    }
}
//Вычитание
class operationSubtraction extends Operation {
    public operationSubtraction(double a, double b) {
        super(a, b);
    }
    @Override
    public void calculate( ){
        double result = this.a - this.b;
        System.out.println("Результат:" + result);

    }
}
//Умножение
class operationMultiplication extends Operation {
    public operationMultiplication(double a, double b) {
        super(a, b);
    }

    @Override
    public void calculate( ){
        double result = this.a * this.b;
        System.out.println("Результат:" + result);
    }
}

// Деление
class operationDivision extends Operation {
    public operationDivision(double a, double b) {
        super(a, b);
    }
    @Override
    public void calculate( ){
        if(this.b == 0) {
            System.out.println("Ошибка. Деление на ноль запрещено:");
        } else {
            double result = this.a / this.b;
            System.out.println("Результат:" + result);
        }

    }

}
// Целая часть от деления
class  operationInteger extends Operation {
    public operationInteger(double a, double b) {
        super(a, b);
    }

    @Override
    public void calculate( ){
        if(this.b == 0) {
            System.out.println("Ошибка. Деление на ноль запрещено:");
        } else {
            double division =  this.a / this.b;
            int result = (int) division;
            System.out.println("Результат:" + result);
        }

    }
}
// Дробная часть от деления
class  operationRemainder extends Operation {
    public operationRemainder(double a, double b) {
        super(a, b);
    }

    @Override
    public void calculate( ){
        if(this.b == 0) {
            System.out.println("Ошибка. Деление на ноль запрещено:");
        } else {
            double result=  this.a % this.b;
            System.out.println("Результат:" + result);
        }

    }
}

//Степень
class  operationExponentiation extends Operation {
    public operationExponentiation (double a, double b) {
        super(a, b);
    }
    @Override
    public void calculate( ){
        if ( this.b < 0 &&  this.a == 0) {
            System.out.println("Ошибка. Нельзя возводить ноль в отрицательную степень");
        }
        else {
            double exponent = Math.pow(this.a, this.b) ;
            System.out.println("Результат:" + exponent );
        }
    }
}