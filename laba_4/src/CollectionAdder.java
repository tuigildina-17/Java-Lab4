// Интерфейс для добавления элемента в коллекцию
public interface CollectionAdder<P, T> {
    void add(P collection, T value);
}