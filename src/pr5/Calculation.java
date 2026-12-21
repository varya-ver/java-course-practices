package pr5;

//функциональный интерфейс с аннотацией (Расчёт)
@FunctionalInterface //строго один абстрактный метод
interface Calculation {
    long calculate(Delivery delivery); //принимает на вход объект доставки и возвращает стоимость
}
