public class Main {
    public static void main(String[] args) {

        // ===== Хранилище строк =====
        // Тип в <> справа можно не повторять (оператор «ромб» <>), Java возьмёт его слева
        Storage<String> names = new Storage<>(new String[3]);

        System.out.println("===== Storage<String> =====");
        printState(names);

        names.add("Анна");
        names.add("Борис");
        names.add("Вера");
        System.out.println("После добавления трёх имён:");
        printStorage(names);

        // get возвращает сразу String, приводить тип не нужно
        String second = names.get(1);
        System.out.println("names.get(1) = " + second);

        names.set(1, "Богдан");
        System.out.println("После names.set(1, \"Богдан\"):");
        printStorage(names);

        String removed = names.remove(0);
        System.out.println("Удалили names.remove(0) = " + removed + ", остальные сдвинулись влево:");
        printStorage(names);

        // Переполнение: после удаления свободно одно место, а я добавляю два элемента
        names.add("Галина");
        System.out.println("Добавили \"Галина\":");
        printStorage(names);
        try {
            names.add("Дмитрий"); // Места уже нет — ожидаю IllegalStateException
        } catch (IllegalStateException e) {
            System.out.println("Переполнение: " + e.getMessage());
        }

        // Недопустимый индекс: ячейки 0..2 заняты, индекс 5 вне диапазона
        try {
            names.get(5);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Недопустимый индекс: " + e.getMessage());
        }

        // Добавление null запрещено
        try {
            names.set(0, null);
        } catch (IllegalArgumentException e) {
            System.out.println("Запись null: " + e.getMessage());
        }

        // ===== Хранилище целых чисел =====
        // В <> можно подставить только класс, поэтому Integer, а не int.
        // Числа 10, 20 автоматически «упаковываются» в Integer (автоупаковка)
        Storage<Integer> numbers = new Storage<>(new Integer[2]);

        System.out.println();
        System.out.println("===== Storage<Integer> =====");
        printState(numbers);

        numbers.add(10);
        numbers.add(20);
        System.out.println("После добавления 10 и 20:");
        printStorage(numbers);

        int sum = numbers.get(0) + numbers.get(1); // Integer сам распаковывается в int
        System.out.println("Сумма numbers.get(0) + numbers.get(1) = " + sum);

        numbers.set(0, -5);
        System.out.println("После numbers.set(0, -5):");
        printStorage(numbers);

        try {
            numbers.add(30); // Вместимость 2, оба места заняты
        } catch (IllegalStateException e) {
            System.out.println("Переполнение: " + e.getMessage());
        }

        Integer removedNumber = numbers.remove(1);
        System.out.println("Удалили numbers.remove(1) = " + removedNumber);
        printStorage(numbers);

        numbers.remove(0);
        System.out.println("Удалили последний элемент:");
        printState(numbers);

        try {
            numbers.remove(0); // Хранилище пустое, индекс 0 уже недопустим
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Недопустимый индекс: " + e.getMessage());
        }

        // Неправильный массив в конструкторе
        try {
            Storage<String> bad = new Storage<>(new String[0]);
        } catch (IllegalArgumentException e) {
            System.out.println("Пустой массив в конструкторе: " + e.getMessage());
        }
    }

    // Обобщённый метод: <T> перед типом возврата значит, что метод принимает
    // Storage с любым типом, поэтому один метод печатает и строки, и числа
    public static <T> void printStorage(Storage<T> storage) {
        System.out.print("  [");
        for (int i = 0; i < storage.size(); i++) {
            if (i > 0) {
                System.out.print(", ");
            }
            System.out.print(storage.get(i));
        }
        System.out.println("]");
        printState(storage);
    }

    public static <T> void printState(Storage<T> storage) {
        System.out.printf("  size = %d, capacity = %d, isEmpty = %b%n",
                storage.size(), storage.capacity(), storage.isEmpty());
    }
}
