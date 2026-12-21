package pr5;

class DeliveryService {
    // Массив объектов
    private Delivery[] storage; //массив для наследников

    //Конструктор просто принимает готовый массив доставок снаружи
// и сохраняет его во внутреннюю переменную this.storage.
    public DeliveryService(Delivery[] storage) {
        this.storage = storage;
    }
    // обычный метод отчета (без параметров)

    public void printReport() {
        System.out.println("СЕРВИСНЫЙ ОТЧЕТ ПО ВСЕМ ДОСТАВКАМ");
        // Программа использует цикл for-each для перебора элементов массива.
        // На каждой итерации текущий объект записывается в переменную d.
        // Метод выводит строку: вместо %s вставляется строковый ID заказа,
        // а вместо %d — числовая стоимость, рассчитанная уникальным методом cost() конкретного класса.
        for (Delivery d : storage) {
            System.out.printf("Заказ: %s | Стоимость: %d руб.\n", d.getOrderId(), d.cost());
            // Проверяем роли интерфейсных типов через instanceof (Пункт 4 ТЗ)
            if (d instanceof Trackable t) t.track(); //является ли объект отслеживаемым
            if (d instanceof Billable b) {
                b.issueInvoice(); //абстрактный метод выставления счёта
                b.printCurrency(); // вызываем дефолтный метод интерфейса
            }
            System.out.println("---");
        }
    }

    // метод принимает функциональный интерфейс и возвращает целую сумму int
    public long calculateSum(Calculation calc) {
        int sum = 0;
        // Для обработки массива используем обычный простой цикл
        for (Delivery d : storage) { //Для каждой доставки вызывается метод calc.calculate(d).
            // Какое именно действие там выполнится — метод calculateSum не знает,
            // это решает тот код, который его вызывает.
            // На данный момент он будет просто запрашивать .cost() (стоимость) каждого объекта.
            sum += calc.calculate(d);
        }
        return sum;
    }

    // метод для отбора и печати по условию Selection
    public void filterAndPrint(Selection selection) {
        for (Delivery d : storage) { //все доставки
            if (selection.test(d)) {
                System.out.printf("   Доставка %s подходит! Стоимость: %d руб.\n", d.getOrderId(), d.cost());
            }
        }
    }
}