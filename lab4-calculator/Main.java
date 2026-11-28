public class Main {
    public static void main(String[] args) {

        // Один класс Calculator работает и с Integer, и с Double
        Calculator<Integer> ints = new Calculator<>(5, 2);
        Calculator<Double> doubles = new Calculator<>(7.5, 2.5);
        Calculator<Integer> negatives = new Calculator<>(-8, 3);
        Calculator<Double> mixedSigns = new Calculator<>(-4.5, -1.5);

        printAll("Calculator<Integer> (5, 2)", ints);
        printAll("Calculator<Double> (7.5, 2.5)", doubles);
        printAll("Calculator<Integer> (-8, 3)", negatives);
        printAll("Calculator<Double> (-4.5, -1.5)", mixedSigns);

        // Деление на ноль: и для Integer, и для Double ожидаю ArithmeticException
        System.out.println("===== Деление на ноль =====");
        Calculator<Integer> zeroInt = new Calculator<>(10, 0);
        try {
            zeroInt.divide();
        } catch (ArithmeticException e) {
            System.out.println("Calculator<Integer> (10, 0): " + e.getMessage());
        }
        Calculator<Double> zeroDouble = new Calculator<>(3.3, 0.0);
        try {
            zeroDouble.divide();
        } catch (ArithmeticException e) {
            System.out.println("Calculator<Double> (3.3, 0.0): " + e.getMessage());
        }
        // Остальные методы с нулём работают как обычно
        System.out.println("add() для (10, 0) = " + zeroInt.add());

        // null в конструкторе
        System.out.println();
        System.out.println("===== Проверка null =====");
        try {
            Calculator<Integer> bad = new Calculator<>(1, null);
        } catch (IllegalArgumentException e) {
            System.out.println("Calculator<Integer> (1, null): " + e.getMessage());
        }

        // Статический обобщённый метод вызывается через имя класса
        System.out.println();
        System.out.println("===== square() =====");
        System.out.println("Calculator.square(7)    = " + Calculator.square(7));
        System.out.println("Calculator.square(-1.5) = " + Calculator.square(-1.5));
    }

    // Обобщённый метод для вывода: принимает калькулятор с любым числовым типом,
    // чтобы не писать один и тот же вывод для Integer и Double
    public static <T extends Number> void printAll(String title, Calculator<T> calc) {
        System.out.println("===== " + title + " =====");
        System.out.println("add()      = " + calc.add());
        System.out.println("subtract() = " + calc.subtract());
        System.out.println("multiply() = " + calc.multiply());
        System.out.println("divide()   = " + calc.divide());
        System.out.println("average()  = " + calc.average());
        System.out.println();
    }
}
