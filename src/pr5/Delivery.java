package pr5;

abstract class Delivery { //нужен чтобы от него наследовались другие конкретные виды доставок
    private int orderId; // уникальный номер заказа - инкапсуляция int

    public Delivery(int orderId) { //метод для нумерации заказов
        this.orderId = orderId;
    }

    public int getOrderId() {
        return orderId;
    } //нельзя менять

    //абстрактный метод расчёта стоимости возвращает рубли
    public abstract long cost();
}

