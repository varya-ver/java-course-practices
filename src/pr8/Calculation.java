package pr8;

@FunctionalInterface
public interface Calculation<T> {
    double calculate(T value); //принимает объект типа T (книгу) и возвращает число double
}
