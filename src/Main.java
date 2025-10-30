interface Shape {
    default void name(){
        System.out.println("It's shape");
    }

    static void info() {
        System.out.println("Shape interface static info()");
    }

    double area();
}

class SquareOverride implements Shape{
    public SquareOverride(double sideLen){
        this.sideLen = sideLen;
    }

    private double sideLen;

    @Override
    public void name(){
        System.out.println("It's square");
    }

    public void nameFromInterface(){
        Shape.super.name();
    }

    public double area(){
        return sideLen * sideLen;
    }
}

class Square implements Shape{
    public Square(double sideLen){
        this.sideLen = sideLen;
    }

    private double sideLen;

    public double area(){
        return sideLen * sideLen;
    }
}

interface Printable {
    default void name(){
        System.out.println("It's printable");
    }
    
    void print();
}

class SquarePrintable implements Shape, Printable{
    public SquarePrintable(double sideLen){
        this.sideLen = sideLen;
    }

    private double sideLen;

    public double area(){
        return sideLen * sideLen;
    }

    public void print(){
        System.out.println("Printing square");
    }

    // В случае "мноежственного наследования" от интерфейсов с одинаковыми необстрактными методами (одинаковая сигнатура)
    // Нужно обязательно переопределять этот метод в классе наследнике
    @Override
    public void name(){
        System.out.println("It's printable square");
        /*
         * Можно также использовать методы из реализуемых интерфейсов
         * Shape.name();
         * Printable.name();
         */
    }
}


public class Main {
    public static void main(String[] args){
        // Задание 1
        Square s1 = new Square(5);
        SquareOverride s2 = new SquareOverride(5);

        // Вызов дефолт метода через экземпляр наследника(если в нём не переопределён этот метод)
        s1.name();
        s2.name(); // Тут уже вызовется переопределённый в SquareOverride метод name

        // Вызов через ссылку на интерфейс
        Shape sh1 = s1, sh2 = s2;
        sh1.name();
        sh2.name(); // Аналогично прерыдущему способу

        // Вызов через метод класса, который явно обращатся к методу интерфейса
        s2.nameFromInterface();

        // Вызов стат метода - через имя типа (только так)
        Shape.info();

        // Задание 2
        SquarePrintable sp = new SquarePrintable(5);
        sp.name();
    }
}
