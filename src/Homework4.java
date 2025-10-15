//import java.io.CharArrayReader;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Homework4 {
    public static void main (String[]args){
        Test.mainTest();
    }
}

interface Subject{
    void addObserver(Observer observer);
    void removeObserver(Observer observer);
    void Notify(String string);
}

class NewStringBuilder implements Subject {
    private final StringBuilder oldStringBuilder;
    private final List<Observer> observers = new ArrayList<>();


    public NewStringBuilder() {
        this.oldStringBuilder = new StringBuilder();
    }

    public NewStringBuilder(String str) {
        this.oldStringBuilder = new StringBuilder(str);
    }

    public void append(Object obj) {
        oldStringBuilder.append(obj);
        Notify("Добавление объекта " + obj);
    }

    public void delete(int start, int end) {
        StringBuilder deforeStringBuilder = new StringBuilder(oldStringBuilder);
        try {
            oldStringBuilder.delete(start, end);
            if (oldStringBuilder.compareTo(deforeStringBuilder) != 0) { //Только если есть изменения
                Notify("Удаление с символа " + start + " по символ " + end);
            }
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Индексы не найдены");
        }
    }

    public void insert(int offset, Object obj) {
        StringBuilder deforeStringBuilder = new StringBuilder(oldStringBuilder);
        try {
            oldStringBuilder.insert(offset, obj);
            if (oldStringBuilder.compareTo(deforeStringBuilder) != 0) { //Только если есть изменения
                Notify("Вставка объекта " + obj + " с символа " + offset);
            }
        } catch(
                StringIndexOutOfBoundsException e) {
            System.out.println("Индексы не найдены"); }
    }

    public String toString() {
        return  oldStringBuilder.toString();
    }

    public int compareTo(StringBuilder another) {
        return oldStringBuilder.compareTo(another);
    }


    public Observer getObserver ( int number){
        return  observers.get(number);

    }
    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public  void removeObserver(Observer observer){
        if (!observers.isEmpty()) {
            observers.remove(observer);
        }
    }
    @Override
    public void Notify(String string) {
        if (!observers.isEmpty()) {
            for (Observer observer : observers){
                observer.Notification(string);
            }
        }
    }

}

interface Observer{
    void Notification(String string);
}

record ConcreteObserver (String name) implements Observer {
    @Override
    public void Notification(String string ){
        System.out.println("Объект " + name + " получил сообщение: " + string);
    }

}
