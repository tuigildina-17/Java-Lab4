import java.util.ArrayList;
import java.util.List;

// Класс для применения функции ко всем элементам списка
public class FunctionApplier<T, P> {

    public FunctionApplier() {}

    // Метод для применения функции func к каждому элементу списка list
    public List<P> applyToAll(List<T> list, ApplyFunction<T, P> func) {
        List<P> result = new ArrayList<>();
        for (T item : list) {
            result.add(func.apply(item));
        }
        return result;
    }

    @Override
    public String toString() {
        return "FunctionApplier{}";
    }
}