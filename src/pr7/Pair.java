package pr7;

// Класс Pair с фабричным методом of
class Pair<A, B> {
    private final A first;  //переменные разных типов
    private final B second;

    //Конструктор
    private Pair(A first, B second) {
        this.first = first;
        this.second = second;
    }

    //Так как закрытый конструктор, метод:
    public static <A, B> Pair<A, B> of(A first, B second) {
        return new Pair<>(first, second);
    }
    //статический фабричный метод: сделан конструктор приватным,
    // а через public static <A, B> Pair<A, B> of(...) создаём и возвращаем объект,
    // причём <A, B> перед возвращаемым типом нужно указать обязательно, потому что статический метод не имеет доступа к параметрам типа самого класса

    //через конструктор Pair<String, Integer> pair = new Pair<>("Возраст", 30);
    @Override
    public String toString() {
        return "Pair{" + first + ", " + second + "}";
    }
}
