import java.util.HashMap;
import java.util.Map;

public class LRUCache<K,V> {

    private final int capacity;
    private final Map<K,Node<K,V>> map;
    private final DoublyLinkedList<K,V> list;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.list = new DoublyLinkedList<>();
    }

    public synchronized V get(K key) {
        if(!map.containsKey(key)) {
            return null;
        }
        Node<K,V> node = map.get(key);
        list.moveToFirst(node);
        return node.value;
    }

    public synchronized void put(K key, V value) {
        Node<K,V> node = new Node<>(key, value);
        if (map.containsKey(key)) {
            map.put(key, node);
            list.moveToFirst(node);
        } else {
            if (map.size() == capacity) {
               Node<K,V> nodeRemoved  = list.removeLast();
               map.remove(nodeRemoved.key);
            }
            list.addFirst(node);
            map.put(key, node);
        }
    }
}
