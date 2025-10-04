public class LLDRunner {
    public static void main(String[] args) {
        LRUCache<String, String> cache = new LRUCache<>(2);
        cache.put("key1", "value1");
        System.out.println("Printing recently inserted key : " + cache.get("key1"));
        cache.put("key2", "value2");
        System.out.println("Printing recently inserted key : " + cache.get("key2"));
        cache.put("key3", "value3");
        System.out.println("Printing recently inserted key : " + cache.get("key3"));
        System.out.println("Older keys");
        System.out.println(cache.get("key1"));
        System.out.println(cache.get("key2"));
        cache.put("key4", "value4");
    }
}
