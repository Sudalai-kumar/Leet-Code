
class LRUCache {
    HashMap<Integer, Integer> map;
    ArrayList<Integer> lru = new ArrayList<>();
    int n;

    public LRUCache(int capacity) {
        map = new HashMap<>();
        n = capacity;
    }
    
    public int get(int key) {
        if (!map.containsKey(key)) {
            return -1;
        }
        lru.remove(Integer.valueOf(key));
        lru.add(key);
        return map.get(key);
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            map.put(key, value);
            lru.remove(Integer.valueOf(key));
            lru.add(key);
            return;
        }
        if (map.size() == n) {
            int leastUsed = lru.remove(0);
            map.remove(leastUsed);
        }
        map.put(key, value);
        lru.add(key);
    }
}
