public class DoublyLinkedList<K,V> {
    private final Node<K,V> head;
    private final Node<K,V> tail;

    public DoublyLinkedList() {
        this.head = new Node<>(null, null);
        this.tail = new Node<>(null, null);
        this.head.next = this.tail;
        this.tail.prev = this.head;
    }

    public void addFirst(Node<K,V> node) {
        node.next = this.head.next;
        node.prev = this.head;
        this.head.next.prev = node;
        this.head.next = node;
    }

    public Node<K,V> removeLast() {
        if(tail.prev == head) {
            return null;
        }
        Node<K,V> node = tail.prev;
        node.prev.next = tail;
        tail.prev = node.prev;
        return node;
    }

    public void moveToFirst(Node<K,V>node){
        node.prev.next = node.next;
        node.next.prev = node.prev;
        addFirst(node);
    }
}
