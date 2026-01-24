// Класс, который представляет коробку для хранения одного элемента
public class Box<T> {
    private T item;

    public Box() {
        this.item = null;
    }

    public boolean isEmpty() {
        return item == null;
    }

    // Метод, который кладёт элемент в коробку если она пустая
    public void put(T newItem) {
        if (!isEmpty()) {
            throw new IllegalStateException("Коробка уже заполнена!");
        }
        this.item = newItem;
    }

    // Метод, который достаёт элемент из коробки и делает её пустой
    public T take() {
        if (isEmpty()) {
            return null;
        }
        T temp = item;
        item = null;
        return temp;
    }

    // Метод, который возвращает текущий элемент не вынимая его
    public T getItem() {
        return item;
    }

    @Override
    public String toString() {
        return isEmpty() ? "Коробка пуста" : "Коробка содержит: " + item;
    }
}