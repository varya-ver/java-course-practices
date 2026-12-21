package pr5;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Заполняем массив базового абстрактного типа объектами-наследниками
        Delivery[] deliveries = new Delivery[]{
                new Courier(1, 5), //курьер
                new Post(2, 150), //почта
                new Drone(3) //дрон
        };

        // Создаем наш сервисный класс
        DeliveryService service = new DeliveryService(deliveries); //передаём массив
        //теперь сервис готов обрабатывать заказы

        // (Runnable и :: Ссылка на метод)
        // Присваиваем ссылку на метод printReport переменной Runnable через оператор ::
        Runnable report = service::printReport;
        report.run(); // запускаем наш отчет! - активируем метод printReport

        System.out.println("\nРАСЧЕТ СУММЫ ДВУМЯ СПОСОБАМИ");

        // Способ 1: через Анонимный класс
        Calculation anonCalc = new Calculation() { // создаём безымянный класс, который реализует интерфейс Calculation
            // и переопределяет его метод calculate.
            // «Возьми доставку и верни её стоимость через .cost()
            //Объект anonCalc передается в метод calculateSum, который обходит весь массив и складывает стоимости всех доставок.
            @Override
            public long calculate(Delivery delivery) {
                return delivery.cost(); // вызываем метод расчета объекта
            }
        };
        long sumAnon = service.calculateSum(anonCalc);
        System.out.println("Сумма через Анонимный класс: " + sumAnon + " руб.");

        // Способ 2: через Лямбда-выражение
        Calculation lambdaCalc = (delivery) -> delivery.cost();
        long sumLambda = service.calculateSum(lambdaCalc); //Прими на вход объект delivery и верни наружу delivery.cost()».
        // Результаты вычислений sumAnon и sumLambda
        System.out.println("Сумма через Лямбда-выражение: " + sumLambda + " руб. (Суммы полностью совпадают!)");

        System.out.println("\nОТБОР ОБЪЕКТОВ ПО ДВУМ ПОРОГАМ СТОИМОСТИ");

        // Порог 1: Локальная переменная (effectively final — ее нельзя изменять ниже!)
        long limit1 = 250;
        Selection lowLimit = (delivery) -> delivery.cost() > limit1; // лямбда захватывает переменную порога
        System.out.println("Доставки дороже " + limit1 + " руб:");
        service.filterAndPrint(lowLimit);

        // Порог 2: Другая локальная переменная для второго порога
        long limit2 = 450;
        Selection highLimit = (delivery) -> delivery.cost() > limit2;
        System.out.println("Доставки дороже " + limit2 + " руб:");
        service.filterAndPrint(highLimit);
    }
}
