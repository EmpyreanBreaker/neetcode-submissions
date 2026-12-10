class MyHashMap {
    public static final int size = 1009;
    List<List<int[]>> buckets;

    public MyHashMap() {
        buckets = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            buckets.add(new ArrayList<>());
        }
    }

    private int hash(int key) {
        return key % size;
    }

    public void put(int key, int value) {
        List<int[]> bucket = buckets.get(hash(key));

        // Already exists
        for (int i = 0; i < bucket.size(); i++) {
            if (bucket.get(i)[0] == key) {
                bucket.get(i)[1] = value;
                return;
            }
        }

        bucket.add(new int[] {key, value});
    }

    public int get(int key) {
        List<int[]> bucket = buckets.get(hash(key));

        for (int i = 0; i < bucket.size(); i++) {
            if (bucket.get(i)[0] == key) {
                return bucket.get(i)[1];
            }
        }

        return -1;
    }

    public void remove(int key) {
        List<int[]> bucket = buckets.get(hash(key));

        for(int i = 0; i < bucket.size(); i++)
        {
            if(bucket.get(i)[0] == key)
            {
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