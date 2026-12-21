package pr5;

// Наследник 1: Курьерская доставка
class Courier extends Delivery implements Trackable, Billable { //курьер наследуется от доставки
    //класс подписывается на два интерфейса. Это обязывает его написать реализацию для методов track() и issueInvoice()
    private int weight; // вес посылки

    public Courier(int orderId, int weight) {
        super(orderId); //вызов конструктора базового класса
        this.weight = weight;
    }

    // Расчет в целых числах (int)
    @Override //переопределение метода родительского класса
    public long cost() {
        return 200 + (long) weight * 50;
    }

    //Выводит текст, что курьер в пути, подставляя номер заказа через родительский метод getOrderId()
    @Override
    public void track() {
        System.out.println("Заказ " + getOrderId() + ": Курьер уже в пути!");
    }

    @Override
    public void issueInvoice() {
        System.out.println("Выставлен счет для курьера по заказу " + getOrderId());
    }
}
