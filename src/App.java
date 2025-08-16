public class App {
    public static void main(String[] args) throws Exception {
        LRUCache<Integer, String> map = new LRUCache<Integer, String>(5);
        map.put(1, "One");
        map.put(2, "Two");
        map.put(3, "Three");
        map.put(4, "Four");
        map.put(5, "Five");
        System.out.println(map.get(1)); // One
        map.put(6, "Six");
        System.out.println(map.get(2)); // null, because 2 was the least recently used entry and has been evicted
    }
}
