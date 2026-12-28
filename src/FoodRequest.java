final class FoodRequest {
    private final int orderId;
    private final int foodRequestCount;
    private final long requestTime;

    FoodRequest(int orderId, int foodRequestCount, long requestTime) {
        this.orderId = orderId;
        this.foodRequestCount = foodRequestCount;
        this.requestTime = requestTime;
    }

    int siparisNumarasiniAl() { return orderId; }

    @Override public String toString() {
        return "Yemekİsteği{ siparişNumarası=" + orderId + ", yemekİsteğiSayısı=" + foodRequestCount
                + ", istekZamanı=" + requestTime + "}";
    }
}

