// Интерфейс для функции объединения двух значений
public interface ReduceFunction<T> {
    T apply(T a, T b);
}