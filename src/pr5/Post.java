package pr5;

// Наследник 2: Почтовая доставка
class Post extends Delivery implements Trackable, Billable {
    private int distance; // расстояние доставки

    public Post(int orderId, int distance) {
        super(orderId);
        this.distance = distance;
    }

    @Override
    public long cost() {
        return 100 + distance * 2L;
    }

    @Override
    public void track() {
        System.out.println("Заказ " + getOrderId() + ": Посылка сортируется в отделении.");
    }

    @Override
    public void issueInvoice() {
        System.out.println("Выставлен счет для Почты по заказу " + getOrderId());
    }
}