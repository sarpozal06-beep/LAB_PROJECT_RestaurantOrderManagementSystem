final class FoodQueue {
    private static final class Node {
        FoodRequest value;
        Node next;
        Node(FoodRequest value) { this.value = value; }
    }

    private Node front, rear;
    private int boyut;

    void sirayaEkle(FoodRequest request) {
        if (request == null) throw new IllegalArgumentException("istek boş olamaz");
        Node node = new Node(request);
        if (rear == null) front = node;
        else rear.next = node;
        rear = node;
        boyut++;
    }

    FoodRequest siradanAl() {
        if (front == null) return null;
        FoodRequest result = front.value;
        front = front.next;
        if (front == null) rear = null;
        boyut--;
        return result;
    }

    int boyut() { return boyut; }

    void kuyruguYazdir() {
        if (front == null) {
            System.out.println("  (boş)");
            return;
        }
        for (Node current = front; current != null; current = current.next) {
            System.out.println("  " + current.value);
        }
    }
}

