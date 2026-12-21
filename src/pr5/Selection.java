package pr5;

// функциональный интерфейс для отбора объектов
@FunctionalInterface
interface Selection {
    boolean test(Delivery delivery); //принимает на вход объект доставки (Delivery delivery) //
    // возвращает логическое значение
}
