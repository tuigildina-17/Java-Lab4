import java.util.List;

// Класс для поиска максимального числа среди коробок
public class MaxFinder {

    public static double findMax(List<Box<? extends Number>> boxes) {
        double max = Double.NEGATIVE_INFINITY;

        for (Box<? extends Number> box : boxes) {
            if (!box.isEmpty()) {
                double value = box.getItem().doubleValue();
                if (value > max) {
                    max = value;
                }
            }
        }
        return max;
    }
}
