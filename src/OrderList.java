final class OrderList {
    private static final class Node {
        Order value;
        Node next;
        Node(Order value) { this.value = value; }
    }

    private Node head;
    private Node tail;
    private int boyut;

    void siparisEkle(Order order) {
        if (order == null) throw new IllegalArgumentException("sipariş boş olamaz");

        // Add the new order to the end of the list.
        Node node = new Node(order);
        if (head == null) head = node;
        else tail.next = node;
        tail = node;
        boyut++;
    }

    boolean siparisSil(int id) {
        Node previous = null, current = head;
        while (current != null) {
            if (current.value.siparisNumarasiniAl() == id) {
                if (previous == null) head = current.next;
                else previous.next = current.next;
                if (tail == current) tail = previous;
                boyut--;
                return true;
            }
            previous = current;
            current = current.next;
        }
        return false;
    }

    Order siparisBul(int id) {
        for (Node current = head; current != null; current = current.next) {
            if (current.value.siparisNumarasiniAl() == id) return current.value;
        }
        return null;
    }

    int boyut() { return boyut; }

    Order[] diziyeAktar() {
        Order[] result = new Order[boyut];
        int index = 0;
        for (Node current = head; current != null; current = current.next) {
            result[index++] = current.value;
        }
        return result;
    }

    void listeyiYazdir() {
        System.out.println("Aktif siparişler (" + boyut + "):");
        if (head == null) {
            System.out.println("  (boş)");
            return;
        }
        for (Node current = head; current != null; current = current.next) {
            System.out.println("  " + current.value);
        }
    }
}