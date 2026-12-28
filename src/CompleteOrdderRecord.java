final class CompletedOrderRecord {
    private final int orderId;
    private final String customerName;
    private final long completionTime;

    // Stores the basic details of a completed order.
    CompletedOrderRecord(int orderId, String customerName, long completionTime) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.completionTime = completionTime;
    }

    @Override public String toString() {
        return "TamamlananSiparişKaydı{ siparişNumarası=" + orderId + ", müşteri='" + customerName
                + "', tamamlanmaZamanı=" + completionTime + "}";
    }
}