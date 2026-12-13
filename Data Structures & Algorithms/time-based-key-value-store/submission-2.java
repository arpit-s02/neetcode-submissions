class Pair {
    String value;
    int timestamp;

    Pair(String value, int timestamp) {
        this.value = value;
        this.timestamp = timestamp;
    }
}

class TimeMap {
    HashMap<String, List<Pair>> mp;

    public TimeMap() {
        mp = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        if(!this.mp.containsKey(key)) {
            this.mp.put(key, new ArrayList<>());
        }

        this.mp.get(key).add(new Pair(value, timestamp));
    }
    
    public String get(String key, int timestamp) {
        if(!this.mp.containsKey(key)) {
            return "";
        }

        List<Pair> values = this.mp.get(key);
        String ans = "";
        int start = 0;
        int end = values.size() - 1;

        while(start <= end) {
            int mid = start + (end - start) / 2;

            if(values.get(mid).timestamp <= timestamp) {
                ans = values.get(mid).value;
                start = mid + 1;
            }
            else {
                end = mid - 1;
            }
        }

        return ans;
    }
}
