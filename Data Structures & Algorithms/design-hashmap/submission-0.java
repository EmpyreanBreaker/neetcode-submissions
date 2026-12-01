class MyHashMap {
    public static final int SIZE = 1009;

    List<List<int[]>> buckets;

    public MyHashMap() {
        buckets = new ArrayList<>();

        for (int i = 0; i < SIZE; i++) {
            buckets.add(new ArrayList());
        }
    }

    public int hash(int key) {
        return key % SIZE;
    }

    public void put(int key, int value) {
        int index = hash(key);
        List<int[]> bucket = buckets.get(index);

        for (int[] pair : bucket) {
            if (pair[0] == key) {
                pair[1] = value;
                return;
            }
        }

        bucket.add(new int[] {key, value});
    }

    public int get(int key) {
        int index = hash(key);
        List<int[]> bucket = buckets.get(index);

        for (int[] pair : bucket) {
            if (pair[0] == key) {
                return pair[1];
            }
        }

        return -1;
    }

    public void remove(int key) {
        int index = hash(key);
        List<int[]> bucket = buckets.get(index);

        for (int i = 0; i < bucket.size(); i++) {
            if (bucket.get(i)[0] == key) {
                bucket.remove(i);
                return;
            }
        }
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */