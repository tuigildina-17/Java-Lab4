// Интерфейс для функции, применяемой к одному значению
public interface ApplyFunction<T, P> {
    P apply(T value);
}