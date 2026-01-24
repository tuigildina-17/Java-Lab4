import java.util.List;

// Класс для свёртки списка
public class Reducer<T> {

    public Reducer() {}

    // Метод, сворачивающий список в одно значение
    public T reduce(List<T> list, ReduceFunction<T> func, T defaultValue) {
        // если список пуст возвращаем значение по умолчанию
        if (list.isEmpty()) {
            return defaultValue; // гарантированно не null
        }

        // начинаем с первого элемента
        T result = list.get(0);

        // применяем функцию ко всем остальным элементам
        for (int i = 1; i < list.size(); i++) {
            result = func.apply(result, list.get(i));
        }

        return result;
    }

    @Override
    public String toString() {
        return "Reducer{}";
    }
}