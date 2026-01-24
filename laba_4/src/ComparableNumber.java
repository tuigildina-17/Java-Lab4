// Лласс для хранения числа и сравнения его с другим числом
public class ComparableNumber implements ComparableType<ComparableNumber> {
    private double value;

    public ComparableNumber(double value) {
        this.value = value;
    }

    // Метод для сравнения двух чисел
    @Override
    public int compare(ComparableNumber other) {
        return Double.compare(this.value, other.value);
    }

    @Override
    public String toString() {
        return "Число: " + value;
    }
}
