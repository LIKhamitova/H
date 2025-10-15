import java.util.InputMismatchException;
import java.util.Scanner;

class Test {
    static Scanner scanner = new Scanner(System.in);

    public static void mainTest(){
        try {
            NewStringBuilder newStringBuilderTest = createNewSubject(); //Создаем наблюдаемого
            newObservers(newStringBuilderTest); //Создание наблюдателей и подписка
            changeStateMyBuilder(newStringBuilderTest); //Тестирование операций
            System.out.println("Результат в MySpringBuilder: " + newStringBuilderTest);
            System.out.println("Хотите удалить наблюдателя");
            System.out.println(" 1 - да: любое число - нет ");
            System.out.print(">");

            int input = scanner.nextInt();
            if (input == 1) {
                deleteObserver(newStringBuilderTest);
                changeStateMyBuilder(newStringBuilderTest); //Тестирование операций
                System.out.println("Результат в MySpringBuilder: " + newStringBuilderTest);
            }
        } catch( InputMismatchException e ) {
            System.out.println("Ошибка!Введено не число. Завершение");
        }
        System.out.println(" Завершение ");
        scanner.close();
    }

    public static NewStringBuilder createNewSubject() {

        System.out.println("Создание наблюдаемых");
        System.out.println("Хотите указать значение по дефолту?");
        System.out.println(" 1 - да: любое число - нет ");
        System.out.print(">");
        int input = scanner.nextInt();
        if (input == 1) {
            System.out.println("Укажите начальное значение(Строка):");
            System.out.print(">");
            String string = scanner.next();
            return new NewStringBuilder(string);
        } else {
            return new NewStringBuilder();
        }
    }

    private static void newObservers(NewStringBuilder newStringBuilderTest) {
        while (true) {
            System.out.println("Создание наблюдателя");
            System.out.println("Укажите имя");
            System.out.print(">");
            String nameObserver = scanner.next();
            ConcreteObserver concreteObserver = new ConcreteObserver(nameObserver);
            System.out.println("Подписать на MyStringBuilder?");
            System.out.println(" 1 - да: любое число - нет ");
            System.out.print(">");
            int input = scanner.nextInt();
            if (input == 1) {
                newStringBuilderTest.addObserver(concreteObserver);
            }
            System.out.println("Создать еще одного наблюдателя?");
            System.out.println(" 1 - да: любое число - нет ");
            System.out.print(">");
            int exit = scanner.nextInt();
            if (exit != 1) {
                break;
            }
        }
    }

    private static void deleteObserver(NewStringBuilder newStringBuilderTest ){
        System.out.println("Укажите номер подписчика");
        System.out.print(">");
        int number = scanner.nextInt();
        try {
            newStringBuilderTest.removeObserver(newStringBuilderTest.getObserver( number));
        }
        catch (IndexOutOfBoundsException e) {
            System.out.println("Наблюдатель не найден");
        }

    }

    private static void changeStateMyBuilder(NewStringBuilder newStringBuilderTest){
        System.out.println("Выберите доступную операцию:");
        System.out.println("1 - append");
        System.out.println("2 - delete");
        System.out.println("3 - insert");
        System.out.print(">");
        int choose = scanner.nextInt();
        switch(choose) {
            case 1: {
                System.out.println("Добавляемая строка");
                System.out.print(">");
                String append = scanner.next();
                newStringBuilderTest.append(append);
                break;
            }
            case 2: {
                System.out.println("Удалить с");
                System.out.print(">");
                int start = scanner.nextInt();
                System.out.println("Удалить по");
                System.out.print(">");
                int end = scanner.nextInt();
                newStringBuilderTest.delete(start, end);
                break;
            }
            case 3:{
                System.out.println("Вставить с");
                System.out.print(">");
                int offset = scanner.nextInt();
                System.out.println("Что вставить");
                System.out.print(">");
                String str = scanner.next();
                newStringBuilderTest.insert(offset, str);
                break;
            }
            default: {
                System.out.println("Операция не реализована");
                break;
            }
        }
    }
}