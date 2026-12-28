final class CompletedOrderStack {
    private static final class Node {
        CompletedOrderRecord value;
        Node next;
        Node(CompletedOrderRecord value) { this.value = value; }
    }

    private Node top;
    private int boyut;

    void yigininaEkle(CompletedOrderRecord record) {
        if (record == null) throw new IllegalArgumentException("kayıt boş olamaz");

        // Place the new record at the top of the stack.
        Node node = new Node(record);
        node.next = top;
        top = node;
        boyut++;
    }

    CompletedOrderRecord yigindanCikar() {
        if (top == null) return null;
        CompletedOrderRecord result = top.value;
        top = top.next;
        boyut--;
        return result;
    }

    CompletedOrderRecord usttekiniGoster() { return top == null ? null : top.value; }
    int boyut() { return boyut; }

    void yiginiYazdir() {
        System.out.println("Tamamlanan kayıtlar, en üstten başlayarak (" + boyut + "):");
        if (top == null) {
            System.out.println("  (boş)");
            return;
        }
        for (Node current = top; current != null; current = current.next) {
            System.out.println("  " + current.value);
        }
    }
}