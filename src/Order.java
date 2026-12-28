final class Order {
    private final int orderId;
    private final String customerName;
    private final int tableNumber;
    private final int itemCount;
    private final long orderTime;

    // The order details are set when the object is created.
    Order(int orderId, String customerName, int tableNumber, int itemCount, long orderTime) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.tableNumber = tableNumber;
        this.itemCount = itemCount;
        this.orderTime = orderTime;
    }

    int siparisNumarasiniAl() { return orderId; }
    String musteriAdiniAl() { return customerName; }
    long siparisZamaniniAl() { return orderTime; }

    @Override public String toString() {
        return "Sipariş{numara=" + orderId + ", müşteri='" + customerName + "', masa=" + tableNumber
                + ", ürünSayısı=" + itemCount + ", siparişZamanı=" + orderTime + "}";
    }
}