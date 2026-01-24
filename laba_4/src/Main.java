import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("ЗАДАНИЕ 1: Обобщенные типы. Типовые переменные, <>.");
        System.out.println("ЗАДАЧА 1: Обобщённая коробка");
        Box<Integer> intBox = new Box<>();

        System.out.println("Введите число, которое положим в коробку:");
        int value = Correct.validateIntInput(scanner);

        try {
            intBox.put(value);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println("Содержимое коробки: " + intBox);

        System.out.println("Передаём коробку в метод и извлекаем значение...");
        Integer extracted = extractFromBox(intBox);
        System.out.println("Извлечено: " + extracted);
        System.out.println("Коробка теперь: " + intBox);


        System.out.println("\nЗАДАЧА 3: Сравнимое");
        System.out.println("Введите первое число:");
        double n1 = Correct.validateDoubleInput(scanner);

        System.out.println("Введите второе число:");
        double n2 = Correct.validateDoubleInput(scanner);

        ComparableNumber cn1 = new ComparableNumber(n1);
        ComparableNumber cn2 = new ComparableNumber(n2);

        int cmp = cn1.compare(cn2);
        if (cmp > 0) {
            System.out.println(cn1 + " больше чем " + cn2);
        } else if (cmp < 0) {
            System.out.println(cn1 + " меньше чем " + cn2);
        } else {
            System.out.println("Числа равны");
        }


        System.out.println("ЗАДАНИЕ 2: Параметризации. Маски типов и их ограничения.");
        System.out.println("\nЗАДАЧА 2: Поиск максимума среди коробок");

        List<Box<? extends Number>> boxes = new ArrayList<>();

        System.out.println("Сколько коробок создать?");
        int count = Correct.validateIntInput(scanner);
        while (count <= 0) {
            System.out.println("Количество коробок должно быть положительным. Попробуйте снова:");
            count = Correct.validateIntInput(scanner);
        }

        for (int i = 0; i < count; i++) {
            System.out.println("Выберите тип данных для коробки №" + (i + 1));
            System.out.println("1 - int, 2 - double, 3 - float");

            int type = Correct.validateIntInput(scanner);

            Box<? extends Number> box;

            switch (type) {
                case 1:
                    Box<Integer> b1 = new Box<>();
                    System.out.println("Введите int:");
                    b1.put(Correct.validateIntInput(scanner));
                    box = b1;
                    break;

                case 2:
                    Box<Double> b2 = new Box<>();
                    System.out.println("Введите double:");
                    b2.put(Correct.validateDoubleInput(scanner));
                    box = b2;
                    break;

                case 3:
                    Box<Float> b3 = new Box<>();
                    System.out.println("Введите float:");
                    float f = (float) Correct.validateDoubleInput(scanner);
                    b3.put(f);
                    box = b3;
                    break;

                default:
                    System.out.println("Неверный тип, создаю пустую коробку.");
                    box = new Box<>();
                    break;
            }

            boxes.add(box);
        }

        double max = MaxFinder.findMax(boxes);
        System.out.println("Максимальное значение среди коробок: " + max);


        System.out.println("ЗАДАНИЕ 3: Обобщенные методы. Автовывод типа.");
        System.out.println("\nЗАДАЧА 1: Функция");

        FunctionApplier<String, Integer> stringLengthApplier = new FunctionApplier<>();
        FunctionApplier<Double, Double> absApplier = new FunctionApplier<>();
        FunctionApplier<int[], Integer> maxApplier = new FunctionApplier<>();


        // 1. Нахождение длин строк
        System.out.println("Сколько строк вы хотите ввести?");
        int countStrings = Correct.validateIntInput(scanner);
        while (countStrings <= 0) {
            System.out.println("Количество строк должно быть положительным. Попробуйте снова:");
            countStrings = Correct.validateIntInput(scanner);
        }

        List<String> userStrings = new ArrayList<>();
        scanner.nextLine();

        for (int i = 0; i < countStrings; i++) {
            System.out.println("Введите строку №" + (i + 1) + ":");
            userStrings.add(Correct.validateStringInput(scanner));
        }

        List<Integer> lengths = stringLengthApplier.applyToAll(
                userStrings,
                s -> s.length()
        );

        System.out.println("Длины строк: " + lengths);


        // 2. Нахождение модулей чисел
        System.out.println("\nСколько чисел вы хотите ввести?");
        int countNums = Correct.validateIntInput(scanner);
        while (countNums <= 0) {
            System.out.println("Количество чисел должно быть положительным. Попробуйте снова:");
            countNums = Correct.validateIntInput(scanner);
        }

        List<Double> userNums = new ArrayList<>();

        for (int i = 0; i < countNums; i++) {
            System.out.println("Введите число №" + (i + 1) + ":");

            double raw = Correct.validateDoubleInput(scanner);

            userNums.add(raw);
        }

        List<Double> absValues = absApplier.applyToAll(
                userNums,
                x -> x < 0 ? -x : x
        );

        System.out.println("Модули чисел: " + absValues);


        // 3. Нахождение максимальных значений массивов
        System.out.println("\nСколько массивов вы хотите ввести?");
        int countArrays = Correct.validateIntInput(scanner);
        while (countArrays <= 0) {
            System.out.println("Количество массивов должно быть положительным. Попробуйте снова:");
            countArrays = Correct.validateIntInput(scanner);
        }

        List<int[]> userArrays = new ArrayList<>();

        for (int i = 0; i < countArrays; i++) {
            System.out.println("Введите длину массива №" + (i + 1) + ":");
            int len = Correct.validateIntInput(scanner);
            while (len <= 0) {
                System.out.println("Длина массива должна быть положительной. Попробуйте снова:");
                len = Correct.validateIntInput(scanner);
            }

            int[] arr = new int[len];
            for (int j = 0; j < len; j++) {
                System.out.println("Введите элемент " + (j + 1) + ":");
                arr[j] = Correct.validateIntInput(scanner);
            }
            userArrays.add(arr);
        }

        List<Integer> maxValues = maxApplier.applyToAll(
                userArrays,
                arr -> {
                    int maxValue = arr[0];
                    for (int v : arr) if (v > maxValue) maxValue = v;
                    return maxValue;
                }
        );

        System.out.println("Максимальные значения массивов: " + maxValues);


        System.out.println("\nЗАДАЧА 2: Фильтр");

        Filterer<String> stringFilterer = new Filterer<>();
        Filterer<Double> numberFilterer = new Filterer<>();
        Filterer<int[]> arrayFilterer = new Filterer<>();

        // 1. Фильтрация строк, длиной менее 3 символов
        System.out.println("Сколько строк вы хотите ввести?");
        int countStr = Correct.validateIntInput(scanner);
        while (countStr <= 0) {
            System.out.println("Количество должно быть положительным. Попробуйте снова:");
            countStr = Correct.validateIntInput(scanner);
        }

        List<String> strings = new ArrayList<>();
        scanner.nextLine();

        for (int i = 0; i < countStr; i++) {
            System.out.println("Введите строку №" + (i + 1) + ":");
            strings.add(Correct.validateStringInput(scanner));
        }

        List<String> filteredStrings = stringFilterer.filter(
                strings,
                s -> s.length() >= 3
        );

        System.out.println("Строки длиной >= 3 символов: " + filteredStrings);

        // 2. Фильтрация положительных чисел
        System.out.println("\nСколько чисел вы хотите ввести?");
        int countNums2 = Correct.validateIntInput(scanner);
        while (countNums2 <= 0) {
            System.out.println("Количество должно быть положительным. Попробуйте снова:");
            countNums2 = Correct.validateIntInput(scanner);
        }

        List<Double> nums2 = new ArrayList<>();

        for (int i = 0; i < countNums2; i++) {
            System.out.println("Введите число №" + (i + 1) + ":");
            nums2.add(Correct.validateDoubleInput(scanner));
        }

        List<Double> filteredNums = numberFilterer.filter(
                nums2,
                x -> x < 0
        );

        System.out.println("Отрицательные числа: " + filteredNums);

        // 3. Фильтрация массивов с положительными элементами
        System.out.println("\nСколько массивов вы хотите ввести?");
        int countArr = Correct.validateIntInput(scanner);
        while (countArr <= 0) {
            System.out.println("Количество должно быть положительным. Попробуйте снова:");
            countArr = Correct.validateIntInput(scanner);
        }

        List<int[]> arrays2 = new ArrayList<>();

        for (int i = 0; i < countArr; i++) {
            System.out.println("Введите длину массива №" + (i + 1) + ":");
            int len = Correct.validateIntInput(scanner);
            while (len <= 0) {
                System.out.println("Длина должна быть положительной. Попробуйте снова:");
                len = Correct.validateIntInput(scanner);
            }

            int[] arr = new int[len];
            for (int j = 0; j < len; j++) {
                System.out.println("Введите элемент " + (j + 1) + ":");
                arr[j] = Correct.validateIntInput(scanner);
            }
            arrays2.add(arr);
        }

        List<int[]> filteredArrays = arrayFilterer.filter(
                arrays2,
                arr -> {
                    for (int v : arr) {
                        if (v > 0) return false;
                    }
                    return true;
                }
        );

        System.out.println("Массивы без положительных элементов:");
        for (int[] arr : filteredArrays) {
            System.out.println(Arrays.toString(arr));
        }


        System.out.println("\nЗАДАЧА 3: Сокращение");

        Reducer<String> stringReducer = new Reducer<>();
        Reducer<Double> numberReducer = new Reducer<>();
        Reducer<Integer> intReducer = new Reducer<>();

        // 1. Объединение строк
        System.out.println("Сколько строк вы хотите ввести?");
        int countStrR = Correct.validateIntInput(scanner);
        while (countStrR <= 0) {
            System.out.println("Количество должно быть положительным. Попробуйте снова:");
            countStrR = Correct.validateIntInput(scanner);
        }

        List<String> stringsR = new ArrayList<>();
        scanner.nextLine();

        for (int i = 0; i < countStrR; i++) {
            System.out.println("Введите строку №" + (i + 1) + ":");
            stringsR.add(Correct.validateStringInput(scanner));
        }

        String combined = stringReducer.reduce(
                stringsR,
                (a, b) -> a + b,
                "" // defaultValue
        );

        System.out.println("Объединённая строка: " + combined);

        // 2. Сумма чисел
        System.out.println("\nСколько чисел вы хотите ввести?");
        int countNumsR = Correct.validateIntInput(scanner);
        while (countNumsR <= 0) {
            System.out.println("Количество должно быть положительным. Попробуйте снова:");
            countNumsR = Correct.validateIntInput(scanner);
        }

        List<Double> numsR = new ArrayList<>();

        for (int i = 0; i < countNumsR; i++) {
            System.out.println("Введите число №" + (i + 1) + ":");
            numsR.add(Correct.validateDoubleInput(scanner));
        }

        Double sum = numberReducer.reduce(
                numsR,
                (a, b) -> a + b,
                0.0
        );

        System.out.println("Сумма чисел: " + sum);

        // 3. Подсчёт количества элементов во всех списках
        System.out.println("\nСколько списков вы хотите ввести?");
        int countLists = Correct.validateIntInput(scanner);
        while (countLists <= 0) {
            System.out.println("Количество должно быть положительным. Попробуйте снова:");
            countLists = Correct.validateIntInput(scanner);
        }

        List<List<Integer>> listOfLists = new ArrayList<>();

        for (int i = 0; i < countLists; i++) {
            System.out.println("Введите длину списка №" + (i + 1) + ":");
            int len = Correct.validateIntInput(scanner);
            while (len <= 0) {
                System.out.println("Длина должна быть положительной. Попробуйте снова:");
                len = Correct.validateIntInput(scanner);
            }

            List<Integer> inner = new ArrayList<>();
            for (int j = 0; j < len; j++) {
                System.out.println("Введите элемент " + (j + 1) + ":");
                inner.add(Correct.validateIntInput(scanner));
            }
            listOfLists.add(inner);
        }

        List<Integer> sizes = new ArrayList<>();
        for (List<Integer> inner : listOfLists) {
            sizes.add(inner.size());
        }

        Integer totalCount = intReducer.reduce(
                sizes,
                (a, b) -> a + b,
                0
        );

        System.out.println("Общее количество элементов во всех списках: " + totalCount);


        System.out.println("\nЗАДАЧА 4: Коллекционирование");

        CollectorUtil<Integer, List<List<Integer>>> intCollector = new CollectorUtil<>();
        CollectorUtil<String, List<List<String>>> stringCollector = new CollectorUtil<>();
        CollectorUtil<String, java.util.Set<String>> setCollector = new CollectorUtil<>();

        // 1. Разбить числа на положительные и отрицательные
        System.out.println("Сколько чисел вы хотите ввести?");
        int countNumsC = Correct.validateIntInput(scanner);
        while (countNumsC <= 0) {
            System.out.println("Количество должно быть положительным. Попробуйте снова:");
            countNumsC = Correct.validateIntInput(scanner);
        }

        List<Integer> numsC = new ArrayList<>();

        for (int i = 0; i < countNumsC; i++) {
            System.out.println("Введите число №" + (i + 1) + ":");
            numsC.add((int) Correct.validateDoubleInput(scanner));
        }

        List<List<Integer>> posNeg = intCollector.collect(
                numsC,
                ArrayList::new,
                (list, num) -> {

                    // гарантируем, что есть подсписок для >= 0
                    if (list.size() == 0) {
                        list.add(new ArrayList<>()); // index 0
                    }

                    // гарантируем, что есть подсписок для < 0
                    if (list.size() == 1) {
                        list.add(new ArrayList<>());
                    }

                    if (num >= 0) {
                        list.get(0).add(num);
                    } else {
                        list.get(1).add(num);
                    }
                }
        );

        System.out.println("Положительные и отрицательные числа: " + posNeg);

        // 2. Разбить строки по длине
        System.out.println("\nСколько строк вы хотите ввести?");
        int countStrC = Correct.validateIntInput(scanner);
        while (countStrC <= 0) {
            System.out.println("Количество должно быть положительным. Попробуйте снова:");
            countStrC = Correct.validateIntInput(scanner);
        }

        List<String> stringsC = new ArrayList<>();
        scanner.nextLine();

        for (int i = 0; i < countStrC; i++) {
            System.out.println("Введите строку №" + (i + 1) + ":");
            stringsC.add(Correct.validateStringInput(scanner));
        }

        List<List<String>> groupedByLength = stringCollector.collect(
                stringsC,
                ArrayList::new,
                (list, num) -> {
                    int len = num.length();

                    // ищем подсписок с такой длиной
                    for (List<String> sub : list) {
                        if (!sub.isEmpty() && sub.get(0).length() == len) {
                            sub.add(num);
                            return;
                        }
                    }

                    // если нет — создаём новый
                    List<String> newList = new ArrayList<>();
                    newList.add(num);
                    list.add(newList);
                }
        );

        System.out.println("Строки, сгруппированные по длине: " + groupedByLength);

        // 3. Вернуть набор без повторов
        System.out.println("\nСколько строк вы хотите ввести для множества?");
        int countSet = Correct.validateIntInput(scanner);
        while (countSet <= 0) {
            System.out.println("Количество должно быть положительным. Попробуйте снова:");
            countSet = Correct.validateIntInput(scanner);
        }

        List<String> stringsSet = new ArrayList<>();
        scanner.nextLine();

        for (int i = 0; i < countSet; i++) {
            System.out.println("Введите строку №" + (i + 1) + ":");
            stringsSet.add(Correct.validateStringInput(scanner));
        }

        java.util.Set<String> unique = setCollector.collect(
                stringsSet,
                java.util.HashSet::new,
                java.util.Set::add
        );

        System.out.println("Уникальные строки (множество): " + unique);
    }

    public static Integer extractFromBox(Box<Integer> box) {
        return box.take();
    }
}