package pr5;

// Наследник 3: Доставка Дроном
class Drone extends Delivery implements Trackable, Billable {
    public Drone(int orderId) {
        super(orderId);
    }

    @Override
    public long cost() {
        return 500;
    }

    @Override
    public void track() {
        System.out.println("Заказ " + getOrderId() + ": Дрон взлетел и летит к вам.");
    }

    @Override
    public void issueInvoice() {
        System.out.println("Выставлен счет за полет дрона по заказу " + getOrderId());
    }
}
