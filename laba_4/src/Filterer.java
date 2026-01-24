import java.util.ArrayList;
import java.util.List;

// Класс для фильтрации списка по условию
public class Filterer<T> {

    public Filterer() {}

    // Метод, возвращающий новый список с элементами прошедшими проверку
    public List<T> filter(List<T> list, TestFunction<T> func) {
        List<T> result = new ArrayList<>();
        for (T item : list) {
            if (func.test(item)) {
                result.add(item);
            }
        }
        return result;
    }

    @Override
    public String toString() {
        return "Filterer{}";
    }
}