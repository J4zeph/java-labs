
// Ограниченный generic: T extends Number значит, что вместо T можно подставить только
// Number или его наследников (Integer, Double, Long...). Calculator<String> не скомпилируется.
// Зато у любого T гарантированно есть метод doubleValue() из класса Number,
// через него я и считаю: first + second напрямую для T не работает
public class Calculator<T extends Number> {

    private T first;  // Первый операнд
    private T second; // Второй операнд

    public Calculator(T first, T second) {
        if (first == null || second == null) {
            throw new IllegalArgumentException("Операнды не могут быть null");
        }
        this.first = first;
        this.second = second;
    }

    public double add() {
        return first.doubleValue() + second.doubleValue();
    }

    public double subtract() {
        return first.doubleValue() - second.doubleValue();
    }

    public double multiply() {
        return first.doubleValue() * second.doubleValue();
    }

    // Деление на 0.0 в double не падает, а даёт Infinity, поэтому проверяю ноль сам
    // и бросаю исключение явно
    public double divide() {
        if (second.doubleValue() == 0) {
            throw new ArithmeticException("Деление на ноль");
        }
        return first.doubleValue() / second.doubleValue(); // Делю double, поэтому 5 / 2 = 2.5, а не 2
    }

    public double average() {
        return add() / 2; // Переиспользую add(), чтобы не повторять сложение
    }

    // Статический обобщённый метод: свой параметр типа N объявлен прямо перед
    // типом возврата, к T класса он не привязан, поэтому вызывается без объекта
    public static <N extends Number> double square(N value) {
        if (value == null) {
            throw new IllegalArgumentException("Значение не может быть null");
        }
        double v = value.doubleValue();
        return v * v;
    }
}
