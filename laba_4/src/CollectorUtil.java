import java.util.List;

// Класс, который собирает коллекцию по заданным правилам
public class CollectorUtil<T, P> {

    public CollectorUtil() {}

    // Метод для создания коллекции и заполнения её элементами из списка
    public P collect(
            List<T> list,
            CollectionCreator<P> creator,
            CollectionAdder<P, T> adder
    ) {
        // создаём пустую коллекцию
        P collection = creator.create();

        // добавляем элементы в коллекцию
        for (T item : list) {
            adder.add(collection, item);
        }

        return collection;
    }

    @Override
    public String toString() {
        return "CollectorUtil{}";
    }
}