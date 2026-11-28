
// Обобщённый (generic) класс: T — это тип-заглушка. Конкретный тип подставляется
// при создании объекта: Storage<String>, Storage<Integer> и т.д.
// Благодаря этому один и тот же класс работает с любыми типами без дублирования кода,
// а компилятор сам следит, чтобы в Storage<String> нельзя было положить число.
public class Storage<T> {

    private T[] items; // Массив для элементов, создаётся снаружи и передаётся в конструктор
    private int size;  // Сколько ячеек занято (элементы лежат подряд с индекса 0)

    // Создать массив через new T[3] в Java нельзя (тип T при запуске неизвестен),
    // поэтому я принимаю уже готовый массив: new String[3], new Integer[2]
    public Storage(T[] buffer) {
        if (buffer == null || buffer.length == 0) {
            throw new IllegalArgumentException("Массив должен существовать и иметь размер больше 0");
        }
        this.items = buffer;
        this.size = 0; // В начале хранилище пустое
    }

    // Добавляет элемент в конец занятой части
    public void add(T value) {
        if (value == null) {
            throw new IllegalArgumentException("Нельзя добавить null");
        }
        if (size == items.length) {
            throw new IllegalStateException("Хранилище заполнено, вместимость: " + items.length);
        }
        items[size] = value;
        size++;
    }

    // Возвращает элемент по индексу
    public T get(int index) {
        checkIndex(index);
        return items[index];
    }

    // Заменяет элемент по индексу на новый
    public void set(int index, T value) {
        checkIndex(index);
        if (value == null) {
            throw new IllegalArgumentException("Нельзя записать null");
        }
        items[index] = value;
    }

    // Удаляет элемент по индексу и возвращает его.
    // Все элементы правее сдвигаю на одну позицию влево, чтобы не было «дырки»
    public T remove(int index) {
        checkIndex(index);
        T removed = items[index]; // Запоминаю удаляемое, пока его не затёрли сдвигом
        for (int i = index; i < size - 1; i++) {
            items[i] = items[i + 1];
        }
        items[size - 1] = null; // Последняя занятая ячейка теперь свободна
        size--;
        return removed;
    }

    public int size() {
        return size;
    }

    public int capacity() {
        return items.length;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // Общая проверка индекса для get, set и remove, чтобы не повторять её три раза.
    // Допустимы только занятые ячейки: 0..size-1, а не вся длина массива
    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            if (size == 0) {
              throw new IndexOutOfBoundsException("Индекс " + index + " недопустим: хранилище пустое");
            }
            throw new IndexOutOfBoundsException("Индекс " + index + " вне диапазона 0.." + (size - 1));
        }
    }
}
