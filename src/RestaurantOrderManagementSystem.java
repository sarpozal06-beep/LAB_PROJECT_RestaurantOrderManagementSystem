public class RestaurantOrderManagementSystem {
    static final long SIMULATION_NOW = 10_000L;

    public static void main(String[] args) {
        // Run each data structure example, then the integrated simulation.
        aktifSiparisListesiniGoster();
        yemekHazirlikKuyrugunuGoster();
        tamamlananSiparisYigininiGoster();
        restoranSenaryosunuGoster();
    }

    private static void aktifSiparisListesiniGoster() {
        System.out.println("Görev 1: Aktif sipariş listesi");
        OrderList orders = new OrderList();
        for (int i = 1; i <= 5; i++) {
            orders.siparisEkle(new Order(i, "Ayşe " + i, i, i + 1, 1_000L * i));
        }
        orders.siparisSil(3);
        System.out.println("4 numaralı siparişin arama sonucu: " + orders.siparisBul(4));
        orders.listeyiYazdir();
        System.out.println();
    }

    private static void yemekHazirlikKuyrugunuGoster() {
        System.out.println("Görev 2: Yemek hazırlama kuyruğu");
        FoodQueue queue = new FoodQueue();
        for (int i = 1; i <= 8; i++) {
            queue.sirayaEkle(new FoodRequest(i, i + 1, 2_000L + i));
        }
        for (int i = 0; i < 3; i++) {
            System.out.println("İşlenen: " + queue.siradanAl());
        }
        System.out.println("Kalan istekler (" + queue.boyut() + "):");
        queue.kuyruguYazdir();
        System.out.println();
    }

    private static void tamamlananSiparisYigininiGoster() {
        System.out.println("Görev 3: Tamamlanan sipariş yığını");
        CompletedOrderStack stack = new CompletedOrderStack();
        for (int i = 1; i <= 5; i++) {
            stack.yigininaEkle(new CompletedOrderRecord(i, "Ayşe " + i, 3_000L + i));
        }
        System.out.println("En son eklenen: " + stack.usttekiniGoster());
        System.out.println("Yığından çıkarılan: " + stack.yigindanCikar());
        System.out.println("Yığından çıkarılan: " + stack.yigindanCikar());
        stack.yiginiYazdir();
        System.out.println();
    }

    private static void restoranSenaryosunuGoster() {
        System.out.println("=== Görev 4: Restoranın birlikte işleyiş simülasyonu ===");
        RestaurantSystem system = new RestaurantSystem();
        for (int i = 1; i <= 10; i++) {
            system.siparisEkle(new Order(i, "Misafir " + i, (i % 5) + 1, (i % 3) + 1, 1_000L * i));
        }
        for (int i = 1; i <= 5; i++) {
            system.yemekIstegiEkle(new FoodRequest(i, 1, 4_000L + i));
        }
        system.tamamlananSiparisEkle(new CompletedOrderRecord(90, "Deniz", 8_001L));
        system.tamamlananSiparisEkle(new CompletedOrderRecord(91, "Ece", 8_002L));

        // Process four requests, then show the remaining system state.
        for (int i = 0; i < 4; i++) {
            system.yemekIsteginiIsle();
        }
        system.sistemDurumunuYazdir();
        system.siparisleriBeklemeSuresineGoreYazdir(SIMULATION_NOW);
    }
}