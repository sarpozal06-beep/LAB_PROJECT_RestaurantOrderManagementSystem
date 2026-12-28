final class RestaurantSystem {
    private final OrderList orders = new OrderList();
    private final FoodQueue requests = new FoodQueue();
    private final CompletedOrderStack completed = new CompletedOrderStack();

    void siparisEkle(Order order) { orders.siparisEkle(order); }
    void yemekIstegiEkle(FoodRequest request) { requests.sirayaEkle(request); }
    void tamamlananSiparisEkle(CompletedOrderRecord record) { completed.yigininaEkle(record); }

    FoodRequest yemekIsteginiIsle() {
        FoodRequest request = requests.siradanAl();
        if (request == null) {
            System.out.println("İşlenecek yemek isteği yok.");
            return null;
        }

        // Find the active order linked to this request.
        Order order = orders.siparisBul(request.siparisNumarasiniAl());
        if (order == null) {
            System.out.println("Aktif siparişi bulunmayan istek işlendi: " + request);
        } else {
            orders.siparisSil(order.siparisNumarasiniAl());
            completed.yigininaEkle(new CompletedOrderRecord(
                    order.siparisNumarasiniAl(),
                    order.musteriAdiniAl(),
                    RestaurantOrderManagementSystem.SIMULATION_NOW));
            System.out.println("Sipariş hazırlandı ve tamamlandı: "
                    + order.siparisNumarasiniAl() + " / " + request);
        }
        return request;
    }

    void sistemDurumunuYazdir() {
        System.out.println("-- Aktif siparişler --");
        orders.listeyiYazdir();
        System.out.println("-- Bekleyen yemek istekleri (" + requests.boyut() + ") --");
        requests.kuyruguYazdir();
        System.out.println("-- Tamamlanan sipariş kayıtları --");
        completed.yiginiYazdir();
    }

    void siparisleriBeklemeSuresineGoreYazdir(long now) {
        Order[] sorted = orders.diziyeAktar();

        // Keep the longest-waiting orders at the beginning.
        for (int i = 1; i < sorted.length; i++) {
            Order key = sorted[i];
            long keyWait = now - key.siparisZamaniniAl();
            int j = i - 1;
            while (j >= 0 && now - sorted[j].siparisZamaniniAl() < keyWait) {
                sorted[j + 1] = sorted[j];
                j--;
            }
            sorted[j + 1] = key;
        }

        System.out.println("Bekleme süresine göre sıralanan aktif siparişler (en uzun önce):");
        for (Order order : sorted) {
            System.out.println("  bekleme=" + (now - order.siparisZamaniniAl()) + " ms: " + order);
        }
    }
}