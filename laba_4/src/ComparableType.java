// Интерфейс, описывающий возможность сравнения объектов
public interface ComparableType<T> {
    int compare(T other);
}